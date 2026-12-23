package ru.deelter.vrcamera.client.gui;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import ru.deelter.vrcamera.client.config.CameraConfig;
import ru.deelter.vrcamera.client.photo.Palettes;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows a {@link ConfigPage} the way the options of the game look: a list, with buttons to the pages under it. The
 * first page keeps the changes of all of them when it is closed, unless they are cancelled
 */
final class ConfigPageScreen extends Screen {
	private static final int BUTTON_HEIGHT = 20;
	private static final int GAP = 4;
	private static final int HEADER = 33;
	private static final int FOOTER = 33;
	private static final int WIDEST_ROW = 360;
	private static final int TEXT_LONGEST = 256;
	private static final int TEXT_COLOR = 0xFFE0E0E0;
	private static final int WRONG_COLOR = 0xFFFF5555;

	private final Screen parent;
	private final ConfigPage page;
	/**
	 * keeps the changes, null on a page under the first one
	 */
	private final Runnable save;
	private WidgetList list;

	ConfigPageScreen(Screen parent, ConfigPage page, Runnable save) {
		super(page.title);
		this.parent = parent;
		this.page = page;
		this.save = save;
	}

	@Override
	protected void init() {
		final int row = Math.min(WIDEST_ROW, width - 32);
		final int x = (width - row) / 2;
		final int half = (row - GAP) / 2;
		addRenderableWidget(new StringWidget((width - font.width(title)) / 2, 12, font.width(title), 9, title, font));
		int top = HEADER;
		if (page.description != null) {
			final MultiLineTextWidget description = new MultiLineTextWidget(x, top - 4, page.description, font)
					.setMaxWidth(row).setCentered(true);
			description.setX((width - description.getWidth()) / 2);
			addRenderableWidget(description);
			top += description.getHeight() + GAP;
		}

		final double scroll = list == null ? 0 : list.scrollAmount();
		list = new WidgetList(minecraft, width, Math.max(BUTTON_HEIGHT, height - top - FOOTER), top, row);
		for (final ConfigPage.Option option : page.options) {
			addOption(option, x, row);
		}
		final List<Button> links = new ArrayList<>();
		for (final ConfigPage under : page.pages) {
			final Button link = Button.builder(under.title,
							button -> minecraft.gui.setScreen(new ConfigPageScreen(this, under, null)))
					.bounds(0, 0, half, BUTTON_HEIGHT).build();
			if (under.help != null) {
				link.setTooltip(Tooltip.create(under.help));
			}
			links.add(link);
		}
		addPairs(links, x, half);
		if (save != null) {
			final Button open = Button.builder(Component.translatable("vrcamera.gui.settings.open"),
							button -> Palettes.open(CameraConfig.file().toAbsolutePath().toString()))
					.bounds(0, 0, half, BUTTON_HEIGHT).build();
			final Button reload = Button.builder(Component.translatable("vrcamera.gui.settings.reload"), button -> {
				CameraConfig.reload();
				minecraft.gui.setScreen(ConfigScreen.create(parent));
			}).bounds(0, 0, half, BUTTON_HEIGHT).build();
			addPairs(List.of(open, reload), x, half);
		}
		addRenderableWidget(list);
		list.setScrollAmount(scroll);

		final int y = height - FOOTER + (FOOTER - BUTTON_HEIGHT) / 2;
		if (save == null) {
			addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
					.bounds((width - half) / 2, y, half, BUTTON_HEIGHT).build());
			return;
		}
		addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> minecraft.gui.setScreen(parent))
				.bounds(x, y, half, BUTTON_HEIGHT).build());
		addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
				.bounds(x + half + GAP, y, half, BUTTON_HEIGHT).build());
	}

	@Override
	public void onClose() {
		if (save != null) {
			save.run();
		}
		minecraft.gui.setScreen(parent);
	}

	private void addPairs(List<Button> buttons, int x, int buttonWidth) {
		for (int i = 0; i < buttons.size(); i += 2) {
			final List<Button> pair = buttons.subList(i, Math.min(buttons.size(), i + 2));
			for (int column = 0; column < pair.size(); column++) {
				pair.get(column).setX(x + column * (buttonWidth + GAP));
			}
			list.addRow(pair);
		}
	}

	/**
	 * a row of the list: what the option is, with what it does shown over it, its control and a button back to the
	 * usual value
	 */
	private void addOption(ConfigPage.Option option, int x, int row) {
		final int control = row >= 320 ? 150 : 120;
		final int labelWidth = row - control - BUTTON_HEIGHT - GAP * 2;
		final int controlX = x + labelWidth + GAP;
		final OptionControl shown = switch (option) {
			case ConfigPage.Choice<?> choice -> new ChoiceControl(choice, controlX, control);
			case ConfigPage.Slider slider -> new SliderControl(slider, controlX, control);
			case ConfigPage.Text text -> new TextControl(text, controlX, control);
			default -> throw new IllegalStateException(option.key);
		};
		final Button reset = Button.builder(Component.literal("\u21BA"), button -> {
					option.reset();
					shown.refresh();
				}).tooltip(Tooltip.create(Component.translatable("controls.reset")))
				.bounds(x + row - BUTTON_HEIGHT, 0, BUTTON_HEIGHT, BUTTON_HEIGHT).build();
		shown.changed = () -> reset.active = !option.isDefault();
		shown.changed.run();
		list.addRow(List.of(label(option.key, x, labelWidth), shown.widget, reset));
	}

	/**
	 * the name of an option, without the title of the page in front of it: that is over the list already
	 */
	private StringWidget label(String key, int x, int longest) {
		final String full = Component.translatable(key).getString();
		final String start = title.getString() + ": ";
		final Component name = Component.literal(full.length() > start.length() && full.startsWith(start) ?
				Character.toUpperCase(full.charAt(start.length())) + full.substring(start.length() + 1) : full);
		final Component help = Component.translatable(key + ".tooltip");
		final boolean fits = font.width(name) <= longest;
		final Component shown = fits ? name :
				Component.literal(font.plainSubstrByWidth(name.getString(), longest - font.width("...")) + "...");
		final StringWidget label = new StringWidget(x, 0, font.width(shown), BUTTON_HEIGHT, shown, font);
		label.setTooltip(Tooltip.create(fits ? help :
				Component.empty().append(name).append("\n").append(help)));
		return label;
	}

	/**
	 * what an option is changed with
	 */
	private abstract static class OptionControl {
		AbstractWidget widget;
		Runnable changed = () -> {
		};

		/**
		 * shows the value again after it was changed from elsewhere
		 */
		abstract void refresh();
	}

	private static final class ChoiceControl extends OptionControl {
		private final ConfigPage.Choice<?> choice;

		private ChoiceControl(ConfigPage.Choice<?> choice, int x, int width) {
			this.choice = choice;
			widget = Button.builder(choice.label(), button -> {
				choice.turn(WidgetList.isShiftDown() ? -1 : 1);
				refresh();
			}).bounds(x, 0, width, BUTTON_HEIGHT).build();
		}

		@Override
		void refresh() {
			widget.setMessage(choice.label());
			changed.run();
		}
	}

	private static final class SliderControl extends OptionControl {
		private final SliderButton button;

		private SliderControl(ConfigPage.Slider slider, int x, int width) {
			button = new SliderButton(slider, x, width);
			widget = button;
		}

		@Override
		void refresh() {
			button.show();
			changed.run();
		}

		private final class SliderButton extends AbstractSliderButton {
			private final ConfigPage.Slider slider;

			private SliderButton(ConfigPage.Slider slider, int x, int width) {
				super(x, 0, width, BUTTON_HEIGHT, slider.label(), slider.along());
				this.slider = slider;
			}

			private void show() {
				value = slider.along();
				updateMessage();
			}

			@Override
			protected void updateMessage() {
				setMessage(slider.label());
			}

			@Override
			protected void applyValue() {
				slider.setAlong(value);
				changed.run();
			}
		}
	}

	private final class TextControl extends OptionControl {
		private final ConfigPage.Text text;
		private final EditBox box;

		private TextControl(ConfigPage.Text text, int x, int width) {
			this.text = text;
			box = new EditBox(font, x, 0, width, BUTTON_HEIGHT, Component.translatable(text.key));
			box.setMaxLength(TEXT_LONGEST);
			box.setValue(text.value);
			box.setResponder(this::typed);
			widget = box;
			typed(text.value);
		}

		private void typed(String value) {
			text.value = value;
			box.setTextColor(text.isValid() ? TEXT_COLOR : WRONG_COLOR);
			box.setTooltip(text.isValid() ? null : Tooltip.create(Component.translatable(text.key + ".invalid")));
			changed.run();
		}

		@Override
		void refresh() {
			box.setValue(text.value);
			changed.run();
		}
	}
}

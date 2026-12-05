package ru.deelter.vrcamera.client.gui;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import ru.deelter.vrcamera.client.desktop.DesktopCamera;

import java.util.List;
import java.util.Locale;

/**
 * The free cameras of the place the player is in, a row each: cut to it, fly to it, open its window. As many rows
 * as fit, the rest on the next pages
 */
public class CameraListScreen extends Screen {
	private static final int WIDTH = 300;
	private static final int BUTTON_HEIGHT = 20;
	private static final int GAP = 4;
	private static final int SMALL = 44;

	private final Screen parent;
	private final DesktopCamera camera = DesktopCamera.INSTANCE;
	private int page;

	public CameraListScreen(Screen parent) {
		super(Component.translatable("vrcamera.gui.list"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		final int x = width / 2 - WIDTH / 2;
		int y = 8;
		addRenderableWidget(new StringWidget(x, y, WIDTH, BUTTON_HEIGHT, title, font));
		y += BUTTON_HEIGHT + GAP;
		final List<DesktopCamera.CameraRow> rows = camera.cameraRows();
		final int perPage = Math.max(1, (height - y - (BUTTON_HEIGHT + GAP) * 3) / (BUTTON_HEIGHT + GAP));
		final int pages = Math.max(1, (rows.size() + perPage - 1) / perPage);
		page = Math.min(page, pages - 1);
		if (rows.isEmpty()) {
			addRenderableWidget(new StringWidget(x, y, WIDTH, BUTTON_HEIGHT,
					Component.translatable("vrcamera.gui.list.none"), font));
			y += BUTTON_HEIGHT + GAP;
		}
		final int wide = WIDTH - (SMALL + GAP) * 2;
		for (final DesktopCamera.CameraRow row : rows.subList(page * perPage, Math.min(rows.size(), (page + 1) * perPage))) {
			addRenderableWidget(Button.builder(rowLabel(row), button -> {
				camera.showCamera(row.name());
				rebuildWidgets();
			}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.list.show")))
					.bounds(x, y, wide, BUTTON_HEIGHT).build());
			final Button fly = addRenderableWidget(Button.builder(Component.translatable("vrcamera.gui.list.fly"),
					button -> {
						camera.flyToCamera(row.name());
						rebuildWidgets();
					}).tooltip(Tooltip.create(Component.translatable("vrcamera.gui.tune.fly.tooltip")))
					.bounds(x + wide + GAP, y, SMALL, BUTTON_HEIGHT).build());
			fly.active = !row.filming();
			addRenderableWidget(Button.builder(Component.translatable("vrcamera.gui.list.tune"),
							button -> minecraft.gui.setScreen(new CameraTuneScreen(row.name())))
					.tooltip(Tooltip.create(Component.translatable("vrcamera.gui.list.tune.tooltip")))
					.bounds(x + wide + SMALL + GAP * 2, y, SMALL, BUTTON_HEIGHT).build());
			y += BUTTON_HEIGHT + GAP;
		}
		if (pages > 1) {
			final int third = (WIDTH - GAP * 2) / 3;
			final Button back = addRenderableWidget(Button.builder(Component.literal("<"), button -> {
				page--;
				rebuildWidgets();
			}).bounds(x, y, third, BUTTON_HEIGHT).build());
			back.active = page > 0;
			addRenderableWidget(new StringWidget(x + third + GAP, y, third, BUTTON_HEIGHT,
					Component.literal((page + 1) + " / " + pages), font));
			final Button next = addRenderableWidget(Button.builder(Component.literal(">"), button -> {
				page++;
				rebuildWidgets();
			}).bounds(x + (third + GAP) * 2, y, third, BUTTON_HEIGHT).build());
			next.active = page < pages - 1;
			y += BUTTON_HEIGHT + GAP;
		}
		addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
				.bounds(x, Math.min(height - BUTTON_HEIGHT - GAP, y + GAP), WIDTH, BUTTON_HEIGHT).build());
	}

	@Override
	public void onClose() {
		minecraft.gui.setScreen(parent);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	private static Component rowLabel(DesktopCamera.CameraRow row) {
		final MutableComponent label = Component.literal(row.label() == null ? row.name() :
				row.name() + " · " + row.label());
		if (row.shot() != null) {
			label.append(Component.literal(" — ").append(Component.translatable(
					"vrcamera.shot." + row.shot().name().toLowerCase(Locale.ROOT))).withStyle(ChatFormatting.GRAY));
		}
		return row.filming() ? Component.literal("● ").withStyle(ChatFormatting.RED).append(label) : label;
	}
}

package ru.deelter.vrcamera.client.gui;

import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * One page of the settings: options, and other pages opened from it. What is changed is held here until
 * {@link #save()}, shown by {@link ConfigPageScreen}
 */
final class ConfigPage {
	final Component title;
	final Component help;
	final List<Option> options = new ArrayList<>();
	final List<ConfigPage> pages = new ArrayList<>();
	Component description;
	private final String prefix;

	/**
	 * @param help   what the page is about, shown over the button that opens it. Null for nothing
	 * @param prefix what the translation keys of its options start with
	 */
	ConfigPage(Component title, Component help, String prefix) {
		this.title = title;
		this.help = help;
		this.prefix = prefix;
	}

	ConfigPage page(Component title, Component help, String prefix) {
		final ConfigPage page = new ConfigPage(title, help, prefix);
		pages.add(page);
		return page;
	}

	void toggle(String field, boolean value, boolean def, Consumer<Boolean> save) {
		options.add(new Choice<>(prefix + field, List.of(false, true), value, def,
				on -> on ? CommonComponents.OPTION_ON : CommonComponents.OPTION_OFF, save));
	}

	<T extends Enum<T>> void selector(String field, T[] values, T value, T def, Consumer<T> save) {
		final String key = prefix + field;
		choice(field, List.of(values), value, def,
				option -> Component.translatable(key + "." + option.name().toLowerCase(Locale.ROOT)), save);
	}

	<T> void choice(String field, List<T> values, T value, T def, Function<T, Component> names, Consumer<T> save) {
		options.add(new Choice<>(prefix + field, values, value, def, names, save));
	}

	/**
	 * a slider instead of a number field, because typing numbers in VR is no fun
	 */
	void slider(
			String field, double value, double def, double min, double max, double step, String format,
			Consumer<Double> save) {
		options.add(new Slider(prefix + field, value, def, min, max, step, format, save));
	}

	/**
	 * @param valid what can be kept, anything else is shown red and stays as it was
	 */
	void text(String field, String value, String def, Predicate<String> valid, Consumer<String> save) {
		options.add(new Text(prefix + field, value, def, valid, save));
	}

	/**
	 * writes what was changed on this page and the ones under it into the config
	 */
	void save() {
		options.stream().filter(Option::isChanged).forEach(Option::save);
		pages.forEach(ConfigPage::save);
	}

	abstract static class Option {
		final String key;

		Option(String key) {
			this.key = key;
		}

		abstract boolean isChanged();

		abstract boolean isDefault();

		abstract void reset();

		abstract void save();
	}

	/**
	 * one of a few values, a button goes through them
	 */
	static final class Choice<T> extends Option {
		private final List<T> values;
		private final int first;
		private final int def;
		private final Function<T, Component> names;
		private final Consumer<T> save;
		private int index;

		private Choice(
				String key, List<T> values, T value, T def, Function<T, Component> names, Consumer<T> save) {
			super(key);
			this.values = values;
			this.def = Math.max(0, values.indexOf(def));
			this.first = value == null ? this.def : Math.max(0, values.indexOf(value));
			this.index = first;
			this.names = names;
			this.save = save;
		}

		void turn(int by) {
			index = Math.floorMod(index + by, values.size());
		}

		Component label() {
			return names.apply(values.get(index));
		}

		@Override
		boolean isChanged() {
			return index != first;
		}

		@Override
		boolean isDefault() {
			return index == def;
		}

		@Override
		void reset() {
			index = def;
		}

		@Override
		void save() {
			save.accept(values.get(index));
		}
	}

	/**
	 * a number, counted in steps
	 */
	static final class Slider extends Option {
		private final double min;
		private final double step;
		private final int steps;
		private final int first;
		private final int def;
		private final String format;
		private final Consumer<Double> save;
		private int index;

		private Slider(
				String key, double value, double def, double min, double max, double step, String format,
				Consumer<Double> save) {
			super(key);
			this.min = min;
			this.step = step;
			this.steps = (int) Math.round((max - min) / step);
			this.first = toStep(value);
			this.def = toStep(def);
			this.index = first;
			this.format = format;
			this.save = save;
		}

		private int toStep(double value) {
			return Math.clamp(Math.round((value - min) / step), 0, steps);
		}

		double along() {
			return index / (double) steps;
		}

		void setAlong(double along) {
			index = Math.clamp(Math.round(along * steps), 0, steps);
		}

		Component label() {
			return Component.literal(String.format(Locale.ROOT, format, min + index * step));
		}

		@Override
		boolean isChanged() {
			return index != first;
		}

		@Override
		boolean isDefault() {
			return index == def;
		}

		@Override
		void reset() {
			index = def;
		}

		@Override
		void save() {
			save.accept(min + index * step);
		}
	}

	static final class Text extends Option {
		private final String first;
		private final String def;
		private final Predicate<String> valid;
		private final Consumer<String> save;
		String value;

		private Text(String key, String value, String def, Predicate<String> valid, Consumer<String> save) {
			super(key);
			this.first = value == null ? "" : value;
			this.def = def;
			this.valid = valid;
			this.save = save;
			this.value = first;
		}

		boolean isValid() {
			return valid.test(value.trim());
		}

		@Override
		boolean isChanged() {
			return !value.trim().equals(first) && isValid();
		}

		@Override
		boolean isDefault() {
			return value.equals(def);
		}

		@Override
		void reset() {
			value = def;
		}

		@Override
		void save() {
			save.accept(value.trim());
		}
	}
}

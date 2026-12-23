package ru.deelter.vrcamera.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;

import java.util.List;

/**
 * a list of the game with rows of widgets, each of them already at its place across the screen
 */
final class WidgetList extends ContainerObjectSelectionList<WidgetList.Row> {
	private static final int ROW_HEIGHT = 24;

	private final int rowWidth;

	WidgetList(Minecraft minecraft, int width, int height, int y, int rowWidth) {
		super(minecraft, width, height, y, ROW_HEIGHT);
		this.rowWidth = rowWidth;
	}

	static boolean isShiftDown() {
		return Screen.hasShiftDown();
	}

	void addRow(List<? extends AbstractWidget> widgets) {
		addEntry(new Row(List.copyOf(widgets)));
	}

	@Override
	public int getRowWidth() {
		return rowWidth;
	}

	static final class Row extends ContainerObjectSelectionList.Entry<Row> {
		private final List<AbstractWidget> widgets;

		private Row(List<AbstractWidget> widgets) {
			this.widgets = widgets;
		}

		@Override
		public void render(
				GuiGraphics graphics, int index, int top, int left, int width, int height, int mouseX, int mouseY,
				boolean hovered, float partialTick) {
			for (final AbstractWidget widget : widgets) {
				widget.setY(top);
				widget.render(graphics, mouseX, mouseY, partialTick);
			}
		}

		@Override
		public List<? extends GuiEventListener> children() {
			return widgets;
		}

		@Override
		public List<? extends NarratableEntry> narratables() {
			return widgets;
		}
	}
}

package ru.deelter.vrcamera.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;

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
		return Minecraft.getInstance().hasShiftDown();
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
		public void extractContent(GuiGraphicsExtractor graphics, int mouseX, int mouseY, boolean hovered, float partialTick) {
			for (final AbstractWidget widget : widgets) {
				widget.setY(getContentY());
				widget.extractRenderState(graphics, mouseX, mouseY, partialTick);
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

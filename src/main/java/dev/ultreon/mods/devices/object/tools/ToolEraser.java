package dev.ultreon.mods.devices.object.tools;

import dev.ultreon.mods.devices.object.Canvas;
import dev.ultreon.mods.devices.object.Tool;

public class ToolEraser extends Tool {

	@Override
	public void handleClick(Canvas canvas, int x, int y) {
		canvas.setPixel(x, y, 0);
	}

	@Override
	public void handleRelease(Canvas canvas, int x, int y) {
	}

	@Override
	public void handleDrag(Canvas canvas, int x, int y) {
		canvas.setPixel(x, y, 0);
	}

}

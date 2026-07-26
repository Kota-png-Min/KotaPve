package com.kota.kotapve.client.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import com.kota.kotapve.client.config.ConfigManager;

public class MainMenuScreen extends Screen {
	private static final int BUTTON_WIDTH = 200;
	private static final int BUTTON_HEIGHT = 20;
	private static final int BUTTON_SPACING = 25;

	public MainMenuScreen() {
		super(Text.literal("KotaPvE Menu"));
	}

	@Override
	protected void init() {
		super.init();

		int centerX = this.width / 2;
		int startY = 50;

		// Combat Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY, BUTTON_WIDTH, BUTTON_HEIGHT, 
			Text.literal("⚔️ Combat"), button -> this.client.setScreen(new CategoryScreen(new CombatCategoryScreen()))));

		// Utility Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("🛠️ Utility"), button -> this.client.setScreen(new CategoryScreen(new UtilityCategoryScreen()))));

		// Farming Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 2, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("🌾 Farming"), button -> this.client.setScreen(new CategoryScreen(new FarmingCategoryScreen()))));

		// Mining Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 3, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("⛏️ Mining"), button -> this.client.setScreen(new CategoryScreen(new MiningCategoryScreen()))));

		// Defense Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 4, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("🛡️ Defense"), button -> this.client.setScreen(new CategoryScreen(new DefenseCategoryScreen()))));

		// Visual Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 5, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("👁️ Visual"), button -> this.client.setScreen(new CategoryScreen(new VisualCategoryScreen()))));

		// Magic Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 6, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("🧙 Magic"), button -> this.client.setScreen(new CategoryScreen(new MagicCategoryScreen()))));

		// Automation Category
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 7, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("🤖 Automation"), button -> this.client.setScreen(new CategoryScreen(new AutomationCategoryScreen()))));

		// Close Button
		this.addDrawableChild(new ButtonWidget(centerX - BUTTON_WIDTH / 2, this.height - 30, BUTTON_WIDTH, BUTTON_HEIGHT,
			Text.literal("Close"), button -> this.onClose()));
	}

	@Override
	public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
		this.renderBackground(matrices);
		super.render(matrices, mouseX, mouseY, delta);
		drawCenteredString(matrices, this.textRenderer, "KotaPvE - Main Menu", this.width / 2, 20, 0xFFFFFF);
	}

	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
}

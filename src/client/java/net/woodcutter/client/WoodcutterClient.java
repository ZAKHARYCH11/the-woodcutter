package net.woodcutter.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;
import net.woodcutter.screen.ModMenuTypes;
import net.woodcutter.client.screen.WoodcutterScreen;

public class WoodcutterClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		MenuScreens.register(
				(WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
				ModMenuTypes.WOODCUTTER_MENU,
				WoodcutterScreen::new
		);
		ClientTasks.init();
	}
}
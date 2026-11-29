package me.bluejay.bluetops.client.screen;

import me.bluejay.bluetops.BtSettings;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Configuration screen. */
public final class ConfigScreen extends Screen {

    private final Screen parent;
    private Button shotNodeButton;

    public ConfigScreen(Screen parent) {
        super(Component.literal("BlueTops Configuration"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = (this.width - 200) / 2;
        int y = this.height / 2 - 40;

        shotNodeButton = this.addRenderableWidget(Button.builder(shotNodeLabel(), b -> {
                    BtSettings.toggleAddNodeOnShot();
                    b.setMessage(shotNodeLabel());
                })
                .bounds(x, y, 200, 20)
                .build());

        this.addRenderableWidget(Button.builder(Component.literal("Back"), b -> this.minecraft.setScreen(parent))
                .bounds(x, y + 30, 200, 20)
                .build());
    }

    private static Component shotNodeLabel() {
        return Component.literal("Add node on shot (V): " + (BtSettings.addNodeOnShot() ? "ON" : "OFF"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

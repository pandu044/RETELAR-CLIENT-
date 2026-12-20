
package com.retelar.client.modules;

import com.retelar.client.gui.RetelarScreen;

public final class HitboxModule {

    private HitboxModule() {}

    public static boolean isEnabled() {
        return RetelarScreen.hitboxEnabled;
    }

    public static double getSize() {
        return RetelarScreen.hitboxSize;
    }
}

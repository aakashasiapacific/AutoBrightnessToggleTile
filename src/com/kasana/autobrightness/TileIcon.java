package com.kasana.autobrightness;

import android.content.Context;

/** The tile icon designs to pick from, and which one is in use. */
enum TileIcon {

    // Names are stored in preferences: don't rename
    CLASSIC(R.drawable.ic_tile, R.string.icon_classic),
    AUTO(R.drawable.ic_tile_auto, R.string.icon_auto),
    SUNRISE(R.drawable.ic_tile_sunrise, R.string.icon_sunrise),
    GLOW(R.drawable.ic_tile_glow, R.string.icon_glow);

    private static final String KEY = "tile_icon";

    final int drawable;
    final int label;

    TileIcon(int drawable, int label) {
        this.drawable = drawable;
        this.label = label;
    }

    static TileIcon current(Context c) {
        String saved = Brightness.prefs(c).getString(KEY, null);
        for (TileIcon icon : values()) {
            if (icon.name().equals(saved)) return icon;
        }
        return CLASSIC;
    }

    void use(Context c) {
        Brightness.prefs(c).edit().putString(KEY, name()).apply();
    }
}

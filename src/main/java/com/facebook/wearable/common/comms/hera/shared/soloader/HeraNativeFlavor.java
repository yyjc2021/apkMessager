package com.facebook.wearable.common.comms.hera.shared.soloader;

import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;

/* loaded from: classes10.dex */
public final class HeraNativeFlavor extends Enum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeraNativeFlavor[] $VALUES;
    public static final HeraNativeFlavor LATEST = new HeraNativeFlavor("LATEST", 0);
    public static final HeraNativeFlavor STAGING = new HeraNativeFlavor("STAGING", 1);

    public static final /* synthetic */ HeraNativeFlavor[] $values() {
        return new HeraNativeFlavor[]{LATEST, STAGING};
    }

    static {
        HeraNativeFlavor[] heraNativeFlavorArr$values = $values();
        $VALUES = heraNativeFlavorArr$values;
        $ENTRIES = AbstractC269016z.A00(heraNativeFlavorArr$values);
    }

    public HeraNativeFlavor(String str, int i) {
        super(str, i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HeraNativeFlavor valueOf(String str) {
        return (HeraNativeFlavor) Enum.valueOf(HeraNativeFlavor.class, str);
    }

    public static HeraNativeFlavor[] values() {
        return (HeraNativeFlavor[]) $VALUES.clone();
    }
}

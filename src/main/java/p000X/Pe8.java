package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe8[] A01;
    public static final Pe8 A02;
    public static final Pe8 A03;
    public static final Pe8 A04;

    static {
        Pe8 pe8 = new Pe8("DEVICE_DEFAULT", 0);
        A02 = pe8;
        Pe8 pe82 = new Pe8("ZOOM_OUT", 1);
        A04 = pe82;
        Pe8 pe83 = new Pe8("FADE_OUT", 2);
        A03 = pe83;
        Pe8[] pe8Arr = {pe8, pe82, pe83, new Pe8("STATIC_TRANSITION", 3)};
        A01 = pe8Arr;
        A00 = AbstractC269016z.A00(pe8Arr);
    }

    public Pe8(String str, int i) {
    }

    public static Pe8 valueOf(String str) {
        return (Pe8) Enum.valueOf(Pe8.class, str);
    }

    public static Pe8[] values() {
        return (Pe8[]) A01.clone();
    }
}

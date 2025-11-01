package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe9[] A01;
    public static final Pe9 A02;
    public static final Pe9 A03;
    public static final Pe9 A04;

    static {
        Pe9 pe9 = new Pe9("NONE", 0);
        A02 = pe9;
        Pe9 pe92 = new Pe9("SHARED_FROM_EXTERNAL", 1);
        A04 = pe92;
        Pe9 pe93 = new Pe9("REELS_TEMPLATE_NO_SOUND_TOOL", 2);
        A03 = pe93;
        Pe9[] pe9Arr = {pe9, pe92, pe93};
        A01 = pe9Arr;
        A00 = AbstractC269016z.A00(pe9Arr);
    }

    public Pe9(String str, int i) {
    }

    public static Pe9 valueOf(String str) {
        return (Pe9) Enum.valueOf(Pe9.class, str);
    }

    public static Pe9[] values() {
        return (Pe9[]) A01.clone();
    }
}

package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe2[] A01;
    public static final Pe2 A02;
    public static final Pe2 A03;
    public static final Pe2 A04;

    static {
        Pe2 pe2 = new Pe2("ASPECT_SQUARE", 0);
        A03 = pe2;
        Pe2 pe22 = new Pe2("ASPECT_ORIGINAL", 1);
        A02 = pe22;
        Pe2 pe23 = new Pe2("NONE", 2);
        A04 = pe23;
        Pe2[] pe2Arr = {pe2, pe22, pe23};
        A01 = pe2Arr;
        A00 = AbstractC269016z.A00(pe2Arr);
    }

    public Pe2(String str, int i) {
    }

    public static Pe2 valueOf(String str) {
        return (Pe2) Enum.valueOf(Pe2.class, str);
    }

    public static Pe2[] values() {
        return (Pe2[]) A01.clone();
    }
}

package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe4[] A01;
    public static final Pe4 A02;
    public static final Pe4 A03;
    public static final Pe4 A04;

    static {
        Pe4 pe4 = new Pe4("NO_SNAPBACK", 0);
        A04 = pe4;
        Pe4 pe42 = new Pe4("BACK_TO_PREVIOUS", 1);
        A02 = pe42;
        Pe4 pe43 = new Pe4("FIT_WITHIN_LIMITATION", 2);
        A03 = pe43;
        Pe4[] pe4Arr = {pe4, pe42, pe43};
        A01 = pe4Arr;
        A00 = AbstractC269016z.A00(pe4Arr);
    }

    public Pe4(String str, int i) {
    }

    public static Pe4 valueOf(String str) {
        return (Pe4) Enum.valueOf(Pe4.class, str);
    }

    public static Pe4[] values() {
        return (Pe4[]) A01.clone();
    }
}

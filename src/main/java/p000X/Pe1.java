package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe1[] A01;
    public static final Pe1 A02;
    public static final Pe1 A03;
    public static final Pe1 A04;

    static {
        Pe1 pe1 = new Pe1("ALCHEMIST", 0);
        A02 = pe1;
        Pe1 pe12 = new Pe1("MOZJPEG", 1);
        A03 = pe12;
        Pe1 pe13 = new Pe1("PLATFORM", 2);
        A04 = pe13;
        Pe1[] pe1Arr = {pe1, pe12, pe13, new Pe1("TURBO", 3)};
        A01 = pe1Arr;
        A00 = AbstractC269016z.A00(pe1Arr);
    }

    public Pe1(String str, int i) {
    }

    public static Pe1 valueOf(String str) {
        return (Pe1) Enum.valueOf(Pe1.class, str);
    }

    public static Pe1[] values() {
        return (Pe1[]) A01.clone();
    }
}

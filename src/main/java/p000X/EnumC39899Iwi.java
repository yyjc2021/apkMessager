package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39899Iwi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39899Iwi[] A01;
    public static final EnumC39899Iwi A02;
    public static final EnumC39899Iwi A03;
    public static final EnumC39899Iwi A04;
    public static final EnumC39899Iwi A05;
    public static final EnumC39899Iwi A06;
    public static final EnumC39899Iwi A07;
    public static final EnumC39899Iwi A08;
    public final C28u alignment;

    static {
        C28u c28u = C28u.FLEX_START;
        EnumC39899Iwi enumC39899Iwi = new EnumC39899Iwi(c28u, "HIDDEN", 0);
        A05 = enumC39899Iwi;
        EnumC39899Iwi enumC39899Iwi2 = new EnumC39899Iwi(c28u, "START", 1);
        A06 = enumC39899Iwi2;
        C28u c28u2 = C28u.FLEX_END;
        EnumC39899Iwi enumC39899Iwi3 = new EnumC39899Iwi(c28u2, "END", 2);
        A04 = enumC39899Iwi3;
        EnumC39899Iwi enumC39899Iwi4 = new EnumC39899Iwi(c28u, "TOP_START", 3);
        A08 = enumC39899Iwi4;
        EnumC39899Iwi enumC39899Iwi5 = new EnumC39899Iwi(c28u2, "TOP_END", 4);
        A07 = enumC39899Iwi5;
        EnumC39899Iwi enumC39899Iwi6 = new EnumC39899Iwi(c28u, "BOTTOM_START", 5);
        A03 = enumC39899Iwi6;
        EnumC39899Iwi enumC39899Iwi7 = new EnumC39899Iwi(c28u2, "BOTTOM_END", 6);
        A02 = enumC39899Iwi7;
        EnumC39899Iwi[] enumC39899IwiArr = {enumC39899Iwi, enumC39899Iwi2, enumC39899Iwi3, enumC39899Iwi4, enumC39899Iwi5, enumC39899Iwi6, enumC39899Iwi7};
        A01 = enumC39899IwiArr;
        A00 = AbstractC269016z.A00(enumC39899IwiArr);
    }

    public EnumC39899Iwi(C28u c28u, String str, int i) {
        this.alignment = c28u;
    }

    public static EnumC39899Iwi valueOf(String str) {
        return (EnumC39899Iwi) Enum.valueOf(EnumC39899Iwi.class, str);
    }

    public static EnumC39899Iwi[] values() {
        return (EnumC39899Iwi[]) A01.clone();
    }
}

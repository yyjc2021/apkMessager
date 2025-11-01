package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39928IxB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39928IxB[] A01;
    public static final EnumC39928IxB A02;
    public static final EnumC39928IxB A03;
    public static final EnumC39928IxB A04;
    public static final EnumC39928IxB A05;
    public static final EnumC39928IxB A06;
    public static final EnumC39928IxB A07;
    public static final EnumC39928IxB A08;
    public final int containerSizeDip;
    public final EnumC40079Izt iconSize;

    static {
        EnumC39928IxB enumC39928IxB = new EnumC39928IxB(EnumC40079Izt.SIZE_12, "EXTRA_EXTRA_SMALL", 0, 24);
        A02 = enumC39928IxB;
        EnumC39928IxB enumC39928IxB2 = new EnumC39928IxB(EnumC40079Izt.SIZE_16, "EXTRA_SMALL", 1, 32);
        A04 = enumC39928IxB2;
        EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_20;
        EnumC39928IxB enumC39928IxB3 = new EnumC39928IxB(enumC40079Izt, "SMALL", 2, 36);
        A08 = enumC39928IxB3;
        EnumC39928IxB enumC39928IxB4 = new EnumC39928IxB(enumC40079Izt, "MEDIUM", 3, 40);
        A06 = enumC39928IxB4;
        EnumC40079Izt enumC40079Izt2 = EnumC40079Izt.SIZE_24;
        EnumC39928IxB enumC39928IxB5 = new EnumC39928IxB(enumC40079Izt2, "LARGE", 4, 48);
        A05 = enumC39928IxB5;
        EnumC39928IxB enumC39928IxB6 = new EnumC39928IxB(enumC40079Izt2, "EXTRA_LARGE", 5, 60);
        A03 = enumC39928IxB6;
        EnumC39928IxB enumC39928IxB7 = new EnumC39928IxB(enumC40079Izt2, "NAVIGATION", 6, 36);
        A07 = enumC39928IxB7;
        EnumC39928IxB[] enumC39928IxBArr = {enumC39928IxB, enumC39928IxB2, enumC39928IxB3, enumC39928IxB4, enumC39928IxB5, enumC39928IxB6, enumC39928IxB7};
        A01 = enumC39928IxBArr;
        A00 = AbstractC269016z.A00(enumC39928IxBArr);
    }

    public EnumC39928IxB(EnumC40079Izt enumC40079Izt, String str, int i, int i2) {
        this.iconSize = enumC40079Izt;
        this.containerSizeDip = i2;
    }

    public static EnumC39928IxB valueOf(String str) {
        return (EnumC39928IxB) Enum.valueOf(EnumC39928IxB.class, str);
    }

    public static EnumC39928IxB[] values() {
        return (EnumC39928IxB[]) A01.clone();
    }
}

package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39929IxC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39929IxC[] A01;
    public static final EnumC39929IxC A02;
    public static final EnumC39929IxC A03;
    public static final EnumC39929IxC A04;
    public static final EnumC39929IxC A05;
    public static final EnumC39929IxC A06;
    public static final EnumC39929IxC A07;
    public static final EnumC39929IxC A08;
    public final EnumC40079Izt iconSize;
    public final float pressedStateSize;

    static {
        EnumC39929IxC enumC39929IxC = new EnumC39929IxC(EnumC40079Izt.SIZE_12, "INLINE_SMALL", 44.0f, 0);
        A05 = enumC39929IxC;
        EnumC39929IxC enumC39929IxC2 = new EnumC39929IxC(EnumC40079Izt.SIZE_16, "INLINE", 44.0f, 1);
        A04 = enumC39929IxC2;
        EnumC39929IxC enumC39929IxC3 = new EnumC39929IxC(EnumC40079Izt.SIZE_20, "EXTRA_SMALL", 44.0f, 2);
        A02 = enumC39929IxC3;
        EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_24;
        EnumC39929IxC enumC39929IxC4 = new EnumC39929IxC(enumC40079Izt, "SMALL", 44.0f, 3);
        A08 = enumC39929IxC4;
        EnumC39929IxC enumC39929IxC5 = new EnumC39929IxC(enumC40079Izt, "FEED", 36.0f, 4);
        A03 = enumC39929IxC5;
        EnumC39929IxC enumC39929IxC6 = new EnumC39929IxC(enumC40079Izt, "NAVIGATION", 40.0f, 5);
        A07 = enumC39929IxC6;
        EnumC39929IxC enumC39929IxC7 = new EnumC39929IxC(enumC40079Izt, "LARGE", 48.0f, 6);
        A06 = enumC39929IxC7;
        EnumC39929IxC[] enumC39929IxCArr = {enumC39929IxC, enumC39929IxC2, enumC39929IxC3, enumC39929IxC4, enumC39929IxC5, enumC39929IxC6, enumC39929IxC7};
        A01 = enumC39929IxCArr;
        A00 = AbstractC269016z.A00(enumC39929IxCArr);
    }

    public EnumC39929IxC(EnumC40079Izt enumC40079Izt, String str, float f, int i) {
        this.iconSize = enumC40079Izt;
        this.pressedStateSize = f;
    }

    public static EnumC39929IxC valueOf(String str) {
        return (EnumC39929IxC) Enum.valueOf(EnumC39929IxC.class, str);
    }

    public static EnumC39929IxC[] values() {
        return (EnumC39929IxC[]) A01.clone();
    }
}

package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52204Pfr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52204Pfr[] A01;
    public static final EnumC52204Pfr A02;
    public static final EnumC52204Pfr A03;
    public static final EnumC52204Pfr A04;
    public static final EnumC52204Pfr A05;
    public static final EnumC52204Pfr A06;
    public static final EnumC52204Pfr A07;
    public static final EnumC52204Pfr A08;
    public static final EnumC52204Pfr A09;
    public static final EnumC52204Pfr A0A;
    public static final EnumC52204Pfr A0B;
    public static final EnumC52204Pfr A0C;
    public static final EnumC52204Pfr A0D;
    public static final EnumC52204Pfr A0E;
    public static final EnumC52204Pfr A0F;
    public static final EnumC52204Pfr A0G;
    public static final EnumC52204Pfr A0H;
    public final int value;

    static {
        EnumC52204Pfr enumC52204Pfr = new EnumC52204Pfr("INT", 0, 0);
        A06 = enumC52204Pfr;
        EnumC52204Pfr enumC52204Pfr2 = new EnumC52204Pfr("FLOAT", 1, 1);
        A04 = enumC52204Pfr2;
        EnumC52204Pfr enumC52204Pfr3 = new EnumC52204Pfr("STRING", 2, 2);
        A0G = enumC52204Pfr3;
        EnumC52204Pfr enumC52204Pfr4 = new EnumC52204Pfr("BINARY", 3, 3);
        A02 = enumC52204Pfr4;
        EnumC52204Pfr enumC52204Pfr5 = new EnumC52204Pfr("INT_LIST", 4, 4);
        A07 = enumC52204Pfr5;
        EnumC52204Pfr enumC52204Pfr6 = new EnumC52204Pfr("FLOAT_LIST", 5, 5);
        A05 = enumC52204Pfr6;
        EnumC52204Pfr enumC52204Pfr7 = new EnumC52204Pfr("STRING_LIST", 6, 6);
        A0H = enumC52204Pfr7;
        EnumC52204Pfr enumC52204Pfr8 = new EnumC52204Pfr("BINARY_LIST", 7, 7);
        A03 = enumC52204Pfr8;
        EnumC52204Pfr enumC52204Pfr9 = new EnumC52204Pfr("MAPPED_INT", 8, 8);
        A0C = enumC52204Pfr9;
        EnumC52204Pfr enumC52204Pfr10 = new EnumC52204Pfr("MAPPED_FLOAT", 9, 9);
        A0A = enumC52204Pfr10;
        EnumC52204Pfr enumC52204Pfr11 = new EnumC52204Pfr("MAPPED_STRING", 10, 10);
        A0E = enumC52204Pfr11;
        EnumC52204Pfr enumC52204Pfr12 = new EnumC52204Pfr("MAPPED_BINARY", 11, 11);
        A08 = enumC52204Pfr12;
        EnumC52204Pfr enumC52204Pfr13 = new EnumC52204Pfr("MAPPED_INT_LIST", 12, 12);
        A0D = enumC52204Pfr13;
        EnumC52204Pfr enumC52204Pfr14 = new EnumC52204Pfr("MAPPED_FLOAT_LIST", 13, 13);
        A0B = enumC52204Pfr14;
        EnumC52204Pfr enumC52204Pfr15 = new EnumC52204Pfr("MAPPED_STRING_LIST", 14, 14);
        A0F = enumC52204Pfr15;
        EnumC52204Pfr enumC52204Pfr16 = new EnumC52204Pfr("MAPPED_BINARY_LIST", 15, 15);
        A09 = enumC52204Pfr16;
        EnumC52204Pfr[] enumC52204PfrArr = {enumC52204Pfr, enumC52204Pfr2, enumC52204Pfr3, enumC52204Pfr4, enumC52204Pfr5, enumC52204Pfr6, enumC52204Pfr7, enumC52204Pfr8, enumC52204Pfr9, enumC52204Pfr10, enumC52204Pfr11, enumC52204Pfr12, enumC52204Pfr13, enumC52204Pfr14, enumC52204Pfr15, enumC52204Pfr16, new EnumC52204Pfr("MAPPED_INT_TO_FLOAT_MAP", 16, 16)};
        A01 = enumC52204PfrArr;
        A00 = AbstractC269016z.A00(enumC52204PfrArr);
    }

    public EnumC52204Pfr(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC52204Pfr valueOf(String str) {
        return (EnumC52204Pfr) Enum.valueOf(EnumC52204Pfr.class, str);
    }

    public static EnumC52204Pfr[] values() {
        return (EnumC52204Pfr[]) A01.clone();
    }
}

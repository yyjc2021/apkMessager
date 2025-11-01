package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC171507zT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC171507zT[] A01;
    public static final EnumC171507zT A02;
    public static final EnumC171507zT A03;
    public static final EnumC171507zT A04;
    public static final EnumC171507zT A05;
    public static final EnumC171507zT A06;
    public static final EnumC171507zT A07;
    public static final EnumC171507zT A08;
    public static final EnumC171507zT A09;
    public static final EnumC171507zT A0A;

    static {
        EnumC171507zT enumC171507zT = new EnumC171507zT("NONE", 0);
        A08 = enumC171507zT;
        EnumC171507zT enumC171507zT2 = new EnumC171507zT("FLOAT_HEARTS", 1);
        A04 = enumC171507zT2;
        EnumC171507zT enumC171507zT3 = new EnumC171507zT("FLOAT_BALLOONS", 2);
        A02 = enumC171507zT3;
        EnumC171507zT enumC171507zT4 = new EnumC171507zT("SNOW_FALL", 3);
        A0A = enumC171507zT4;
        EnumC171507zT enumC171507zT5 = new EnumC171507zT("LIGHT_WEIGHT_REACTION_REPLY", 4);
        A07 = enumC171507zT5;
        EnumC171507zT enumC171507zT6 = new EnumC171507zT("FLOAT_TROPHIES", 5);
        A06 = enumC171507zT6;
        EnumC171507zT enumC171507zT7 = new EnumC171507zT("RAIN_MOONS", 6);
        A09 = enumC171507zT7;
        EnumC171507zT enumC171507zT8 = new EnumC171507zT("FLOAT_EMOJI", 7);
        A03 = enumC171507zT8;
        EnumC171507zT enumC171507zT9 = new EnumC171507zT("FLOAT_MAGIC_EMOJI", 8);
        A05 = enumC171507zT9;
        EnumC171507zT[] enumC171507zTArr = {enumC171507zT, enumC171507zT2, enumC171507zT3, enumC171507zT4, enumC171507zT5, enumC171507zT6, enumC171507zT7, enumC171507zT8, enumC171507zT9};
        A01 = enumC171507zTArr;
        A00 = AbstractC269016z.A00(enumC171507zTArr);
    }

    public EnumC171507zT(String str, int i) {
    }

    public static EnumC171507zT valueOf(String str) {
        return (EnumC171507zT) Enum.valueOf(EnumC171507zT.class, str);
    }

    public static EnumC171507zT[] values() {
        return (EnumC171507zT[]) A01.clone();
    }
}

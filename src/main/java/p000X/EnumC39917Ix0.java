package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ix0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39917Ix0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39917Ix0[] A01;
    public static final EnumC39917Ix0 A02;
    public static final EnumC39917Ix0 A03;
    public static final EnumC39917Ix0 A04;
    public final int containerHeightDip;
    public final EnumC40027Iyr stepHeight;

    static {
        EnumC39917Ix0 enumC39917Ix0 = new EnumC39917Ix0(EnumC40027Iyr.A10, "DEFAULT", 0, 20);
        A02 = enumC39917Ix0;
        EnumC39917Ix0 enumC39917Ix02 = new EnumC39917Ix0(EnumC40027Iyr.A11, "MEDIUM", 1, 16);
        A03 = enumC39917Ix02;
        EnumC39917Ix0 enumC39917Ix03 = new EnumC39917Ix0(EnumC40027Iyr.A12, "SMALL", 2, 14);
        A04 = enumC39917Ix03;
        EnumC39917Ix0[] enumC39917Ix0Arr = {enumC39917Ix0, enumC39917Ix02, enumC39917Ix03};
        A01 = enumC39917Ix0Arr;
        A00 = AbstractC269016z.A00(enumC39917Ix0Arr);
    }

    public EnumC39917Ix0(EnumC40027Iyr enumC40027Iyr, String str, int i, int i2) {
        this.containerHeightDip = i2;
        this.stepHeight = enumC40027Iyr;
    }

    public static EnumC39917Ix0 valueOf(String str) {
        return (EnumC39917Ix0) Enum.valueOf(EnumC39917Ix0.class, str);
    }

    public static EnumC39917Ix0[] values() {
        return (EnumC39917Ix0[]) A01.clone();
    }
}

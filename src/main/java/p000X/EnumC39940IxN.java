package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39940IxN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39940IxN[] A01;
    public static final EnumC39940IxN A02;
    public static final EnumC39940IxN A03;
    public static final EnumC39940IxN A04;
    public static final EnumC39940IxN A05;
    public static final EnumC39940IxN A06;
    public final EnumC40079Izt overflowIconSize;
    public final EnumC39909Iws size;
    public final int sizeDip;

    static {
        EnumC39940IxN enumC39940IxN = new EnumC39940IxN(EnumC40079Izt.SIZE_8, EnumC39909Iws.A03, "SIZE_16", 0, 16);
        A02 = enumC39940IxN;
        EnumC39940IxN enumC39940IxN2 = new EnumC39940IxN(EnumC40079Izt.SIZE_10, EnumC39909Iws.A05, "SIZE_20", 1, 20);
        A03 = enumC39940IxN2;
        EnumC39940IxN enumC39940IxN3 = new EnumC39940IxN(EnumC40079Izt.SIZE_12, EnumC39909Iws.A06, "SIZE_24", 2, 24);
        A04 = enumC39940IxN3;
        EnumC39940IxN enumC39940IxN4 = new EnumC39940IxN(EnumC40079Izt.SIZE_16, EnumC39909Iws.A08, "SIZE_32", 3, 32);
        A05 = enumC39940IxN4;
        EnumC39940IxN enumC39940IxN5 = new EnumC39940IxN(EnumC40079Izt.SIZE_24, EnumC39909Iws.A09, "SIZE_40", 4, 40);
        A06 = enumC39940IxN5;
        EnumC39940IxN[] enumC39940IxNArr = {enumC39940IxN, enumC39940IxN2, enumC39940IxN3, enumC39940IxN4, enumC39940IxN5};
        A01 = enumC39940IxNArr;
        A00 = AbstractC269016z.A00(enumC39940IxNArr);
    }

    public EnumC39940IxN(EnumC40079Izt enumC40079Izt, EnumC39909Iws enumC39909Iws, String str, int i, int i2) {
        this.size = enumC39909Iws;
        this.overflowIconSize = enumC40079Izt;
        this.sizeDip = i2;
    }

    public static EnumC39940IxN valueOf(String str) {
        return (EnumC39940IxN) Enum.valueOf(EnumC39940IxN.class, str);
    }

    public static EnumC39940IxN[] values() {
        return (EnumC39940IxN[]) A01.clone();
    }
}

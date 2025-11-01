package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iws, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39909Iws {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39909Iws[] A01;
    public static final EnumC39909Iws A02;
    public static final EnumC39909Iws A03;
    public static final EnumC39909Iws A04;
    public static final EnumC39909Iws A05;
    public static final EnumC39909Iws A06;
    public static final EnumC39909Iws A07;
    public static final EnumC39909Iws A08;
    public static final EnumC39909Iws A09;
    public static final EnumC39909Iws A0A;
    public static final EnumC39909Iws A0B;
    public static final EnumC39909Iws A0C;
    public static final EnumC39909Iws A0D;
    public static final EnumC39909Iws A0E;
    public final int sizeDip;

    static {
        EnumC39909Iws enumC39909Iws = new EnumC39909Iws("SIZE_16", 0, 16);
        A03 = enumC39909Iws;
        EnumC39909Iws enumC39909Iws2 = new EnumC39909Iws("SIZE_20", 1, 20);
        A05 = enumC39909Iws2;
        EnumC39909Iws enumC39909Iws3 = new EnumC39909Iws("SIZE_24", 2, 24);
        A06 = enumC39909Iws3;
        EnumC39909Iws enumC39909Iws4 = new EnumC39909Iws("SIZE_28", 3, 28);
        A07 = enumC39909Iws4;
        EnumC39909Iws enumC39909Iws5 = new EnumC39909Iws("SIZE_32", 4, 32);
        A08 = enumC39909Iws5;
        EnumC39909Iws enumC39909Iws6 = new EnumC39909Iws("SIZE_40", 5, 40);
        A09 = enumC39909Iws6;
        EnumC39909Iws enumC39909Iws7 = new EnumC39909Iws("SIZE_52", 6, 52);
        A0A = enumC39909Iws7;
        EnumC39909Iws enumC39909Iws8 = new EnumC39909Iws("SIZE_54", 7, 54);
        A0B = enumC39909Iws8;
        EnumC39909Iws enumC39909Iws9 = new EnumC39909Iws("SIZE_60", 8, 60);
        A0C = enumC39909Iws9;
        EnumC39909Iws enumC39909Iws10 = new EnumC39909Iws("SIZE_72", 9, 72);
        A0D = enumC39909Iws10;
        EnumC39909Iws enumC39909Iws11 = new EnumC39909Iws("SIZE_96", 10, 96);
        A0E = enumC39909Iws11;
        EnumC39909Iws enumC39909Iws12 = new EnumC39909Iws("SIZE_132", 11, 132);
        A02 = enumC39909Iws12;
        EnumC39909Iws enumC39909Iws13 = new EnumC39909Iws("SIZE_172", 12, 172);
        A04 = enumC39909Iws13;
        EnumC39909Iws[] enumC39909IwsArr = {enumC39909Iws, enumC39909Iws2, enumC39909Iws3, enumC39909Iws4, enumC39909Iws5, enumC39909Iws6, enumC39909Iws7, enumC39909Iws8, enumC39909Iws9, enumC39909Iws10, enumC39909Iws11, enumC39909Iws12, enumC39909Iws13};
        A01 = enumC39909IwsArr;
        A00 = AbstractC269016z.A00(enumC39909IwsArr);
    }

    public EnumC39909Iws(String str, int i, int i2) {
        this.sizeDip = i2;
    }

    public static EnumC39909Iws valueOf(String str) {
        return (EnumC39909Iws) Enum.valueOf(EnumC39909Iws.class, str);
    }

    public static EnumC39909Iws[] values() {
        return (EnumC39909Iws[]) A01.clone();
    }
}

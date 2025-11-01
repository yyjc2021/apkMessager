package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC125495vT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC125495vT[] A01;
    public static final EnumC125495vT A02;
    public static final EnumC125495vT A03;
    public static final EnumC125495vT A04;
    public static final EnumC125495vT A05;
    public static final EnumC125495vT A06;
    public static final EnumC125495vT A07;
    public static final EnumC125495vT A08;
    public static final EnumC125495vT A09;
    public static final EnumC125495vT A0A;
    public static final EnumC125495vT A0B;
    public static final EnumC125495vT A0C;
    public static final EnumC125495vT A0D;
    public static final EnumC125495vT A0E;
    public static final EnumC125495vT A0F;

    static {
        EnumC125495vT enumC125495vT = new EnumC125495vT("INSTANT_IN", 0);
        A02 = enumC125495vT;
        EnumC125495vT enumC125495vT2 = new EnumC125495vT("INSTANT_OUT", 1);
        A03 = enumC125495vT2;
        EnumC125495vT enumC125495vT3 = new EnumC125495vT("LONGER_IN", 2);
        A04 = enumC125495vT3;
        EnumC125495vT enumC125495vT4 = new EnumC125495vT("LONGER_OUT", 3);
        A05 = enumC125495vT4;
        EnumC125495vT enumC125495vT5 = new EnumC125495vT("LONG_IN", 4);
        A06 = enumC125495vT5;
        EnumC125495vT enumC125495vT6 = new EnumC125495vT("LONG_OUT", 5);
        A07 = enumC125495vT6;
        EnumC125495vT enumC125495vT7 = new EnumC125495vT("MEDIUM_IN", 6);
        A08 = enumC125495vT7;
        EnumC125495vT enumC125495vT8 = new EnumC125495vT("MEDIUM_OUT", 7);
        A09 = enumC125495vT8;
        EnumC125495vT enumC125495vT9 = new EnumC125495vT("SHORTER_IN", 8);
        A0A = enumC125495vT9;
        EnumC125495vT enumC125495vT10 = new EnumC125495vT("SHORTER_OUT", 9);
        A0B = enumC125495vT10;
        EnumC125495vT enumC125495vT11 = new EnumC125495vT("SHORTEST_IN", 10);
        A0C = enumC125495vT11;
        EnumC125495vT enumC125495vT12 = new EnumC125495vT("SHORTEST_OUT", 11);
        A0D = enumC125495vT12;
        EnumC125495vT enumC125495vT13 = new EnumC125495vT("SHORT_IN", 12);
        A0E = enumC125495vT13;
        EnumC125495vT enumC125495vT14 = new EnumC125495vT("SHORT_OUT", 13);
        A0F = enumC125495vT14;
        EnumC125495vT[] enumC125495vTArr = {enumC125495vT, enumC125495vT2, enumC125495vT3, enumC125495vT4, enumC125495vT5, enumC125495vT6, enumC125495vT7, enumC125495vT8, enumC125495vT9, enumC125495vT10, enumC125495vT11, enumC125495vT12, enumC125495vT13, enumC125495vT14};
        A01 = enumC125495vTArr;
        A00 = AbstractC269016z.A00(enumC125495vTArr);
    }

    public EnumC125495vT(String str, int i) {
    }

    public static EnumC125495vT valueOf(String str) {
        return (EnumC125495vT) Enum.valueOf(EnumC125495vT.class, str);
    }

    public static EnumC125495vT[] values() {
        return (EnumC125495vT[]) A01.clone();
    }

    public final int A00() {
        Integer num;
        switch (ordinal()) {
            case 0:
                num = C0RG.A00;
                break;
            case 1:
                num = C0RG.A01;
                break;
            case 2:
                num = C0RG.A0C;
                break;
            case 3:
                num = C0RG.A0N;
                break;
            case 4:
                num = C0RG.A0Y;
                break;
            case 5:
                num = C0RG.A0j;
                break;
            case 6:
                num = C0RG.A0u;
                break;
            case 7:
                num = C0RG.A15;
                break;
            case 8:
                num = C0RG.A1G;
                break;
            case 9:
                num = C0RG.A1O;
                break;
            case 10:
                num = C0RG.A02;
                break;
            case 11:
                num = C0RG.A03;
                break;
            case 12:
                num = C0RG.A04;
                break;
            case 13:
                num = C0RG.A05;
                break;
            default:
                throw C18N.A16();
        }
        C24750yX.A0G(num, 0);
        Integer numA00 = C41041qo.A00();
        C24750yX.A0G(numA00, 0);
        return C41051qp.A00(numA00).A8O(num);
    }
}

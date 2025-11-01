package p000X;

/* renamed from: X.GLo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34391GLo {
    public static final EnumC32503FMv A00(int i) {
        switch (i) {
            case 1:
                return EnumC32503FMv.A06;
            case 2:
                return EnumC32503FMv.A0C;
            case 3:
                return EnumC32503FMv.A09;
            case 4:
                return EnumC32503FMv.A0A;
            case 5:
                return EnumC32503FMv.A0D;
            case 6:
                return EnumC32503FMv.A03;
            default:
                switch (i) {
                    case 13:
                        return EnumC32503FMv.A0F;
                    case 14:
                        return EnumC32503FMv.A05;
                    case 15:
                        return EnumC32503FMv.A08;
                    case 16:
                        return EnumC32503FMv.A07;
                    case 17:
                        return EnumC32503FMv.A04;
                    case 18:
                        return EnumC32503FMv.A0I;
                    case 19:
                        return EnumC32503FMv.A0E;
                    case 20:
                        return EnumC32503FMv.A0H;
                    case 21:
                        return EnumC32503FMv.A0B;
                    case 22:
                        return EnumC32503FMv.A02;
                    case 23:
                        return EnumC32503FMv.A0G;
                    default:
                        return EnumC32503FMv.A0J;
                }
        }
    }

    public static final boolean A01(EnumC32503FMv enumC32503FMv) {
        return enumC32503FMv == EnumC32503FMv.A07 || enumC32503FMv == EnumC32503FMv.A08;
    }

    public static final boolean A02(EnumC32503FMv enumC32503FMv) {
        int iOrdinal = enumC32503FMv.ordinal();
        return iOrdinal == 1 || iOrdinal == 7 || iOrdinal == 2 || iOrdinal == 4 || iOrdinal == 16;
    }
}

package p000X;

/* renamed from: X.3uT */
/* loaded from: classes3.dex */
public abstract class AbstractC83623uT {
    public static Object A00(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku) {
        Class cls = abstractC38111ku._class;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C != null) {
            int iOrdinal = enumC39391nPA2C.ordinal();
            if (iOrdinal != 7) {
                if (iOrdinal != 8) {
                    if (iOrdinal != 9) {
                        if (iOrdinal != 10) {
                            if (iOrdinal == 11 && cls.isAssignableFrom(Boolean.class)) {
                                return Boolean.FALSE;
                            }
                        } else if (cls.isAssignableFrom(Boolean.class)) {
                            return Boolean.TRUE;
                        }
                    } else if (cls.isAssignableFrom(Double.class)) {
                        return Double.valueOf(abstractC78133k5.A1d());
                    }
                } else if (cls.isAssignableFrom(Integer.class)) {
                    return Integer.valueOf(abstractC78133k5.A1f());
                }
            } else if (cls.isAssignableFrom(String.class)) {
                return abstractC78133k5.A24();
            }
        }
        return null;
    }

    public abstract PeW A03();

    public abstract AbstractC83623uT A04(InterfaceC56093Rvi interfaceC56093Rvi);

    public abstract Object A05(AbstractC78133k5 abstractC78133k5, C4MV c4mv);

    public abstract Object A06(AbstractC78133k5 abstractC78133k5, C4MV c4mv);

    public abstract Object A07(AbstractC78133k5 abstractC78133k5, C4MV c4mv);

    public abstract Object A08(AbstractC78133k5 abstractC78133k5, C4MV c4mv);
}

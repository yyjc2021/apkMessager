package p000X;

/* renamed from: X.Jcd */
/* loaded from: classes8.dex */
public abstract class AbstractC41128Jcd {
    public static final C26T A00(C1GB c1gb, C1GB c1gb2, C479229a c479229a, C29X c29x, C40356JAz c40356JAz) {
        C28u c28u;
        EnumC49622Gn enumC49622Gn;
        int iIntValue = c40356JAz.A0N.intValue();
        if (iIntValue == 0) {
            c28u = C28u.FLEX_START;
        } else if (iIntValue == 1) {
            c28u = C28u.CENTER;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            c28u = C28u.FLEX_END;
        }
        int iIntValue2 = c40356JAz.A0O.intValue();
        if (iIntValue2 == 0) {
            enumC49622Gn = EnumC49622Gn.FLEX_START;
        } else if (iIntValue2 == 1) {
            enumC49622Gn = EnumC49622Gn.CENTER;
        } else {
            if (iIntValue2 != 2) {
                throw C18N.A16();
            }
            enumC49622Gn = EnumC49622Gn.FLEX_END;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6);
        c2h4A0O.A00(c1gb2);
        return C2H5.A0L(c41681s6, c2h4A0O, c29x, c28u, enumC49622Gn);
    }

    public static final C29X A01(C29X c29x, C40356JAz c40356JAz, String str, boolean z) {
        if (str != null) {
            C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A0N, str, 0);
            if (c29x == C29X.A02) {
                c29x = null;
            }
            c29x = AbstractC165607oQ.A0d(c29x, c61692qyA0t);
        }
        Integer num = C0RG.A01;
        C61692qy c61692qyA0S = AbstractC165617oR.A0S(num, Boolean.valueOf(z));
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(c29x, c61692qyA0S), C0RG.A0u, 0, AbstractC22352AkD.A05(c40356JAz.A07));
        long jA05 = AbstractC22352AkD.A05(c40356JAz.A09);
        return C61672qw.A00(AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA00, AbstractC165607oQ.A0s(C0RG.A1G, 0, jA05), 0, AbstractC22352AkD.A05(c40356JAz.A0A)), AbstractC165607oQ.A0s(C0RG.A02, 0, AbstractC22352AkD.A05(c40356JAz.A04)), 0, AbstractC22352AkD.A05(c40356JAz.A02)), num, 1.0f, 1);
    }
}

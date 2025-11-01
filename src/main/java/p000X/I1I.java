package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class I1I extends AbstractC41794Jnh {
    public static final I1I A04(I1I i1i, C41681s6 c41681s6, EnumC51922Rv enumC51922Rv, String str) {
        AbstractC22353AkE.A1U(c41681s6);
        return (I1I) i1i.A0J(null, AbstractC165607oQ.A0d(null, new C123305rI(c41681s6, enumC51922Rv, str)));
    }

    public static final I1I A05(I1I i1i, C2H6 c2h6) {
        return A0G(i1i, null, c2h6, null, null, null, null, null, null, null);
    }

    public static final I1I A06(I1I i1i, C2H6 c2h6) {
        return A0G(i1i, c2h6, null, null, null, null, null, null, null, null);
    }

    public static final I1I A07(I1I i1i, C2H6 c2h6) {
        return A0G(i1i, null, null, null, null, c2h6, null, null, null, null);
    }

    public static final I1I A08(I1I i1i, C2H6 c2h6) {
        return A0G(i1i, null, null, null, null, null, null, null, null, c2h6);
    }

    public static final I1I A09(I1I i1i, C2H6 c2h6) {
        return A0G(i1i, null, null, null, null, null, null, c2h6, null, null);
    }

    public static final I1I A0A(I1I i1i, C2H6 c2h6) {
        return A0G(i1i, null, null, null, null, null, c2h6, null, null, null);
    }

    public static final I1I A0B(I1I i1i, C2H6 c2h6) {
        return A0G(i1i, null, null, null, c2h6, null, null, null, null, null);
    }

    public static final I1I A0C(I1I i1i, C2H6 c2h6, C2H6 c2h62) {
        return A0G(i1i, null, c2h6, c2h62, null, null, null, null, null, null);
    }

    public static final I1I A0D(I1I i1i, C2H6 c2h6, C2H6 c2h62) {
        C29X c29xA0d = C29X.A02;
        if (c2h6 != null) {
            c29xA0d = C61682qx.A00(null, C0RG.A0N, 1, c2h6.A00);
        }
        if (c2h62 != null) {
            C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0Y, 1, c2h62.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0s);
        }
        return (I1I) i1i.A0J(null, c29xA0d);
    }

    public static final I1I A0E(I1I i1i, C2H6 c2h6, C2H6 c2h62, C2H6 c2h63, C2H6 c2h64) {
        return A0G(i1i, null, null, null, c2h6, c2h62, c2h63, c2h64, null, null);
    }

    public static final I1I A0F(I1I i1i, C2H6 c2h6, C2H6 c2h62, C2H6 c2h63, C2H6 c2h64) {
        C29X c29xA0d = C29X.A02;
        if (c2h6 != null) {
            c29xA0d = C61682qx.A00(null, C0RG.A0C, 1, c2h6.A00);
        }
        if (c2h62 != null) {
            C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0N, 1, c2h62.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0s);
        }
        if (c2h63 != null) {
            C61682qx c61682qxA0s2 = AbstractC165607oQ.A0s(C0RG.A0Y, 1, c2h63.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0s2);
        }
        if (c2h64 != null) {
            C61682qx c61682qxA0s3 = AbstractC165607oQ.A0s(C0RG.A0j, 1, c2h64.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0s3);
        }
        return (I1I) i1i.A0J(null, c29xA0d);
    }

    public static final I1I A0G(I1I i1i, C2H6 c2h6, C2H6 c2h62, C2H6 c2h63, C2H6 c2h64, C2H6 c2h65, C2H6 c2h66, C2H6 c2h67, C2H6 c2h68, C2H6 c2h69) {
        Map mapA0D = C05A.A0D(C18N.A17(AnonymousClass277.ALL, c2h6), C18N.A17(AnonymousClass277.HORIZONTAL, c2h62), C18N.A17(AnonymousClass277.VERTICAL, c2h63), C18N.A17(AnonymousClass277.START, c2h64), C18N.A17(AnonymousClass277.TOP, c2h65), C18N.A17(AnonymousClass277.END, c2h66), C18N.A17(AnonymousClass277.BOTTOM, c2h67), C18N.A17(AnonymousClass277.LEFT, c2h68), C18N.A17(AnonymousClass277.RIGHT, c2h69));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA12 = AnonymousClass001.A12(mapA0D);
        while (true) {
            if (!itA12.hasNext()) {
                break;
            }
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            C2H6 c2h610 = (C2H6) entryA13.getValue();
            if (c2h610 != null) {
                AbstractC22356AkH.A1V(key, AbstractC22352AkD.A0f(c2h610.A00), arrayListA0t);
            }
        }
        Map mapA08 = C05A.A08(arrayListA0t);
        C29X c29xA0d = C29X.A02;
        if (c2h6 != null) {
            c29xA0d = C61682qx.A00(null, C0RG.A0I, 0, c2h6.A00);
        }
        if (c2h62 != null) {
            C61682qx c61682qxA0m = AbstractC36437HSs.A0m(C0RG.A0G, c2h62.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m);
        }
        if (c2h63 != null) {
            C61682qx c61682qxA0m2 = AbstractC36437HSs.A0m(C0RG.A0H, c2h63.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m2);
        }
        if (c2h64 != null) {
            C61682qx c61682qxA0m3 = AbstractC36437HSs.A0m(C0RG.A09, c2h64.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m3);
        }
        if (c2h65 != null) {
            C61682qx c61682qxA0m4 = AbstractC36437HSs.A0m(C0RG.A0A, c2h65.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m4);
        }
        if (c2h66 != null) {
            C61682qx c61682qxA0m5 = AbstractC36437HSs.A0m(C0RG.A0B, c2h66.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m5);
        }
        if (c2h67 != null) {
            C61682qx c61682qxA0m6 = AbstractC36437HSs.A0m(C0RG.A0D, c2h67.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m6);
        }
        if (c2h68 != null) {
            C61682qx c61682qxA0m7 = AbstractC36437HSs.A0m(C0RG.A0E, c2h68.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m7);
        }
        if (c2h69 != null) {
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d != c29xA0d ? c29xA0d : null, AbstractC36437HSs.A0m(C0RG.A0F, c2h69.A00));
        }
        C40802JTd c40802JTd = i1i.A00;
        Map mapA0w = c40802JTd.A04;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
        }
        LinkedHashMap linkedHashMapA05 = C05A.A05(mapA0w, mapA08);
        CharSequence charSequence = c40802JTd.A03;
        CharSequence charSequence2 = c40802JTd.A02;
        C11760Vo c11760Vo = c40802JTd.A00;
        Boolean bool = c40802JTd.A01;
        C40802JTd c40802JTd2 = new C40802JTd();
        c40802JTd2.A04 = linkedHashMapA05;
        c40802JTd2.A03 = charSequence;
        c40802JTd2.A02 = charSequence2;
        c40802JTd2.A00 = c11760Vo;
        c40802JTd2.A01 = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (I1I) i1i.A0J(c40802JTd2, c29xA0d);
    }

    public final I1I A0O() {
        C29Y c29y = C29X.A02;
        return (I1I) AbstractC41794Jnh.A0H(this, C0RG.A00, true, 0);
    }

    public final I1I A0P(C28u c28u) {
        AbstractC22353AkE.A1U(c28u);
        return (I1I) AbstractC41794Jnh.A0H(this, C0RG.A00, c28u, 1);
    }

    public final I1I A0Q(C2GD c2gd) {
        C29Y c29y = C29X.A02;
        return (I1I) AbstractC41794Jnh.A0H(this, C0RG.A0Y, c2gd, 1);
    }

    public final I1I A0R(String str) {
        C29Y c29y = C29X.A02;
        return (I1I) AbstractC41794Jnh.A0H(this, C0RG.A01, str, 0);
    }
}

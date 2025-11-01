package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class HTO extends I1I {
    public static final I1H A00 = new I1H();

    public HTO() {
        C29X c29x = new C29X(null, null);
        C40802JTd c40802JTd = C40802JTd.A05;
        C24750yX.A0G(c40802JTd, 2);
        AbstractC41794Jnh.A0I(c40802JTd, this, c29x);
    }

    public static final HTO A00(HTO hto, C2H6 c2h6) {
        C29X c29xA00 = C29X.A02;
        if (c2h6 != null) {
            c29xA00 = C61682qx.A00(null, C0RG.A07, 0, c2h6.A00);
        }
        return (HTO) hto.A0J(null, c29xA00);
    }

    public static final HTO A01(HTO hto, C2H6 c2h6) {
        C29X c29xA00 = C29X.A02;
        if (c2h6 != null) {
            c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, c2h6.A00);
        }
        return (HTO) hto.A0J(null, c29xA00);
    }

    public static final HTO A02(HTO hto, C2H6 c2h6, C2H6 c2h62, C2H6 c2h63, C2H6 c2h64) {
        C29X c29xA0d = C29X.A02;
        if (c2h6 != null) {
            c29xA0d = C61682qx.A00(null, C0RG.A06, 0, c2h6.A00);
        }
        if (c2h62 != null) {
            C61682qx c61682qxA0m = AbstractC36437HSs.A0m(C0RG.A07, c2h62.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m);
        }
        if (c2h63 != null) {
            C61682qx c61682qxA0m2 = AbstractC36437HSs.A0m(C0RG.A1O, c2h63.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m2);
        }
        if (c2h64 != null) {
            C61682qx c61682qxA0m3 = AbstractC36437HSs.A0m(C0RG.A03, c2h64.A00);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61682qxA0m3);
        }
        return (HTO) hto.A0J(null, c29xA0d);
    }

    public static final HTO A03(HTO hto, Float f, Float f2) {
        C29X c29xA0d = C29X.A02;
        if (f != null) {
            c29xA0d = C61672qw.A00(null, C0RG.A01, f.floatValue(), 1);
        }
        if (f2 != null) {
            C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A0C, f2.floatValue(), 1);
            if (c29xA0d == c29xA0d) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61672qwA0q);
        }
        return (HTO) hto.A0J(null, c29xA0d);
    }

    public final HTO A0S(float f) {
        C29Y c29y = C29X.A02;
        return (HTO) A0J(null, AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, f, 0)));
    }

    public final HTO A0T(long j) {
        C29Y c29y = C29X.A02;
        return (HTO) A0J(null, C61682qx.A00(null, C0RG.A0C, 0, j));
    }

    public final HTO A0U(long j) {
        C29Y c29y = C29X.A02;
        return (HTO) A0J(null, C61682qx.A00(null, C0RG.A00, 0, j));
    }

    public final HTO A0V(C1287664v c1287664v) {
        AbstractC22353AkE.A1U(c1287664v);
        return (HTO) AbstractC41794Jnh.A0H(this, C0RG.A01, c1287664v, 1);
    }

    public final HTO A0W(Function1 function1) {
        C29Y c29y = C29X.A02;
        return (HTO) AbstractC41794Jnh.A0H(this, C0RG.A1G, function1, 2);
    }

    public final HTO A0X(boolean z) {
        C29Y c29y = C29X.A02;
        return (HTO) AbstractC41794Jnh.A0H(this, C0RG.A0F, Boolean.valueOf(z), 2);
    }

    public final HTO A0Y(boolean z) {
        C29Y c29y = C29X.A02;
        return (HTO) AbstractC41794Jnh.A0H(this, C0RG.A0u, Boolean.valueOf(z), 2);
    }
}

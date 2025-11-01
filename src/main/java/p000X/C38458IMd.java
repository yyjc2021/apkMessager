package p000X;

import android.graphics.Typeface;

/* renamed from: X.IMd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38458IMd extends C1H4 {
    public int A00;
    public NG9 A01;
    public IFH A02;
    public IFH A03;
    public C29W A04;

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010b A[PHI: r2
      0x010b: PHI (r2v1 X.2H6) = (r2v10 X.2H6), (r2v11 X.2H6) binds: [B:14:0x005d, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        long jA04;
        C2H6 c2h6A0f;
        long jA042;
        C2H6 c2h6A0f2;
        Typeface typefaceA01;
        IFH ifh;
        C24750yX.A0G(c479229a, 0);
        long jA0B = AbstractC165627oS.A0B();
        C28u c28u = C28u.CENTER;
        C2H6 c2h6A0f3 = AbstractC22352AkD.A0f(jA0B);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        IFH ifh2 = this.A02;
        if (ifh2 != null) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            AbstractC165627oS.A1G((C1GB) ifh2.A02, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C29W c29w = this.A04;
        C29W c29w2 = C29W.A02;
        if (c29w == c29w2 && ifh2 == null) {
            IFH ifh3 = this.A03;
            if (ifh3 == null) {
                c2h6A0f = null;
                if (this.A03 == null) {
                    jA042 = AbstractC165617oR.A04();
                } else {
                    if (ifh2 == null) {
                        c2h6A0f2 = null;
                        if (c2h6A0f != null) {
                            c29xA00 = C61682qx.A00(c29xA00, C0RG.A09, 0, c2h6A0f.A00);
                        }
                        if (c2h6A0f2 != null) {
                            c29xA00 = C61682qx.A00(c29xA00, C0RG.A0B, 0, c2h6A0f2.A00);
                        }
                        C41681s6 c41681s63 = c2h4A0V.A00;
                        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                        C41681s6 c41681s64 = c2h4A0V2.A00;
                        String strA0P = c41681s64.A0P(this.A00);
                        JV7 jv7 = this.A01.A0G;
                        int iA02 = C41601rw.A02.A02(jv7.A00);
                        long jA0A = AbstractC165637oT.A0A(18.0f);
                        typefaceA01 = AbstractC41982JtD.A01(jv7.A00, C41966Jsb.A02(c41681s64), EnumC40022Iym.A0I);
                        if (typefaceA01 == null) {
                            typefaceA01 = Typeface.DEFAULT_BOLD;
                            C24750yX.A0D(typefaceA01);
                        }
                        long jA043 = AbstractC165617oR.A04();
                        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s64, strA0P, 0, iA02);
                        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA0A);
                        AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA043);
                        AbstractC165637oT.A1G(c2imA0Y, c29w, false);
                        c2imA0Y.A2T();
                        c2imA0Y.A33(null);
                        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA043), true, false);
                        AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s63, c2h4A0V2, c2h4A0V, c29xA00);
                        ifh = this.A03;
                        if (ifh != null) {
                            AbstractC165627oS.A1G((C1GB) ifh.A02, c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V);
                        }
                        return C2H5.A0g(c41681s6, c2h4A0V, null, c2h6A0f3, null, c28u, null, null, false);
                    }
                    jA042 = Double.doubleToRawLongBits(Double.longBitsToDouble(ifh2.A01) + Double.longBitsToDouble(jA0B));
                }
                c2h6A0f2 = AbstractC22352AkD.A0f(jA042);
                if (c2h6A0f != null) {
                }
                if (c2h6A0f2 != null) {
                }
                C41681s6 c41681s632 = c2h4A0V.A00;
                C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s632);
                C41681s6 c41681s642 = c2h4A0V22.A00;
                String strA0P2 = c41681s642.A0P(this.A00);
                JV7 jv72 = this.A01.A0G;
                int iA022 = C41601rw.A02.A02(jv72.A00);
                long jA0A2 = AbstractC165637oT.A0A(18.0f);
                typefaceA01 = AbstractC41982JtD.A01(jv72.A00, C41966Jsb.A02(c41681s642), EnumC40022Iym.A0I);
                if (typefaceA01 == null) {
                }
                long jA0432 = AbstractC165617oR.A04();
                C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s642, strA0P2, 0, iA022);
                AbstractC165637oT.A1D(c2h4A0V22, c2imA0Y2, 0, jA0A2);
                AbstractC165647oU.A0r(typefaceA01, c2h4A0V22, c2imA0Y2, jA0432);
                AbstractC165637oT.A1G(c2imA0Y2, c29w, false);
                c2imA0Y2.A2T();
                c2imA0Y2.A33(null);
                AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V22, c2imA0Y2, jA0432), true, false);
                AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y2), c41681s632, c2h4A0V22, c2h4A0V, c29xA00);
                ifh = this.A03;
                if (ifh != null) {
                }
                return C2H5.A0g(c41681s6, c2h4A0V, null, c2h6A0f3, null, c28u, null, null, false);
            }
            jA04 = Double.doubleToRawLongBits(Double.longBitsToDouble(ifh3.A01) + Double.longBitsToDouble(jA0B));
        } else {
            jA04 = AbstractC165617oR.A04();
        }
        c2h6A0f = AbstractC22352AkD.A0f(jA04);
        if (c29w == c29w2) {
            if (this.A03 == null) {
            }
            c2h6A0f2 = AbstractC22352AkD.A0f(jA042);
        }
        if (c2h6A0f != null) {
        }
        if (c2h6A0f2 != null) {
        }
        C41681s6 c41681s6322 = c2h4A0V.A00;
        C2H4 c2h4A0V222 = AbstractC165627oS.A0V(c41681s6322);
        C41681s6 c41681s6422 = c2h4A0V222.A00;
        String strA0P22 = c41681s6422.A0P(this.A00);
        JV7 jv722 = this.A01.A0G;
        int iA0222 = C41601rw.A02.A02(jv722.A00);
        long jA0A22 = AbstractC165637oT.A0A(18.0f);
        typefaceA01 = AbstractC41982JtD.A01(jv722.A00, C41966Jsb.A02(c41681s6422), EnumC40022Iym.A0I);
        if (typefaceA01 == null) {
        }
        long jA04322 = AbstractC165617oR.A04();
        C2IM c2imA0Y22 = AbstractC165637oT.A0Y(c41681s6422, strA0P22, 0, iA0222);
        AbstractC165637oT.A1D(c2h4A0V222, c2imA0Y22, 0, jA0A22);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V222, c2imA0Y22, jA04322);
        AbstractC165637oT.A1G(c2imA0Y22, c29w, false);
        c2imA0Y22.A2T();
        c2imA0Y22.A33(null);
        AbstractC165647oU.A17(c2imA0Y22, AbstractC165627oS.A07(c2h4A0V222, c2imA0Y22, jA04322), true, false);
        AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y22), c41681s6322, c2h4A0V222, c2h4A0V, c29xA00);
        ifh = this.A03;
        if (ifh != null) {
        }
        return C2H5.A0g(c41681s6, c2h4A0V, null, c2h6A0f3, null, c28u, null, null, false);
    }
}

package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fds.text.FDSText;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRP extends C1H4 {
    public final int A00;
    public final EnumC39899Iwi A01;
    public final int A02;
    public final I1L A03;
    public final C40256J6t A04;
    public final EnumC39917Ix0 A05;
    public final EnumC39943IxQ A06;
    public final String A07;
    public final boolean A08;

    public IRP(I1L i1l, EnumC39899Iwi enumC39899Iwi, C40256J6t c40256J6t, EnumC39917Ix0 enumC39917Ix0, EnumC39943IxQ enumC39943IxQ, String str, int i, int i2, boolean z) {
        this.A05 = enumC39917Ix0;
        this.A06 = enumC39943IxQ;
        this.A00 = i;
        this.A02 = i2;
        this.A04 = c40256J6t;
        this.A08 = z;
        this.A07 = str;
        this.A01 = enumC39899Iwi;
        this.A03 = i1l;
    }

    private final C25258BtE A05(C41681s6 c41681s6) {
        long jA07;
        EnumC40031Iyv enumC40031Iyv;
        EnumC39943IxQ enumC39943IxQ = this.A06;
        int iA00 = JCW.A00(enumC39943IxQ.backgroundColor, c41681s6);
        int iA002 = JCW.A00(enumC39943IxQ.foregroundColor, c41681s6);
        int i = this.A00;
        if (i < 20) {
            enumC40031Iyv = EnumC40031Iyv.A0m;
        } else {
            if (i >= 40) {
                jA07 = AbstractC22356AkH.A07();
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(99.0d);
                int iA02 = AbstractC066207a.A02(this.A02, 0, i);
                C40256J6t c40256J6t = this.A04;
                long jA04 = AbstractC22352AkD.A04(C41966Jsb.A02(c41681s6).A01(this.A05.stepHeight));
                C25258BtE c25258BtE = new C25258BtE();
                c25258BtE.A00 = iA00;
                c25258BtE.A01 = iA002;
                c25258BtE.A06 = jA07;
                c25258BtE.A04 = jDoubleToRawLongBits;
                c25258BtE.A05 = jA04;
                c25258BtE.A03 = i;
                c25258BtE.A02 = iA02;
                c25258BtE.A07 = c40256J6t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25258BtE;
            }
            enumC40031Iyv = EnumC40031Iyv.A0o;
        }
        jA07 = AbstractC41930Jrv.A03(enumC40031Iyv, c41681s6);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(99.0d);
        int iA022 = AbstractC066207a.A02(this.A02, 0, i);
        C40256J6t c40256J6t2 = this.A04;
        long jA042 = AbstractC22352AkD.A04(C41966Jsb.A02(c41681s6).A01(this.A05.stepHeight));
        C25258BtE c25258BtE2 = new C25258BtE();
        c25258BtE2.A00 = iA00;
        c25258BtE2.A01 = iA002;
        c25258BtE2.A06 = jA07;
        c25258BtE2.A04 = jDoubleToRawLongBits2;
        c25258BtE2.A05 = jA042;
        c25258BtE2.A03 = i;
        c25258BtE2.A02 = iA022;
        c25258BtE2.A07 = c40256J6t2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25258BtE2;
    }

    private final FDSText A06(C41681s6 c41681s6) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(c41681s6.A0P(2132022717), Integer.valueOf(this.A02), Integer.valueOf(this.A00));
        C24750yX.A0C(strLocaleSafe);
        EnumC39850Ivv enumC39850Ivv = EnumC39850Ivv.A0Q;
        EnumC39943IxQ enumC39943IxQ = this.A06;
        EnumC41571rt enumC41571rt = enumC39943IxQ.labelColor;
        EnumC39824IvV enumC39824IvV = enumC39943IxQ.parentContentType;
        long jA03 = AbstractC41930Jrv.A03(EnumC40031Iyv.A1d, c41681s6);
        I1H i1h = HTO.A00;
        EnumC39899Iwi enumC39899Iwi = this.A01;
        I1I i1iA0P = i1h.A0P(enumC39899Iwi.alignment);
        long jA04 = (enumC39899Iwi == EnumC39899Iwi.A04 || enumC39899Iwi == EnumC39899Iwi.A07 || enumC39899Iwi == EnumC39899Iwi.A02) ? jA03 : AbstractC165617oR.A04();
        long jA042 = (enumC39899Iwi == EnumC39899Iwi.A06 || enumC39899Iwi == EnumC39899Iwi.A08 || enumC39899Iwi == EnumC39899Iwi.A03) ? jA03 : AbstractC165617oR.A04();
        long jA043 = (enumC39899Iwi == EnumC39899Iwi.A02 || enumC39899Iwi == EnumC39899Iwi.A03) ? jA03 : AbstractC165617oR.A04();
        if (enumC39899Iwi != EnumC39899Iwi.A07 && enumC39899Iwi != EnumC39899Iwi.A08) {
            jA03 = AbstractC165617oR.A04();
        }
        return new FDSText(enumC41571rt, HTO.A03((HTO) ((HTO) I1I.A0E(i1iA0P, AbstractC22352AkD.A0f(jA04), AbstractC22352AkD.A0f(jA043), AbstractC22352AkD.A0f(jA042), AbstractC22352AkD.A0f(jA03))).A0Y(false).A0K(EnumC49692Gu.A04), null, AbstractC22355AkG.A0o()), enumC39850Ivv, enumC39824IvV, null, strLocaleSafe);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x002a A[PHI: r0 r1
      0x002a: PHI (r0v12 X.I1L) = (r0v10 X.I1L), (r0v13 X.I1L) binds: [B:34:0x0055, B:26:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r1v7 X.29X) = (r1v4 X.29X), (r1v9 X.29X) binds: [B:34:0x0055, B:26:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C29X A07(C41681s6 c41681s6) {
        C29X c29xA0M;
        I1L i1l;
        boolean z = this.A08;
        C29X c29x = null;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1);
        if (z) {
            c29xA0M = AbstractC165607oQ.A0d(c29xA00, c61672qwA0q);
            String str = this.A07;
            if (str != null) {
                c29xA0M = C61692qy.A01(c29xA0M, C0RG.A0N, str, 0);
            }
            i1l = this.A03;
            if (i1l != null) {
                c29x = i1l.A01;
            }
        } else {
            c29xA0M = AbstractC22362AkN.A0M(C61682qx.A00(AbstractC165607oQ.A0d(c29xA00, c61672qwA0q), C0RG.A0G, 0, AbstractC41930Jrv.A03(EnumC40031Iyv.A1W, c41681s6)), this.A05.containerHeightDip, 0);
            String str2 = this.A07;
            if (str2 != null) {
                c29xA0M = AbstractC165637oT.A0U(c29xA0M, str2, 0);
            }
            i1l = this.A03;
            if (i1l != null) {
            }
        }
        return c29xA0M.A00(c29x);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (this.A00 < 1) {
            return null;
        }
        EnumC39899Iwi enumC39899Iwi = this.A01;
        if (enumC39899Iwi == EnumC39899Iwi.A05 && this.A08) {
            return A05(c479229a.A06);
        }
        EnumC39899Iwi enumC39899Iwi2 = EnumC39899Iwi.A06;
        if (enumC39899Iwi == enumC39899Iwi2 || enumC39899Iwi == EnumC39899Iwi.A04) {
            C41681s6 c41681s6 = c479229a.A06;
            C29X c29xA07 = A07(c41681s6);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            if (enumC39899Iwi == enumC39899Iwi2) {
                c2h4A0V.A00(A06(c2h4A0V.A00));
            }
            C41681s6 c41681s62 = c2h4A0V.A00;
            c2h4A0V.A00(A05(c41681s62));
            if (enumC39899Iwi == EnumC39899Iwi.A04) {
                c2h4A0V.A00(A06(c41681s62));
            }
            return C2H5.A0W(c41681s6, c2h4A0V, c29xA07);
        }
        C41681s6 c41681s63 = c479229a.A06;
        C29X c29xA072 = A07(c41681s63);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        if (enumC39899Iwi == EnumC39899Iwi.A07 || enumC39899Iwi == EnumC39899Iwi.A08) {
            c2h4A0V2.A00(A06(c2h4A0V2.A00));
        }
        C41681s6 c41681s64 = c2h4A0V2.A00;
        c2h4A0V2.A00(A05(c41681s64));
        if (enumC39899Iwi == EnumC39899Iwi.A02 || enumC39899Iwi == EnumC39899Iwi.A03) {
            c2h4A0V2.A00(A06(c41681s64));
        }
        return C2H5.A0F(c41681s63, c2h4A0V2, c29xA072);
    }
}

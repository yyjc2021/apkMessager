package p000X;

import android.app.Activity;
import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01903;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRC extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("PreloadsSocialProofInstallScreen");
    public FbUserSession A00;
    public C23105AxC A01;
    public C34415GQg A02;

    private final int A05() {
        int iA08 = C18N.A08(C1CO.A03(), 72621398692921949L);
        if (iA08 == 1) {
            return 2132026991;
        }
        if (iA08 == 2) {
            return 2132026992;
        }
        if (iA08 != 3) {
            return iA08 != 4 ? 2132020864 : 2132026994;
        }
        return 2132026993;
    }

    private final C26T A06(C1GB c1gb, C41681s6 c41681s6, InterfaceC881248q interfaceC881248q, C2JG c2jg, C2JG c2jg2, C27295CsA c27295CsA, InterfaceC30055E6s interfaceC30055E6s, MZH mzh, boolean z, boolean z2) {
        I1F i1fA00;
        String strA08;
        C1GB c1gbA0P;
        I1D i1d = new I1D(c41681s6);
        i1d.A04 = true;
        i1d.A03 = AbstractC165627oS.A1Y(c2jg);
        i1d.A01 = EnumC39874IwJ.A02;
        i1d.A0k(AbstractC480029j.A08(interfaceC881248q, 2132035547));
        i1d.A0e(AnonymousClass277.VERTICAL, 10.0f);
        if (!z || c27295CsA == null) {
            i1fA00 = JCK.A00(c41681s6);
            strA08 = AbstractC480029j.A08(interfaceC881248q, 2132035547);
        } else {
            i1fA00 = JCK.A00(c41681s6);
            strA08 = AbstractC22356AkH.A0t(interfaceC881248q, c27295CsA.A01, c27295CsA.A00, 2132035548);
        }
        i1fA00.A0t(strA08);
        i1d.A00 = i1fA00;
        i1d.A02 = AbstractC165607oQ.A0b(new C29977E3s(c2jg, 2));
        C1GB c1gbA0T = i1d.A0T(A03);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jg2);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        if (!zA1Y) {
            Integer num = C0RG.A00;
            C29X c29xA0K = AbstractC165637oT.A0K(C61672qw.A00(c29xA00, num, 100.0f, 0), AbstractC165607oQ.A0s(C0RG.A08, 0, AbstractC165627oS.A0H()), 0, AbstractC22358AkJ.A08());
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            c2h4A0V.A00(z2 ? c1gb : null);
            c2h4A0V.A00(c1gbA0T);
            c2h4A0V.A00(new C38567IQi(null, null, EnumC39762IuV.A02, EnumC39829Iva.A02, num, AbstractC480029j.A08(c2h4A0V, 2132024219), new C22428AlS(7, c2jg2, interfaceC30055E6s, mzh, this), true));
            return C2H5.A05(c41681s6AgU, c2h4A0V, c29xA0K);
        }
        C29X c29xA0L = AbstractC165637oT.A0L(C61672qw.A00(c29xA00, C0RG.A00, 100.0f, 0), AbstractC165607oQ.A0r(0, AbstractC165627oS.A0H()), 0, Double.doubleToRawLongBits(30.0d));
        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
        FbUserSession fbUserSession = this.A00;
        C23105AxC c23105AxC = this.A01;
        boolean zA1Y2 = AbstractC165627oS.A1Y(c2jg);
        if (c23105AxC == null) {
            c1gbA0P = AbstractC22352AkD.A0P();
        } else {
            c23105AxC.A02(zA1Y2);
            C34415GQg c34415GQg = this.A02;
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(c34415GQg, 2);
            IPQ ipq = new IPQ();
            ipq.A00 = fbUserSession;
            ipq.A03 = c34415GQg;
            ipq.A02 = c23105AxC;
            ipq.A04 = zA1Y2;
            ipq.A01 = c2jg2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0P = ipq;
        }
        c2h4A0V2.A00(c1gbA0P);
        return C2H5.A05(c41681s6AgU2, c2h4A0V2, c29xA0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020a A[PHI: r7 r46 r47
      0x020a: PHI (r7v1 boolean) = (r7v10 boolean), (r7v11 boolean) binds: [B:119:0x00d1, B:116:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x020a: PHI (r46v2 boolean) = (r46v4 boolean), (r46v5 boolean) binds: [B:119:0x00d1, B:116:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x020a: PHI (r47v1 boolean) = (r47v3 boolean), (r47v4 boolean) binds: [B:119:0x00d1, B:116:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020d A[PHI: r46
      0x020d: PHI (r46v1 boolean) = (r46v5 boolean), (r46v5 boolean), (r46v6 boolean) binds: [B:113:0x00c5, B:114:0x00c7, B:112:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0219  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C26T c26tA0E;
        int i;
        int i2;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context contextA00 = C41681s6.A00(c41681s6A0N);
        MZH mzh = (MZH) C28231Dh.A01(contextA00, 132487);
        Activity activityA00 = AbstractC460220k.A00(contextA00);
        if (activityA00 == null) {
            return AbstractC22352AkD.A0P();
        }
        InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) AbstractC41083Jbs.A00(this.A01.A07, c479229a);
        C2JI.A00(c479229a, new C22371AkX(46, interfaceC30055E6s, this), AbstractC22352AkD.A1a());
        C27295CsA c27295CsA = interfaceC30055E6s instanceof EC4 ? new C27295CsA(contextA00, (EC4) interfaceC30055E6s) : null;
        C2JG c2jgA00 = C2JB.A00(c479229a, C43467Kfw.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43468Kfx.A00);
        I0V i0v = new I0V(c41681s6A0N);
        i0v.A0s(AbstractC480029j.A08(c479229a, 2132018601));
        ((I16) i0v).A03 = AbstractC165607oQ.A0b(new HTP(3, activityA00, c41681s6A0N, mzh, this, c479229a, c27295CsA));
        ((I16) i0v).A04 = AbstractC480029j.A08(c479229a, 2132018601);
        i0v.A0e(AnonymousClass277.VERTICAL, 20.0f);
        ((I16) i0v).A00 = EnumC39856Iw1.A03;
        C1GB c1gbA0T = i0v.A0T(A03);
        FbUserSession fbUserSession = this.A00;
        int iA08 = C18N.A08(C1CO.A03(), 72621398692725340L);
        if (iA08 != 1) {
            z = iA08 == 4;
        }
        if (iA08 != 3 && iA08 != 4 && iA08 != 5 && iA08 != 6 && iA08 != 7) {
            z2 = false;
            if (iA08 == 2) {
                z3 = true;
                z4 = false;
                z5 = iA08 != 5 || iA08 == 6;
            }
            long jA05 = AbstractC22352AkD.A05(z ? 54 : 50);
            long jA052 = AbstractC22352AkD.A05(z ? 16 : 20);
            EnumC39792Iuz enumC39792Iuz = z ? EnumC39792Iuz.A02 : EnumC39792Iuz.A03;
            String str = this.A02.A03;
            C24750yX.A0C(str);
            int iA04 = AbstractC93754aD.A04(fbUserSession, mzh, 1);
            C38531IOy c38531IOy = new C38531IOy();
            c38531IOy.A00 = fbUserSession;
            c38531IOy.A01 = mzh;
            c38531IOy.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C29Y c29y = C29X.A02;
            if (z4) {
                C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0r(0, AbstractC165617oR.A05()), 0, Double.doubleToRawLongBits(90.0d));
                Integer num = C0RG.A00;
                C29X c29xA00 = C61672qw.A00(c29xA0W, num, 100.0f, 0);
                Integer num2 = C0RG.A01;
                C29X c29xA0O = AbstractC22361AkM.A0O(C61672qw.A00(c29xA00, num2, 100.0f, 0), num2, 1);
                C28u c28u = C28u.CENTER;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(A05() == 2132020864 ? 48.0d : 30.0d);
                C29X c29xA0N = AbstractC165637oT.A0N(AbstractC22362AkN.A0Y(AbstractC165637oT.A0O(null, num, 161.0d, 0), AbstractC165607oQ.A0s(C0RG.A0C, 0, AbstractC22357AkI.A07()), 0, jA052), AbstractC165607oQ.A0t(num, AbstractC480029j.A07(c2h4A0V, C01903.barcelona_assets_threads_lockup), iA04), num, c28u, 1);
                C41681s6 c41681s6 = c2h4A0V.A00;
                c2h4A0V.A00(C2H5.A0Q(c41681s6, c29xA0N));
                c2h4A0V.A00(new C38564IQf(Layout.Alignment.ALIGN_CENTER, EnumC41571rt.A1X, null, EnumC41571rt.A20, (HTO) HTO.A02(HTO.A00, AbstractC22352AkD.A0f(jDoubleToRawLongBits), null, AbstractC22352AkD.A0f(AbstractC165627oS.A0C()), AbstractC22352AkD.A0f(Double.doubleToRawLongBits(70.0d))).A0P(c28u), null, new JWT(AbstractC480029j.A08(c2h4A0V, A05()), null, num), EnumC39792Iuz.A02, EnumC39824IvV.A07, null, null, null, null, false));
                C38532IOz c38532IOz = new C38532IOz();
                c38532IOz.A00 = fbUserSession;
                c38532IOz.A01 = mzh;
                c38532IOz.A02 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V.A00(c38532IOz);
                return AbstractC165607oQ.A0Z(A06(c38531IOy, c41681s6, c2h4A0V, c2jgA00, c2jgA002, c27295CsA, interfaceC30055E6s, mzh, z2, z3), c41681s6A0N, c2h4A0V, c29xA0O);
            }
            C29X c29xA0W2 = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165617oR.A05()), 0, AbstractC22352AkD.A05(z5 ? MapboxConstants.ANIMATION_DURATION : 200));
            Integer num3 = C0RG.A00;
            C29X c29xA002 = C61672qw.A00(c29xA0W2, num3, 100.0f, 0);
            Integer num4 = C0RG.A01;
            C29X c29xA0O2 = AbstractC22361AkM.A0O(C61672qw.A00(c29xA002, num4, 100.0f, 0), num4, 1);
            if (z5) {
                c29xA0O2 = C61692qy.A01(c29xA0O2, num3, AbstractC480029j.A07(c479229a, C01903.barcelona_assets_ribbon_upper_third_black), iA04);
            }
            C28u c28u2 = C28u.CENTER;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0N);
            if (z5) {
                c26tA0E = null;
            } else {
                C29X c29xA01 = C61692qy.A01(C61682qx.A00(AbstractC165647oU.A0P(null, num3, 0, jA05), C0RG.A0D, 0, jA052), num3, AbstractC480029j.A07(c2h4A0V2, C01903.barcelona_assets_threads), iA04);
                C41681s6 c41681s62 = c2h4A0V2.A00;
                c26tA0E = C2H5.A0E(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA01);
            }
            c2h4A0V2.A00(c26tA0E);
            int iA082 = C18N.A08(C1CO.A03(), 72621398692463194L);
            if (iA082 == 1) {
                i = 2132020860;
            } else if (iA082 == iA04) {
                i = 2132020861;
            } else if (iA082 == 3) {
                i = 2132020862;
            } else if (iA082 != 4) {
                i = 2132020864;
                if (iA082 != 5) {
                    i = 2132020859;
                }
            } else {
                i = 2132020863;
            }
            JWT jwt = new JWT(AbstractC480029j.A08(c2h4A0V2, i), null, num3);
            int iA083 = C18N.A08(C1CO.A03(), 72621398692528731L);
            if (iA083 == 1) {
                i2 = 2132020866;
            } else if (iA083 == iA04) {
                i2 = 2132020867;
            } else if (iA083 != 3) {
                i2 = 2132020869;
                if (iA083 != 4) {
                    i2 = 2132020865;
                }
            } else {
                i2 = 2132020868;
            }
            c2h4A0V2.A00(new C38564IQf(Layout.Alignment.ALIGN_CENTER, EnumC41571rt.A1X, null, EnumC41571rt.A20, (HTO) HTO.A01(HTO.A00, AbstractC22352AkD.A0f(AbstractC165627oS.A0B())).A0P(c28u2), new JW1(AbstractC480029j.A08(c2h4A0V2, i2), null), jwt, enumC39792Iuz, EnumC39824IvV.A07, null, null, null, null, false));
            if (!z2) {
                c2h4A0V2.A00(c1gbA0T);
            }
            if (!z3) {
                c2h4A0V2.A00(c38531IOy);
            }
            return AbstractC165607oQ.A0Z(A06(c38531IOy, c2h4A0V2.A00, c2h4A0V2, c2jgA00, c2jgA002, c27295CsA, interfaceC30055E6s, mzh, z2, z3), c41681s6A0N, c2h4A0V2, c29xA0O2);
        }
        z2 = true;
        if (iA08 != 4 && iA08 != 6) {
            z3 = false;
            z4 = true;
            if (iA08 != 7) {
            }
            long jA053 = AbstractC22352AkD.A05(z ? 54 : 50);
            long jA0522 = AbstractC22352AkD.A05(z ? 16 : 20);
            if (z) {
            }
            String str2 = this.A02.A03;
            C24750yX.A0C(str2);
            int iA042 = AbstractC93754aD.A04(fbUserSession, mzh, 1);
            C38531IOy c38531IOy2 = new C38531IOy();
            c38531IOy2.A00 = fbUserSession;
            c38531IOy2.A01 = mzh;
            c38531IOy2.A02 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C29Y c29y2 = C29X.A02;
            if (z4) {
            }
        }
        z4 = false;
        if (iA08 != 5) {
        }
        long jA0532 = AbstractC22352AkD.A05(z ? 54 : 50);
        long jA05222 = AbstractC22352AkD.A05(z ? 16 : 20);
        if (z) {
        }
        String str22 = this.A02.A03;
        C24750yX.A0C(str22);
        int iA0422 = AbstractC93754aD.A04(fbUserSession, mzh, 1);
        C38531IOy c38531IOy22 = new C38531IOy();
        c38531IOy22.A00 = fbUserSession;
        c38531IOy22.A01 = mzh;
        c38531IOy22.A02 = str22;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y22 = C29X.A02;
        if (z4) {
        }
    }
}

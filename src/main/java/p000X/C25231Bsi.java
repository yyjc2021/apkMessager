package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;

/* renamed from: X.Bsi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25231Bsi extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("PrivateReplyCommentItemComponent");
    public final FbUserSession A00;
    public final CU3 A01;
    public final BOZ A02;
    public final MigColorScheme A03;
    public final D38 A04;

    public C25231Bsi(FbUserSession fbUserSession, D38 d38, CU3 cu3, BOZ boz, MigColorScheme migColorScheme) {
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, cu3);
        C24750yX.A0G(d38, 5);
        this.A00 = fbUserSession;
        this.A02 = boz;
        this.A03 = migColorScheme;
        this.A01 = cu3;
        this.A04 = d38;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C53122Yn A05() {
        String strA0m;
        Integer num;
        BOZ boz = this.A02;
        if (boz == null || !boz.getBooleanValue(2082189195)) {
            num = (boz == null || (strA0m = boz.A0m()) == null || !this.A04.A01.contains(strA0m)) ? C0RG.A0N : C0RG.A01;
        }
        return AbstractC53102Yl.A00(num);
    }

    public static final boolean A06(C25231Bsi c25231Bsi) {
        String strA0m;
        HT4 ht4A0J;
        BOZ boz = c25231Bsi.A02;
        Enum enumA0f = null;
        if (boz != null && (ht4A0J = C18N.A0J(boz, C23676BHl.class, -158729314, 2006391114)) != null) {
            enumA0f = ht4A0J.A0f(CMU.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        }
        if (enumA0f != CMU.ALREADY_REPLIED) {
            return (boz == null || (strA0m = boz.A0m()) == null || !c25231Bsi.A04.A02.contains(strA0m)) ? false : true;
        }
        return true;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C56852gf c56852gfA2N;
        C2H1 c2h1;
        AnonymousClass271 anonymousClass271A0J;
        HT4 ht4A0J;
        String strA0n;
        C2ZF c2zfA2N;
        HT4 ht4A0J2;
        String strA0k;
        C23672BHh c23672BHhA0w;
        String strA0l;
        C23672BHh c23672BHhA0w2;
        HT4 ht4;
        String strA0n2;
        C24750yX.A0G(c479229a, 0);
        BOZ boz = this.A02;
        if (boz == null) {
            return C2H5.A0R(c479229a.A06);
        }
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A0G;
        C53C c53cA0G = null;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(74.0d);
        Integer num3 = C0RG.A0C;
        C29X c29xA003 = C61682qx.A00(C61672qw.A00(AbstractC22362AkN.A0c(AbstractC22361AkM.A0P(C61682qx.A00(c29xA002, num3, 0, jDoubleToRawLongBits), C29974E3p.A00(this, c479229a, 13)), enumC45451zD, num, 0), num2, 100.0f, 0), num3, 0, jDoubleToRawLongBits);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        BOY boyA0w = boz.A0w();
        if (boyA0w == null || (c23672BHhA0w2 = boyA0w.A0w()) == null || (ht4 = (HT4) c23672BHhA0w2.A0P(C23671BHg.class, -1403390082)) == null || (strA0n2 = ht4.A0n()) == null) {
            c56852gfA2N = null;
        } else {
            C57392hg c57392hgA05 = C56852gf.A05(c2h4A0V.A00);
            c57392hgA05.A2Q(AbstractC53282Ze.A0A);
            c57392hgA05.A01.A04 = EnumC53302Zg.CIRCULAR;
            c57392hgA05.A2R(this.A03);
            c57392hgA05.A1o(c28u);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0n2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c57392hgA05.A2P(uriA04);
            AbstractC165617oR.A1I(c57392hgA05, enumC45451zD);
            c57392hgA05.A0L();
            c56852gfA2N = c57392hgA05.A2N();
        }
        c2h4A0V.A00(c56852gfA2N);
        C29X c29xA004 = C61672qw.A00(AbstractC22362AkN.A0H(null, AbstractC22352AkD.A00(enumC45451zD), 0), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2GK c2gkA05 = C2GI.A05(c41681s63);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        BOY boyA0w2 = boz.A0w();
        if (boyA0w2 == null || (c23672BHhA0w = boyA0w2.A0w()) == null || (strA0l = c23672BHhA0w.A0l()) == null) {
            c2h1 = null;
        } else {
            C53122Yn c53122YnA05 = A05();
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c53122YnA05.A01, null, c53122YnA05.A05, this.A03, null, strA0l, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        }
        c2h4A0V3.A00(c2h1);
        C2ZF c2zfA2N2 = null;
        BOY boyA0w3 = boz.A0w();
        if (boyA0w3 != null) {
            BigDecimal bigDecimalMultiply = new BigDecimal(boyA0w3.getTimeValue(2003148228)).multiply(new BigDecimal(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2VJ c2vj = (C2VJ) AbstractC22356AkH.A0m(c41681s64, 68519);
            C53122Yn c53122YnA052 = A05();
            C29X c29xA0K = AbstractC22362AkN.A0K(null, 2.0d, 0);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            BOY boyA0w4 = boz.A0w();
            if (boyA0w4 == null || (ht4A0J2 = C18N.A0J(boyA0w4, C23673BHi.class, 3029410, 1072162971)) == null || (strA0k = ht4A0J2.A0k()) == null) {
                c2zfA2N = null;
            } else {
                C53122Yn c53122YnA053 = A05();
                C2ZG c2zgA05 = C2ZF.A05(c2h4A0V4.A00);
                c2zgA05.A2P(fbUserSession);
                c2zgA05.A2T(strA0k);
                c2zgA05.A2Q(c53122YnA053.A02);
                c2zgA05.A2R(c53122YnA053.A06);
                c2zgA05.A2S(this.A03);
                c2zfA2N = c2zgA05.A2N();
            }
            c2h4A0V4.A00(c2zfA2N);
            anonymousClass271A0J = AbstractC165617oR.A0J(new C2ZL(fbUserSession, AbstractC22360AkL.A0U(null, num3, 1), c53122YnA052.A03, c53122YnA052.A07, this.A03, c2vj.A03(bigDecimalMultiply.longValue()), false), c41681s64, c2h4A0V4, c29xA0K);
        } else {
            anonymousClass271A0J = null;
        }
        c2h4A0V3.A00(anonymousClass271A0J);
        if (A06(this)) {
            C53122Yn c53122YnA054 = A05();
            C2ZG c2zgA052 = C2ZF.A05(c2h4A0V3.A00);
            c2zgA052.A2P(fbUserSession);
            c2zgA052.A2T(AbstractC480329m.A00(c2h4A0V3).getString(2132030988));
            c2zgA052.A2Q(C3l4.A02);
            c2zgA052.A2R(c53122YnA054.A06);
            c2zgA052.A2S(this.A03);
            c2zfA2N2 = c2zgA052.A2N();
        }
        c2gkA05.A2Q(ImmutableList.m411of((Object) AbstractC165617oR.A0H(c2zfA2N2, c41681s63, c2h4A0V3)));
        c2gkA05.A2O(AbstractC165607oQ.A02(enumC45451zD));
        c2gkA05.A0D();
        AbstractC165627oS.A1I(c2gkA05.A01, c41681s62, c2h4A0V2, c2h4A0V, c29xA004);
        HT4 ht4A0J3 = C18N.A0J(boz, C23675BHk.class, 1014891912, 1389715613);
        if (ht4A0J3 != null && (ht4A0J = C18N.A0J(ht4A0J3, C23674BHj.class, 1330532588, 1949531552)) != null && (strA0n = ht4A0J.A0n()) != null) {
            C53E c53eA06 = C53C.A06(c41681s62);
            c53eA06.A0p(56.0f);
            c53eA06.A0a(56.0f);
            AbstractC22354AkF.A1E(c53eA06, strA0n);
            AbstractC22358AkJ.A19(c53eA06, AbstractC165607oQ.A0E(), C53U.A00(C0CS.A00(C41681s6.A00(c41681s62), 12.0f)));
            c53eA06.A0L();
            AbstractC165617oR.A1H(c53eA06, enumC45451zD);
            c53cA0G = AbstractC22355AkG.A0G(c53eA06, A05);
        }
        return AbstractC165607oQ.A0c(c53cA0G, c41681s6, c2h4A0V, c29xA003);
    }
}

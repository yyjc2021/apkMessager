package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BgK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24471BgK extends C1H4 {
    public float A00;
    public FbUserSession A01;
    public CallerContext A02;
    public BW5 A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uriA01;
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A06, 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        int iA04 = AbstractC22358AkJ.A04(c41681s62.A0C);
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num, 1.0f, 1), num2, 1.0f, 1);
        C29X c29xA003 = iA04 == 1 ? C61672qw.A00(C61672qw.A00(c29xA0M, C0RG.A0N, 80.0f, 0), C0RG.A0j, this.A00, 0) : C61672qw.A00(c29xA0M, C0RG.A0j, 25.0f, 0);
        long jA05 = C18O.A05(enumC45451zD);
        Integer num3 = C0RG.A1O;
        C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, jA05);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        AbstractC26053CPw abstractC26053CPw = this.A03.A01;
        C1GB c1gbA2N = null;
        if (abstractC26053CPw instanceof CAa) {
            C24750yX.A0K(abstractC26053CPw, "null cannot be cast to non-null type com.facebook.mig.nux.model.common.MigNuxImageData.RemoteImageData");
            CAa cAa = (CAa) abstractC26053CPw;
            C53G c53gA0E = AbstractC165607oQ.A0E();
            ((HTF) c53gA0E).A0A = cAa.A00;
            String str = cAa.A03;
            if (str != null && (uriA01 = C0C4.A01(new AnonymousClass154(), str)) != null) {
                C53E c53eA06 = C53C.A06(c41681s63);
                c53eA06.A1o(c28u);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                c53eA06.A2P(uriA01);
                c1gbA2N = AbstractC22355AkG.A0G(c53eA06, this.A02);
            }
        } else if (abstractC26053CPw instanceof CAT) {
            C24750yX.A0K(abstractC26053CPw, "null cannot be cast to non-null type com.facebook.mig.nux.model.common.MigNuxImageData.StaticLocalImageData");
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
            c49312FhA05.A2R(((CAT) abstractC26053CPw).A00);
            c1gbA2N = c49312FhA05.A2N();
        }
        c2h4A0V2.A00(c1gbA2N);
        c2h4A0V.A00(C2H5.A0c(c41681s62, c2h4A0V2, c29xA004));
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        C29X c29xA0c = AbstractC22362AkN.A0c(c29xA0Q, enumC45451zD2, num3, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A01;
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V3, 0);
        CharSequence charSequence = this.A03.A04;
        c2heA0p.A2q(charSequence);
        c2heA0p.A2L(charSequence);
        c2heA0p.A2Y();
        c2heA0p.A2U();
        c2heA0p.A2p(this.A04);
        c2heA0p.A2Q();
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0p);
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V3, c2h4A0V, c29xA0c);
        C29X c29xA0c2 = AbstractC22362AkN.A0c(AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1), enumC45451zD2, num3, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0V4, 0);
        CharSequence charSequence2 = this.A03.A03;
        c2heA0p2.A2q(charSequence2);
        c2heA0p2.A2L(charSequence2);
        c2heA0p2.A2Z();
        c2heA0p2.A2V();
        c2heA0p2.A2p(this.A04);
        c2heA0p2.A2Q();
        AbstractC93744aC.A1H(c2h4A0V4, c2heA0p2);
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA0c2);
        BT7 bt7 = this.A03.A00;
        if (bt7 != null) {
            CharSequence charSequence3 = bt7.A02;
            if (charSequence3 != null) {
                C29X c29xA0c3 = AbstractC22362AkN.A0c(AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1), EnumC45451zD.A06, num3, 0);
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s64 = c2h4A0V5.A00;
                View.OnClickListener onClickListener = bt7.A00;
                C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s64);
                c22824AsIA05.A2T(charSequence3);
                c22824AsIA05.A2L(charSequence3);
                AbstractC22361AkM.A1D(c22824AsIA05, null, C0RG.A1G, C22557Anc.A01(onClickListener, 15), 2);
                c22824AsIA05.A2R(this.A04);
                AbstractC165627oS.A1H(c22824AsIA05.A2N(), c41681s62, c2h4A0V5, c2h4A0V, c29xA0c3);
            }
            CharSequence charSequence4 = bt7.A03;
            if (charSequence4 != null) {
                C29X c29xA0M2 = AbstractC22363AkO.A0M(AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1), EnumC45451zD.A05, 0);
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s65 = c2h4A0V6.A00;
                View.OnClickListener onClickListener2 = bt7.A01;
                C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s65);
                c24068BZpA06.A2T(charSequence4);
                c24068BZpA06.A2L(charSequence4);
                AbstractC22361AkM.A1D(c24068BZpA06, null, C0RG.A1G, C22557Anc.A01(onClickListener2, 16), 2);
                c24068BZpA06.A2R(this.A04);
                C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
                C24750yX.A0C(c25458BwwA2N);
                AbstractC165627oS.A1H(c25458BwwA2N, c41681s62, c2h4A0V6, c2h4A0V, c29xA0M2);
            }
        }
        return C2H5.A07(c41681s6, c2h4A0V, c29xA002);
    }
}

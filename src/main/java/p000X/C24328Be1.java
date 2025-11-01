package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;

/* renamed from: X.Be1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24328Be1 extends C1H4 {
    public FbUserSession A00;
    public C26764CjB A01;
    public BW5 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0G;
        String str;
        Uri uriA01;
        CharSequence charSequence;
        Class clsA0z = AbstractC93734aB.A0z(c479229a, 0);
        Map map = C08O.A03;
        C24750yX.A0G(clsA0z, 1);
        CallerContext callerContextA0B = CallerContext.A0B(AbstractC069208n.A01(clsA0z));
        C2JI.A00(c479229a, new C22445All(this, 24), AbstractC22352AkD.A1a());
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        Integer num2 = C0RG.A0C;
        C29X c29xA0J = AbstractC22363AkO.A0J(C61672qw.A00(c29xA0d, num2, 1.0f, 1), EnumC45451zD.A03, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA01 = C61692qy.A01(AbstractC22361AkM.A0L(null, 1), C0RG.A00, C28u.FLEX_START, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0P = AbstractC22362AkN.A0P(c29xA01, AbstractC22352AkD.A00(enumC45451zD), 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(this.A00, c2h4A0V2.A00);
        c79063luA0f.A2Y(this.A03);
        c79063luA0f.A2S(EnumC34141dR.A14);
        c79063luA0f.A2X(EnumC79033lr.A04);
        c79063luA0f.A2V(EnumC45781zm.A0J);
        c79063luA0f.A2Q();
        AbstractC22356AkH.A1L(c79063luA0f, C22557Anc.A01(this, 22));
        c79063luA0f.A2L("");
        AbstractC165627oS.A1H(c79063luA0f.A2O(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0P);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num2, 1.0f, 1);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        long jA05 = C18O.A05(enumC45451zD2);
        Integer num3 = C0RG.A1O;
        C29X c29xA00 = C61682qx.A00(c29xA0Q, num3, 0, jA05);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        AbstractC26053CPw abstractC26053CPw = this.A02.A01;
        if (abstractC26053CPw instanceof CAT) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
            c49312FhA05.A2R(((CAT) abstractC26053CPw).A00);
            c1gbA0G = c49312FhA05.A2N();
        } else {
            c1gbA0G = null;
            if ((abstractC26053CPw instanceof CAa) && (str = ((CAa) abstractC26053CPw).A03) != null && (uriA01 = C0C4.A01(new AnonymousClass154(), str)) != null) {
                C53E c53eA06 = C53C.A06(c41681s63);
                c53eA06.A1o(c28u);
                c53eA06.A2P(uriA01);
                c53eA06.A0a(133.0f);
                c1gbA0G = AbstractC22355AkG.A0G(c53eA06, callerContextA0B);
            }
        }
        AbstractC165627oS.A1H(c1gbA0G, c41681s62, c2h4A0V3, c2h4A0V, c29xA00);
        C29X c29xA0c = AbstractC22362AkN.A0c(AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1), enumC45451zD, num3, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V4, 0);
        CharSequence charSequence2 = this.A02.A04;
        c2heA0p.A2q(charSequence2);
        c2heA0p.A2L(charSequence2);
        c2heA0p.A2a();
        c2heA0p.A2U();
        c2heA0p.A2p(this.A03);
        c2heA0p.A2Q();
        AbstractC93744aC.A1H(c2h4A0V4, c2heA0p);
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA0c);
        C29X c29xA0c2 = AbstractC22362AkN.A0c(AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1), enumC45451zD, num3, 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0V5, 0);
        CharSequence charSequence3 = this.A02.A03;
        c2heA0p2.A2q(charSequence3);
        c2heA0p2.A2L(charSequence3);
        c2heA0p2.A2c();
        c2heA0p2.A2V();
        c2heA0p2.A2p(this.A03);
        c2heA0p2.A2Q();
        AbstractC93744aC.A1H(c2h4A0V5, c2heA0p2);
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V5, c2h4A0V, c29xA0c2);
        BT7 bt7 = this.A02.A00;
        if (bt7 != null && (charSequence = bt7.A02) != null) {
            C29X c29xA0M = AbstractC22363AkO.A0M(AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1), enumC45451zD2, 0);
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s64 = c2h4A0V6.A00;
            View.OnClickListener onClickListener = bt7.A00;
            C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s64);
            c22934Au6A05.A2T(charSequence);
            c22934Au6A05.A2L(charSequence);
            AbstractC22361AkM.A1D(c22934Au6A05, null, C0RG.A1G, C22557Anc.A01(onClickListener, 23), 2);
            c22934Au6A05.A2R(this.A03);
            AbstractC165627oS.A1H(c22934Au6A05.A2N(), c41681s62, c2h4A0V6, c2h4A0V, c29xA0M);
        }
        return C2H5.A0K(c41681s6, c2h4A0V, c29xA0J, c28u, c28u, enumC49622Gn);
    }
}

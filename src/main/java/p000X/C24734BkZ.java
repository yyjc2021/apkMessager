package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BkZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24734BkZ extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C22485AmP A02;
    public C22711AqC A03;
    public HighlightsAttachmentContent A04;
    public HighlightsFeedContent A05;
    public MigColorScheme A06;
    public Function1 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, zA1b ? 1 : 0)), C0RG.A0u, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A06;
        HighlightsAttachmentContent highlightsAttachmentContent = this.A04;
        HighlightsFeedContent highlightsFeedContent = this.A05;
        C22485AmP c22485AmP = this.A02;
        C22711AqC c22711AqC = this.A03;
        Function1 function1 = this.A07;
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f1900fb);
        Integer num = C0RG.A0j;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA05);
        int i = this.A00;
        c2h4A0V.A00(new C25222BsZ(fbUserSession, c29xA00, c22485AmP, c22711AqC, highlightsAttachmentContent, highlightsFeedContent, migColorScheme, function1, i, true, true, zA1b));
        C29X c29xA0e = AbstractC22362AkN.A0e(AbstractC22361AkM.A0N(null, c2h4A0V, num, C01882._name_removed__res_0x7f1900fb, zA1b ? 1 : 0), c2h4A0V, C01882._name_removed__res_0x7f190071, zA1b ? 1 : 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA002 = C61672qw.A00(C61692qy.A01(c29xA0e, num2, c2gd, 1), num2, (float) DB4.A00(highlightsAttachmentContent), 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s63);
        c22594AoDA05.A0q(100.0f);
        c22594AoDA05.A0b(100.0f);
        C22594AoD.A07(c22594AoDA05, migColorScheme);
        c22594AoDA05.A2P();
        c22594AoDA05.A2U(AbstractC480329m.A01(c2h4A0V2).A01(AbstractC22363AkO.A02(c2h4A0V2, R.integer._name_removed__res_0x7f0c0021)));
        c22594AoDA05.A15(migColorScheme.Abf());
        c22594AoDA05.A0U(0.5f);
        c2h4A0V2.A00(C22594AoD.A06(c22594AoDA05, C2H5.A0T(c41681s63, AbstractC165627oS.A0V(c41681s63))));
        C2HW c2hwA05 = C2HO.A05(c41681s63);
        C2HO c2ho = c2hwA05.A01;
        c2ho.A0K = fbUserSession;
        c2hwA05.A2Q(AbstractC10760Rg.A08('+', i));
        c2ho.A03 = 30.0f;
        c2hwA05.A2P(migColorScheme.BOc());
        c2ho.A0N = C2I4.A04;
        c2hwA05.A0q(100.0f);
        c2ho.A0L = C29W.A02;
        c2hwA05.A0G();
        c2hwA05.A25(c2gd);
        AbstractC165627oS.A1H(c2hwA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0g);
    }
}

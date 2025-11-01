package p000X;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bfs */
/* loaded from: classes6.dex */
public final class C24443Bfs extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(83151);
        C140706i8 c140706i8 = new C140706i8(0L, 0L, 1L, false, false);
        C29Y c29y = C29X.A02;
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, new C187868si(c140706i8, 30));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2Q();
        c93934aXA0X.A2T(this.A02);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A03, false);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7E;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023141);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132023140);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA0w = AbstractC22355AkG.A0w(new BSR(enumC34131dQ, c29v, c29t, strA08, strA082, null), new BSR(EnumC34131dQ.A52, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132023143), AbstractC480029j.A08(c2h4A0V, 2132023142), null));
        Spanned spannedFromHtml = Html.fromHtml(AbstractC22356AkH.A0t(c2h4A0V, "<a href=\"https://www.facebook.com/privacy/policy/?entry_point=data_policy_redirect&entry=0\">", "</a>", 2132023139));
        C24750yX.A0C(spannedFromHtml);
        BW5 bw5 = new BW5(new BT7(new ViewOnClickListenerC27913DEm(this, 13), null, AbstractC480029j.A08(c2h4A0V, 2132023138), null), CAZ.A00(COA.A0e, null), null, spannedFromHtml, AbstractC480029j.A08(c2h4A0V, 2132023144), listA0w, true, true);
        BZ5 bz5A05 = C25451Bwp.A05(c41681s62);
        bz5A05.A2P(this.A02);
        bz5A05.A01.A01 = bw5;
        C25451Bwp c25451BwpA2N = bz5A05.A2N();
        C24750yX.A0C(c25451BwpA2N);
        return AbstractC165607oQ.A0Y(c25451BwpA2N, c41681s6, c2h4A0V, c29xA0Y);
    }
}

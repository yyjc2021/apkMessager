package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bgp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24502Bgp extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        MigColorScheme migColorScheme = this.A03;
        c93934aXA0h.A2T(migColorScheme);
        c93934aXA0h.A2c(true);
        c93934aXA0h.A2a(zA1b);
        c93934aXA0h.A2Q();
        AbstractC22353AkE.A1Q(migColorScheme, c93934aXA0h);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0h, this.A04);
        CAZ cazA00 = CAZ.A00(COA.A04, null);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132020004);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5h;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132020000);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132019999);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA0w = AbstractC22355AkG.A0w(new BSR(enumC34131dQ, c29v, c29t, strA082, strA083, null), new BSR(EnumC34131dQ.A7h, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132020002), AbstractC480029j.A08(c2h4A0V, 2132020001), null));
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132019998);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(this.A00, this.A01, strA084, AbstractC480029j.A08(c2h4A0V, 2132020003)), cazA00, null, null, strA08, listA0w, zA1b, true), null, this.A03, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}

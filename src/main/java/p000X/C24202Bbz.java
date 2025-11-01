package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bbz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24202Bbz extends C1H4 {
    public FbUserSession A00;
    public C26839CkO A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        AbstractC22357AkI.A1L(this.A02, c93934aXA0h, zA1b);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 92);
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132033568);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2q;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132033565);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA10 = AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A24, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132033566)), BSR.A00(EnumC34131dQ.A59, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132033567)));
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, 111), null, AbstractC480029j.A08(c2h4A0V, 2132033564), null), CAZ.A00(COA.A0K, null), null, null, strA08, listA10, zA1b, true), null, migColorScheme, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}

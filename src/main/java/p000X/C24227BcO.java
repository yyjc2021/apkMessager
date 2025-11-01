package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BcO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24227BcO extends C1H4 {
    public FbUserSession A00;
    public C26887ClB A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        D9f d9fA0T = AbstractC22359AkK.A0T();
        MigColorScheme migColorScheme = this.A02;
        int iA03 = d9fA0T.A03(CO9.A0O, migColorScheme);
        int iA032 = d9fA0T.A03(CO9.A0N, migColorScheme);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022228);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2q;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132022223);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA0w = AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A24, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022224)));
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFH.A01(this, 5), null, AbstractC480029j.A08(c2h4A0V, 2132021497), null), null, new CAY(null, Integer.valueOf(iA03), iA032, 250, zA1b), strA08, null, null, null, null, listA0w, zA1b, true), migColorScheme, zA1b));
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        MigColorScheme migColorScheme2 = this.A02;
        c93934aXA0h.A2T(migColorScheme2);
        c93934aXA0h.A2a(zA1b);
        c93934aXA0h.A0R();
        c93934aXA0h.A2Z(zA1b);
        c93934aXA0h.A2Q();
        AbstractC22353AkE.A1Q(migColorScheme2, c93934aXA0h);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 145);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}

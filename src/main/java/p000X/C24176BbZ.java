package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BbZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24176BbZ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EFW efwA0p = AbstractC165627oS.A0p();
        String strA08 = AbstractC480029j.A08(c479229a, 2132025069);
        DFJ dfjA01 = DFJ.A01(AbstractC22354AkF.A0T(), c479229a, this, 12);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A01;
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, dfjA01, migColorScheme, efwA0p);
        C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c479229a));
        boolean z = this.A02;
        c0dkA0H.A03(AbstractC480029j.A09(c479229a, strA08, z ? 2132025074 : 2132025057));
        SpannableString spannableStringA09 = AbstractC22364AkP.A09(c0dkA0H, abstractC30254EFdA0h, strA08);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC22359AkK.A0n(num), num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2h(2132025076);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2U();
        c2heA05.A2a();
        c2heA05.A2S();
        AbstractC165617oR.A1B(c2heA05, EnumC45451zD.A05);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, 0);
        c2heA0e.A2h(z ? 2132025073 : 2132025056);
        c2heA0e.A2p(migColorScheme);
        AbstractC22357AkI.A1N(c2heA0e);
        c2heA0e.A10(60.0f);
        C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA0e, 0);
        c2heA0e2.A2q(spannableStringA09);
        c2heA0e2.A2p(migColorScheme);
        AbstractC165617oR.A1D(c2heA0e2, EnumC45451zD.A04);
        AbstractC22357AkI.A1N(c2heA0e2);
        c2heA0e2.A10(60.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e2);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0a);
    }
}

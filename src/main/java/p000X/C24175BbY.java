package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BbY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24175BbY extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EFW efwA0p = AbstractC165627oS.A0p();
        String strA08 = AbstractC480029j.A08(c479229a, 2132025069);
        String strA09 = AbstractC480029j.A09(c479229a, strA08, this.A02 ? 2132025075 : 2132025058);
        DFJ dfjA01 = DFJ.A01(AbstractC22354AkF.A0T(), c479229a, this, 11);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A01;
        SpannableString spannableStringA09 = AbstractC22364AkP.A09(AbstractC22361AkM.A0D(AbstractC480329m.A00(c479229a), strA09), AbstractC22352AkD.A0h(contextA00, dfjA01, migColorScheme, efwA0p), strA08);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 16.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V.A00, migColorScheme, spannableStringA09, 0);
        c2heA0h.A2V();
        c2heA0h.A2W();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0h);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0P);
    }
}

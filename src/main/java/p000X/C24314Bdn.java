package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bdn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24314Bdn extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public CZ5 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EFW efwA0p = AbstractC165627oS.A0p();
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66203);
        C273418w c273418wA0Q = AbstractC22354AkF.A0Q();
        Context contextA00 = AbstractC480329m.A00(c479229a);
        C29V c29v = C29V.A09;
        DFJ dfjA01 = DFJ.A01(c273418wA0Q, c479229a, this, 38);
        Integer num = C0RG.A00;
        AbstractC30254EFd abstractC30254EFdA00 = efwA0p.A00(contextA00, dfjA01, c29v, migColorScheme, num, null);
        C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c479229a));
        CZ5 cz5 = this.A02;
        c0dkA0H.A03(AbstractC10760Rg.A0M(cz5.A00, ' '));
        c0dkA0H.A05(abstractC30254EFdA00, 33);
        SpannableString spannableStringA0C = AbstractC22359AkK.A0C(c0dkA0H, cz5.A01);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A1G, 0, jA05), AbstractC165607oQ.A0s(C0RG.A02, 0, jA052), 0, C18O.A05(enumC45451zD)), num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0X(c41681s6, c29xA0P, EnumC51922Rv.LOCAL, "p13n_transition_key"), C0RG.A0Y, new C43994Kop(14, c273418wA0Q, this));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V.A00, migColorScheme, spannableStringA0C, 0);
        c2heA0h.A2l(C29W.A08);
        c2heA0h.A2W();
        c2heA0h.A2n(c29v);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0h);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}

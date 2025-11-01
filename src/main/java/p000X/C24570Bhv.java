package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bhv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24570Bhv extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public CZ4 A02;
    public Integer A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("memory_notification_transition_key");
        AbstractC22358AkJ.A1J(c51932RwA0P);
        AbstractC165607oQ.A1R(c51932RwA0P, 400);
        C2S1.A00(c479229a, c51932RwA0P);
        C273418w c273418wA0Q = AbstractC22354AkF.A0Q();
        CZ4 cz4 = this.A02;
        String str = cz4.A00;
        if (str == null) {
            return null;
        }
        C271918d c271918dA00 = C271918d.A00(101105);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66203);
        String str2 = cz4.A01;
        String str3 = cz4.A02;
        CharSequence charSequenceA00 = str;
        charSequenceA00 = str;
        if (str2 != null && str3 != null) {
            AbstractC30254EFd abstractC30254EFdA00 = ((EFW) c271918dA00.get()).A00(AbstractC480329m.A00(c479229a), new ViewOnClickListenerC27924DEx(c273418wA0Q, c479229a, this, str3, 2), C29V.A0B, migColorScheme, C0RG.A00, null);
            C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c479229a));
            c0dkA0H.A03(AbstractC10760Rg.A0M(str, ' '));
            AbstractC165617oR.A15(c0dkA0H, str2, abstractC30254EFdA00, 33);
            charSequenceA00 = c0dkA0H.A00();
        }
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A1G, 0, jA05), AbstractC165607oQ.A0s(C0RG.A02, 0, jA052), 0, C18O.A05(enumC45451zD)), C0RG.A00, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0X(c41681s6, c29xA0P, EnumC51922Rv.LOCAL, "memory_notification_transition_key"), C0RG.A0Y, new C43994Kop(13, c273418wA0Q, this));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V.A00, migColorScheme, charSequenceA00, 0);
        c2heA0h.A2S();
        c2heA0h.A2W();
        c2heA0h.A2V();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0h);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}

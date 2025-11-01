package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BaQ */
/* loaded from: classes6.dex */
public final class C24105BaQ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19000f);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190083));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0j = AbstractC22359AkK.A0j(c41681s62, zA1b);
        c2heA0j.A2h(2132022936);
        c2heA0j.A2X();
        c2heA0j.A2U();
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j);
        C2HE c2heA0j2 = AbstractC22359AkK.A0j(c41681s62, zA1b);
        AbstractC93744aC.A1E(c2heA0j2, EnumC45451zD.A05);
        AbstractC22356AkH.A1N(c2heA0j2, 2132022935);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j2);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0L);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bbn */
/* loaded from: classes6.dex */
public final class C24190Bbn extends C1H4 {
    public FbUserSession A00;
    public EAE A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        long jA08 = AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19000f);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, jA08), zA1b ? 1 : 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f190083));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0j = AbstractC22359AkK.A0j(c41681s62, zA1b);
        c2heA0j.A2h(2132022952);
        c2heA0j.A2X();
        c2heA0j.A2U();
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j);
        C2HE c2heA0j2 = AbstractC22359AkK.A0j(c41681s62, zA1b);
        AbstractC93744aC.A1E(c2heA0j2, EnumC45451zD.A05);
        AbstractC22356AkH.A1N(c2heA0j2, 2132022951);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j2);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        c24067BZoA05.A0K();
        c24067BZoA05.A2L("");
        AbstractC93744aC.A1E(c24067BZoA05, EnumC45451zD.A06);
        c24067BZoA05.A2P(2132022950);
        c24067BZoA05.A2R(migColorScheme);
        AbstractC165617oR.A1L(c24067BZoA05, new C29706Dwz(17, c2h4A0V, this));
        c24067BZoA05.A2A("null_state_add_to_story");
        return AbstractC165607oQ.A0Y(c24067BZoA05.A2N(), c41681s6, c2h4A0V, c29xA0L);
    }
}

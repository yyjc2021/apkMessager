package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BnP */
/* loaded from: classes6.dex */
public final class C24910BnP extends C1H4 {
    public final FbUserSession A00;
    public final Function0 A01;
    public final MigColorScheme A02;

    public C24910BnP(FbUserSession fbUserSession, MigColorScheme migColorScheme, Function0 function0) {
        C18Q.A0W(fbUserSession, migColorScheme, function0);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0f = AbstractC22362AkN.A0f(AbstractC165627oS.A0Y(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, AbstractC22357AkI.A07()), zA1b ? 1 : 0, Double.doubleToRawLongBits(76.0d)), C0RG.A0C, new C22370AkW(this, zA1b ? 1 : 0)), C0RG.A00, 16711680);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0j = AbstractC22359AkK.A0j(c41681s62, zA1b);
        AbstractC165607oQ.A1S(c2heA0j, c2h4A0V, 2132021745);
        c2heA0j.A2Y();
        c2heA0j.A2V();
        c2heA0j.A2R();
        c2heA0j.A2D(true);
        c2heA0j.A2I(true);
        MigColorScheme migColorScheme = this.A02;
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j);
        C2HE c2heA0j2 = AbstractC22359AkK.A0j(c41681s62, zA1b);
        AbstractC165607oQ.A1S(c2heA0j2, c2h4A0V, 2132023213);
        c2heA0j2.A2c();
        c2heA0j2.A2V();
        c2heA0j2.A2R();
        c2heA0j2.A2D(true);
        c2heA0j2.A2I(true);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j2);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        c24067BZoA05.A0s(16.0f);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A2T(AbstractC480029j.A08(c2h4A0V, 2132023206));
        return AbstractC165607oQ.A0Z(C24067BZo.A06(DFH.A01(this, 17), c24067BZoA05), c41681s6, c2h4A0V, c29xA0f);
    }
}

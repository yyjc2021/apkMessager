package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24108BaT extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A08, 0, AbstractC22357AkI.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2q("FB-Only Games");
        c2heA05.A2U();
        c2heA05.A2d();
        c2heA05.A2t(false);
        MigColorScheme migColorScheme = this.A01;
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s62, 0);
        c2heA052.A2q("Games in this section are Internal/Dogfooding and only available to employees.");
        c2heA052.A2V();
        c2heA052.A2b();
        c2heA052.A2t(false);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA052);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0Q);
    }
}

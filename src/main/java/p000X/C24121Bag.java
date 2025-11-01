package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bag, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24121Bag extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA0F = AbstractC22362AkN.A0F(null);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        BZP bzpA05 = C25452Bwq.A05(c2h4A0V2.A00);
        bzpA05.A2Q(fbUserSession);
        bzpA05.A2P();
        bzpA05.A0G();
        bzpA05.A2R(this.A01);
        AbstractC22358AkJ.A1E(bzpA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0F);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}

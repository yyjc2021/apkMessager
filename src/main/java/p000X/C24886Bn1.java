package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bn1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24886Bn1 extends C1H4 {
    public final MigColorScheme A00;
    public final FbUserSession A01;

    public C24886Bn1(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A01 = fbUserSession;
        this.A00 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0V = AbstractC165637oT.A0V(num, c28u, 1);
        MigColorScheme migColorScheme = this.A00;
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC22362AkN.A0f(c29xA0V, num, migColorScheme.BHB()));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V.A00);
        c22876At8A05.A2Q(migColorScheme);
        return AbstractC165607oQ.A0a(c22876At8A05.A2N(), c41681s6, c2h4A0V, c29xA0I);
    }
}

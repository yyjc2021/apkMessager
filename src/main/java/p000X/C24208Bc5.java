package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bc5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24208Bc5 extends C1H4 {
    public FbUserSession A00;
    public BSk A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (this.A01.A00) {
            return new C24886Bn1(this.A00, this.A02);
        }
        C29Y c29y = C29X.A02;
        return C2H5.A0Q(c479229a.A06, AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(this.A02)));
    }
}

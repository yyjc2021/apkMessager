package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31894EvL extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2HE c2heA05 = C2H9.A05(AbstractC22352AkD.A0N(c479229a), 0);
        c2heA05.A2p(this.A01);
        c2heA05.A2g(1);
        c2heA05.A0Y(1.0f);
        c2heA05.A0Z(1.0f);
        AbstractC22358AkJ.A1T(c2heA05, this.A02);
        c2heA05.A2D(true);
        c2heA05.A2I(true);
        return c2heA05.A2N();
    }
}

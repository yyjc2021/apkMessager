package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class CH9 extends AbstractC88524Ao {
    public final MigColorScheme A00;
    public final FbUserSession fbUserSession;

    @NeverInline
    public CH9(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 2);
        this.fbUserSession = fbUserSession;
        this.A00 = migColorScheme;
    }

    @Override // p000X.AbstractC88524Ao
    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        C24750yX.A0I(c41681s6, c1gb);
        C24750yX.A0G(c3d3, 3);
        ((C52992Xz) c3d3).A01.A00(AbstractC28470DbL.A00);
        return c1gb;
    }
}

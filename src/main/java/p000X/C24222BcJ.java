package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24222BcJ extends C1H4 {
    public FbUserSession A00;
    public C26859Ckj A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C29X c29xA0F = AbstractC22362AkN.A0F(AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(this.A02)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        DBB dbbA00 = AbstractC22358AkJ.A0k().A00(c2h4A0V.A00, this.A02);
        dbbA00.A0M("Meta passkey");
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        c27858DAoA00.A09("Delete all cached secrets");
        c27858DAoA00.A08("Delete all cached secrets from passkey secret manager. This is used to simulate a new device login, and to force passkey assertion before restoring EB.");
        C27858DAo.A02(dbbA00, c27858DAoA00, this, 67);
        C27858DAo c27858DAoA002 = C27858DAo.A00();
        c27858DAoA002.A09("Create Meta passkey");
        C27858DAo.A02(dbbA00, c27858DAoA002, this, 68);
        C27858DAo c27858DAoA003 = C27858DAo.A00();
        c27858DAoA003.A09("Assert Meta passkey");
        C27858DAo.A02(dbbA00, c27858DAoA003, this, 69);
        dbbA00.A0M("EB passkey API");
        C27858DAo c27858DAoA004 = C27858DAo.A00();
        c27858DAoA004.A09("Create VD with cached secrets");
        c27858DAoA004.A08("Create VD with a secret from passkey creation or assertion.");
        C27858DAo.A02(dbbA00, c27858DAoA004, this, 70);
        C27858DAo c27858DAoA005 = C27858DAo.A00();
        c27858DAoA005.A09("Restore EB with cached secrets");
        c27858DAoA005.A08("Restore EB with a secret from passkey assertion.");
        C27858DAo.A02(dbbA00, c27858DAoA005, this, 71);
        C27858DAo c27858DAoA006 = C27858DAo.A00();
        c27858DAoA006.A09("Delete passkey VDs");
        c27858DAoA006.A08("Delete all passkey-backed virtual devices.");
        C27858DAo.A02(dbbA00, c27858DAoA006, this, 72);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0F, dbbA00);
    }
}

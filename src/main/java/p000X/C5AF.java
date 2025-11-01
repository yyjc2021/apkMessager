package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.5AF */
/* loaded from: classes4.dex */
public final class C5AF implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AG c5ag = (C5AG) interfaceC163557ke;
        AbstractC93754aD.A1K(fbUserSession, c5ag);
        MigColorScheme migColorScheme = c5ag.A01;
        C33331bj c33331bj = C25211BsO.A03;
        C24750yX.A0G(migColorScheme, 3);
        C25211BsO c25211BsO = new C25211BsO();
        c25211BsO.A00 = fbUserSession;
        c25211BsO.A01 = c5ag;
        c25211BsO.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25211BsO;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AG.class;
    }
}

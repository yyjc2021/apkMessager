package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.59r */
/* loaded from: classes4.dex */
public final class C1089659r implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1089759s c1089759s = (C1089759s) interfaceC163557ke;
        C24750yX.A0I(fbUserSession, c41681s6);
        C24750yX.A0G(c1089759s, 2);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        MigColorScheme migColorScheme = c1089759s.A03;
        int i = c1089759s.A02;
        int i2 = c1089759s.A00;
        int i3 = c1089759s.A01;
        C24750yX.A0G(migColorScheme, 2);
        C154717Ki c154717Ki = new C154717Ki();
        c154717Ki.A03 = fbUserSession;
        c154717Ki.A04 = migColorScheme;
        c154717Ki.A02 = i;
        c154717Ki.A00 = i2;
        c154717Ki.A01 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A00.A2P(c154717Ki);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1089759s.class;
    }
}

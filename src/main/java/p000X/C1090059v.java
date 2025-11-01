package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.59v */
/* loaded from: classes4.dex */
public final class C1090059v implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1090159w c1090159w = (C1090159w) interfaceC163557ke;
        C24750yX.A0I(fbUserSession, c41681s6);
        C24750yX.A0G(c1090159w, 2);
        C26u c26uA00 = C26D.A00(c41681s6);
        CXp cXp = c1090159w.A02;
        MigColorScheme migColorScheme = c1090159w.A03;
        E8B e8b = c1090159w.A01;
        AbstractC93764aE.A0k(2, cXp, migColorScheme, e8b);
        C24957BoA c24957BoA = new C24957BoA();
        c24957BoA.A00 = fbUserSession;
        c24957BoA.A02 = cXp;
        c24957BoA.A03 = migColorScheme;
        c24957BoA.A01 = e8b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA00.A2P(c24957BoA);
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1090159w.class;
    }
}

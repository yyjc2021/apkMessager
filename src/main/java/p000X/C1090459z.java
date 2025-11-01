package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.59z */
/* loaded from: classes4.dex */
public final class C1090459z implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5A0 c5a0 = (C5A0) interfaceC163557ke;
        C24750yX.A0I(fbUserSession, c41681s6);
        C24750yX.A0G(c5a0, 2);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        MigColorScheme migColorScheme = c5a0.A01;
        CXp cXp = c5a0.A00;
        C18O.A1L(migColorScheme, 2, cXp);
        C24285BdK c24285BdK = new C24285BdK();
        c24285BdK.A00 = fbUserSession;
        c24285BdK.A02 = migColorScheme;
        c24285BdK.A01 = cXp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A00.A2P(c24285BdK);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5A0.class;
    }
}

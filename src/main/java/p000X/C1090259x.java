package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.59x */
/* loaded from: classes4.dex */
public final class C1090259x implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1090359y c1090359y = (C1090359y) interfaceC163557ke;
        C24750yX.A0I(fbUserSession, c41681s6);
        C24750yX.A0G(c1090359y, 2);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        MigColorScheme migColorScheme = c1090359y.A02;
        CXp cXp = c1090359y.A01;
        C18O.A1L(migColorScheme, 2, cXp);
        C24284BdJ c24284BdJ = new C24284BdJ();
        c24284BdJ.A00 = fbUserSession;
        c24284BdJ.A02 = migColorScheme;
        c24284BdJ.A01 = cXp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A00.A2P(c24284BdJ);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1090359y.class;
    }
}

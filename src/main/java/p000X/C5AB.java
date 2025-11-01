package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.5AB */
/* loaded from: classes4.dex */
public final class C5AB implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AC c5ac = (C5AC) interfaceC163557ke;
        C24750yX.A0G(c5ac, 2);
        FbUserSession fbUserSession2 = c5ac.A00;
        MigColorScheme migColorScheme = c5ac.A05;
        C18P.A1J(fbUserSession2, migColorScheme);
        C24555Bhg c24555Bhg = new C24555Bhg();
        c24555Bhg.A00 = fbUserSession2;
        c24555Bhg.A03 = c5ac;
        c24555Bhg.A04 = migColorScheme;
        c24555Bhg.A01 = C273318u.A00(68227);
        c24555Bhg.A02 = C273518x.A00(67656);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24555Bhg;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AC.class;
    }
}

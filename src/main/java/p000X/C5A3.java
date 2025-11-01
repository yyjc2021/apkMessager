package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.5A3 */
/* loaded from: classes4.dex */
public final class C5A3 implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5A4 c5a4 = (C5A4) interfaceC163557ke;
        int iA04 = AbstractC93754aD.A04(fbUserSession, c5a4, 0);
        MigColorScheme migColorScheme = c5a4.A00;
        C24750yX.A0G(migColorScheme, iA04);
        C24128Ban c24128Ban = new C24128Ban();
        c24128Ban.A00 = fbUserSession;
        c24128Ban.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24128Ban;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5A4.class;
    }
}

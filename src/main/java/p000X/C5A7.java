package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5A7 */
/* loaded from: classes4.dex */
public final class C5A7 implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5A8 c5a8 = (C5A8) interfaceC163557ke;
        int iA04 = AbstractC93754aD.A04(fbUserSession, c5a8, 0);
        List list = c5a8.A02;
        MigColorScheme migColorScheme = c5a8.A01;
        C18O.A1L(list, iA04, migColorScheme);
        C9KS c9ks = new C9KS();
        c9ks.A00 = fbUserSession;
        c9ks.A02 = list;
        c9ks.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ks;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5A8.class;
    }
}

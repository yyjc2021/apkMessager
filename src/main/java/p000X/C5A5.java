package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5A5 */
/* loaded from: classes4.dex */
public final class C5A5 implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5A6 c5a6 = (C5A6) interfaceC163557ke;
        AbstractC93754aD.A1K(fbUserSession, c5a6);
        C24890Bn5 c24890Bn5 = new C24890Bn5();
        c24890Bn5.A00 = fbUserSession;
        c24890Bn5.A01 = c5a6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24890Bn5;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5A6.class;
    }
}

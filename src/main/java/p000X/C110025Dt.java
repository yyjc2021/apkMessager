package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Dt */
/* loaded from: classes4.dex */
public final class C110025Dt implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C110035Du c110035Du = (C110035Du) interfaceC162297iV;
        AbstractC93754aD.A1K(fbUserSession, c110035Du);
        C31888EvF c31888EvF = new C31888EvF();
        c31888EvF.A00 = fbUserSession;
        c31888EvF.A01 = c110035Du;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31888EvF;
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C110035Du.class;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5D9 */
/* loaded from: classes4.dex */
public final class C5D9 implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C5DA c5da = (C5DA) e7d;
        AbstractC93764aE.A0j(0, fbUserSession, c5da, c79793nF);
        C24165BbO c24165BbO = new C24165BbO();
        c24165BbO.A00 = fbUserSession;
        c24165BbO.A01 = c5da;
        c24165BbO.A02 = c79793nF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24165BbO;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C5DA.class;
    }
}

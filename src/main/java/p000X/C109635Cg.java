package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Cg */
/* loaded from: classes4.dex */
public final class C109635Cg implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C109645Ch c109645Ch = (C109645Ch) e7d;
        AbstractC93764aE.A0j(0, fbUserSession, c109645Ch, c79793nF);
        C154667Kd c154667Kd = new C154667Kd();
        c154667Kd.A00 = fbUserSession;
        c154667Kd.A02 = c109645Ch;
        c154667Kd.A01 = c79793nF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154667Kd;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C109645Ch.class;
    }
}

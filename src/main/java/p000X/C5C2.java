package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5C2 */
/* loaded from: classes4.dex */
public final class C5C2 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5C3 c5c3 = (C5C3) interfaceC162277iT;
        AbstractC93754aD.A1K(fbUserSession, c5c3);
        C24129Bao c24129Bao = new C24129Bao();
        c24129Bao.A00 = fbUserSession;
        c24129Bao.A01 = c5c3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24129Bao;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5C3.class;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5BX */
/* loaded from: classes4.dex */
public final class C5BX implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5BY c5by = (C5BY) interfaceC162277iT;
        AbstractC93754aD.A1K(fbUserSession, c5by);
        C31885EvC c31885EvC = new C31885EvC();
        c31885EvC.A00 = fbUserSession;
        c31885EvC.A01 = c5by;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31885EvC;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5BY.class;
    }
}

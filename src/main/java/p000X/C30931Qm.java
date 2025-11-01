package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1Qm */
/* loaded from: classes2.dex */
public final class C30931Qm implements InterfaceC875245n {
    @Override // p000X.InterfaceC875245n
    public C1Qe ALh() {
        return new C1Qe("m4a_thread_based_touch_responsiveness_v2", new C1QX[]{new C1QX(new C1QV()), new C1QX(new C1QW(new C1QV(), 200L, 0L, 1L)), new C1QX(new C1QW(new C1QV(), 500L, 0L, 1L)), new C1QX(new C55282dZ(200L)), new C1QX(new C55282dZ(500L))}, new C44H[]{new C1Qa(), new C1Qb(), new C1Qd("endpoint"), new C1Qd("completion_endpoint")}, 895749343);
    }

    @Override // p000X.InterfaceC875245n
    public boolean isEnabled() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322323673926460L);
    }
}

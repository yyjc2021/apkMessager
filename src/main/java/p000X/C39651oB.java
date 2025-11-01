package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1oB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39651oB implements InterfaceC90574Ko {
    public final C273418w A00 = C273518x.A00(163937);
    public final FbUserSession A01;

    public C39651oB(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320257797341334L)) {
            return true;
        }
        c0m4.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36320257797734554L);
    }
}

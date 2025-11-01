package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39771oN implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(67996);
    public final FbUserSession A01;

    public C39771oN(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525539159089L)) {
            return false;
        }
        c0m4.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525540273205L);
    }
}

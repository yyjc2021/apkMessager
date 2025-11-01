package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6VX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VX implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C6VX(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316448163114117L);
    }
}

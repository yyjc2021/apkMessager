package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6Ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135086Ve implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C135086Ve(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325592144042637L);
    }
}

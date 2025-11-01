package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144176oO implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C144176oO(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324282179016154L);
    }
}

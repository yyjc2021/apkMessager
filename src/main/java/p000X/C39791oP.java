package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39791oP implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C39791oP(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return ((MobileConfigUnsafeContext) C1073052h.A00((C1073052h) C272118f.A01(100661))).Ac4(36323367351963834L);
    }
}

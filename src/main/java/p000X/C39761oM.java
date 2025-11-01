package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1oM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39761oM implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C39761oM(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        C272118f.A01(67762);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052376188049L);
    }
}

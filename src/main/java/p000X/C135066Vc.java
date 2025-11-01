package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135066Vc implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C135066Vc(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        AbstractC272018e.A05(99215);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342260175348248L);
    }
}

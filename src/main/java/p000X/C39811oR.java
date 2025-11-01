package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1oR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39811oR implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final C39821oS A01 = (C39821oS) AbstractC272018e.A05(68345);

    public C39811oR(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325987281427313L);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6oM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144156oM implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C144156oM(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        C273418w c273418w = AbstractC53212Yw.A04;
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320193371258948L);
    }
}

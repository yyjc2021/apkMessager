package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135056Vb implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C135056Vb(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        AbstractC29061Hl.A06(this.A00, 68309);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36325755352799988L);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6oL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144146oL implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C144146oL(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        if (this.A01.A17()) {
            return false;
        }
        AbstractC29061Hl.A06(this.A00, 68309);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36325755352799988L);
    }
}

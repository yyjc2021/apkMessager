package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39661oC implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C39661oC(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36323728128234082L);
    }
}

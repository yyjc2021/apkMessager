package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6VZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VZ implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C6VZ(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        AbstractC272018e.A05(68380);
        return ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72339781979671424L);
    }
}

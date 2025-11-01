package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144276oY implements InterfaceC90574Ko {
    public final C273418w A00;
    public final FbUserSession A01;

    public C144276oY(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68870);
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343462766192596L) && C18N.A1X(C1CO.A04(c0m4), 72343462766585817L);
    }
}

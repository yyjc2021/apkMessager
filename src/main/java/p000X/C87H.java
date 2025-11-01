package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.87H, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87H implements InterfaceC90574Ko {
    public final C273418w A00;
    public final FbUserSession A01;

    @NeverInline
    public C87H(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68870);
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C0M4 c0m4 = this.A00.A00;
        return C18N.A1X(C1CO.A04(c0m4), 72343462766192596L) && C18N.A1X(C1CO.A04(c0m4), 72343462766258133L);
    }
}

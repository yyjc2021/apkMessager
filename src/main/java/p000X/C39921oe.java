package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39921oe implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C39921oe(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return ((C34781ei) C272118f.A01(67762)).A11(this.A00) || C18N.A1X(C1CO.A08(), 36325471886727707L);
    }
}

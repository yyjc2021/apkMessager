package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.87L, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87L implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C87L(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C2M9 c2m9 = this.A01.A06;
        if (c2m9 == null || c2m9.ordinal() != 23) {
            return false;
        }
        return C18N.A1X(interfaceC90164IoA08, 36325136877508753L);
    }
}

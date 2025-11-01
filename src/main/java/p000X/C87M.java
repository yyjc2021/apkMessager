package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.87M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87M implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C87M(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return this.A01.A1P() && C18N.A1X(C1CO.A08(), 36325437525285342L);
    }
}

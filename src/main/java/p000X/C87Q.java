package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.87Q, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87Q implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    @NeverInline
    public C87Q(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        ThreadKey threadKey = this.A01;
        return (threadKey.A1S() || threadKey.A16()) && C18N.A1X(C1CO.A08(), 36323281452159102L);
    }
}

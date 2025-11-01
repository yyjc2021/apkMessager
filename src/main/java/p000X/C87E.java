package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.87E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87E implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(68068);
    public final FbUserSession A01;
    public final ThreadKey A02;

    @NeverInline
    public C87E(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A02 = threadKey;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        this.A00.A00.get();
        return C6CU.A00(this.A02);
    }
}

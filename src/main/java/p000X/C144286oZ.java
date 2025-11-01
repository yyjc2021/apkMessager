package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144286oZ implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(69003);
    public final FbUserSession A01;
    public final ThreadKey A02;

    public C144286oZ(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = fbUserSession;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        this.A00.A00.get();
        return C1280461i.A00(this.A01, this.A02);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144256oW implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(69015);
    public final FbUserSession A01;
    public final ThreadKey A02;

    public C144256oW(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = fbUserSession;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        this.A00.A00.get();
        return true;
    }
}

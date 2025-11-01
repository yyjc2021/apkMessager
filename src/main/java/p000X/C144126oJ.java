package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6oJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144126oJ implements InterfaceC90574Ko {
    public final ThreadKey A00;
    public final FbUserSession A01;

    public C144126oJ(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = threadKey;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return AbstractC166547qR.A00(this.A00);
    }
}

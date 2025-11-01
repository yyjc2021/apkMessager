package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144136oK implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C144136oK(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        if (!this.A01.A12()) {
            return false;
        }
        C272118f.A01(82231);
        return C5LG.A00(this.A00);
    }
}

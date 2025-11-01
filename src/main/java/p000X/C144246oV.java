package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6oV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144246oV implements InterfaceC90574Ko {
    public final ThreadKey A00;

    public C144246oV(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        ThreadKey threadKey = this.A00;
        return threadKey.A19() || threadKey.A1S();
    }
}

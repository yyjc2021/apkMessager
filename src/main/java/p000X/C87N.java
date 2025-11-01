package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.87N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87N implements InterfaceC90574Ko {
    public final ThreadKey A00;

    public C87N(ThreadKey threadKey) {
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return this.A00.A17();
    }
}

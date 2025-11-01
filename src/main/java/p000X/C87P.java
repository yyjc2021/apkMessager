package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.87P, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87P implements InterfaceC90574Ko {
    public final ThreadKey A00;

    public C87P(ThreadKey threadKey) {
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        if (this.A00.A17()) {
            return C18N.A1X(C22937Au9.A01((C22937Au9) C272118f.A01(82551)), 36314786019287880L);
        }
        return false;
    }
}

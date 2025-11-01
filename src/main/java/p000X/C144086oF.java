package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144086oF implements InterfaceC90574Ko {
    public final ThreadKey A00;

    public C144086oF(ThreadKey threadKey) {
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return this.A00.A19();
    }
}

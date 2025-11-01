package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6o4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143976o4 implements InterfaceC90574Ko {
    public final ThreadKey A00;
    public final C34251de A01;

    public C143976o4(ThreadKey threadKey, C34251de c34251de) {
        this.A00 = threadKey;
        this.A01 = c34251de;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return this.A00.A15();
    }
}

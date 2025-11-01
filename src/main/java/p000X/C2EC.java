package p000X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.2EC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2EC extends C461420x {
    public final C461420x A00;

    public C2EC(C461420x queue, Object key, ReferenceQueue hash, int next) {
        super(key, hash, next);
        ((C461420x) this).A00 = null;
        this.A00 = queue;
    }

    @Override // p000X.AbstractC90864Ly, p000X.InterfaceC461320w
    public /* bridge */ /* synthetic */ InterfaceC461320w B1t() {
        return this.A00;
    }
}

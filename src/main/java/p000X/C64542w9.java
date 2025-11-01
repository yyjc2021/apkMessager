package p000X;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.2w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64542w9 extends WeakReference implements C4CD {
    public final InterfaceC461320w A00;

    public C64542w9(InterfaceC461320w queue, Object referent, ReferenceQueue entry) {
        super(referent, entry);
        this.A00 = queue;
    }

    @Override // p000X.C4CD
    public C4CD AIe(InterfaceC461320w queue, ReferenceQueue entry) {
        return new C64542w9(queue, get(), entry);
    }

    @Override // p000X.C4CD
    public InterfaceC461320w AmU() {
        return this.A00;
    }
}

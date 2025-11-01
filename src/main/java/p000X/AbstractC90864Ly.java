package p000X;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.4Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90864Ly extends WeakReference implements InterfaceC461320w {
    public final int A00;

    public AbstractC90864Ly(Object queue, ReferenceQueue key, int hash) {
        super(queue, key);
        this.A00 = hash;
    }

    @Override // p000X.InterfaceC461320w
    public final int ArC() {
        return this.A00;
    }

    public InterfaceC461320w B1t() {
        return null;
    }

    @Override // p000X.InterfaceC461320w
    public final Object getKey() {
        return get();
    }
}

package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.3bU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C74623bU extends WeakReference implements AnonymousClass441 {
    public final int A00;
    public final AnonymousClass441 A01;
    public volatile InterfaceC89394Ex A02;

    @NeverInline
    public C74623bU(AnonymousClass441 queue, Object key, ReferenceQueue hash, int next) {
        super(key, hash);
        this.A02 = ConcurrentMapC31751Wg.A0M;
        this.A00 = next;
        this.A01 = queue;
    }

    @Override // p000X.AnonymousClass441
    public long AWv() {
        if (this instanceof C37V) {
            return ((C37V) this).A04;
        }
        if (this instanceof C37T) {
            return ((C37T) this).A02;
        }
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass441
    public int ArC() {
        return this.A00;
    }

    @Override // p000X.AnonymousClass441
    public AnonymousClass441 B1s() {
        return this.A01;
    }

    @Override // p000X.AnonymousClass441
    public AnonymousClass441 B1y() {
        if (this instanceof C37V) {
            return ((C37V) this).A00;
        }
        if (this instanceof C37T) {
            return ((C37T) this).A00;
        }
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass441
    public AnonymousClass441 B1z() {
        if (this instanceof C37U) {
            return ((C37U) this).A00;
        }
        if (this instanceof C37V) {
            return ((C37V) this).A01;
        }
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass441
    public AnonymousClass441 B7F() {
        if (this instanceof C37V) {
            return ((C37V) this).A02;
        }
        if (this instanceof C37T) {
            return ((C37T) this).A01;
        }
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass441
    public AnonymousClass441 B7G() {
        if (this instanceof C37U) {
            return ((C37U) this).A01;
        }
        if (this instanceof C37V) {
            return ((C37V) this).A03;
        }
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass441
    public InterfaceC89394Ex BMl() {
        return this.A02;
    }

    @Override // p000X.AnonymousClass441
    public long BP8() {
        if (this instanceof C37U) {
            return ((C37U) this).A02;
        }
        if (this instanceof C37V) {
            return ((C37V) this).A05;
        }
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass441
    public void Cvw(long time) {
        if (this instanceof C37V) {
            ((C37V) this).A04 = time;
        } else {
            if (!(this instanceof C37T)) {
                throw AnonymousClass001.A0p();
            }
            ((C37T) this).A02 = time;
        }
    }

    @Override // p000X.AnonymousClass441
    public void D1m(AnonymousClass441 next) {
        if (this instanceof C37V) {
            ((C37V) this).A00 = next;
        } else {
            if (!(this instanceof C37T)) {
                throw AnonymousClass001.A0p();
            }
            ((C37T) this).A00 = next;
        }
    }

    @Override // p000X.AnonymousClass441
    public void D1n(AnonymousClass441 next) {
        if (this instanceof C37U) {
            ((C37U) this).A00 = next;
        } else {
            if (!(this instanceof C37V)) {
                throw AnonymousClass001.A0p();
            }
            ((C37V) this).A01 = next;
        }
    }

    @Override // p000X.AnonymousClass441
    public void D3V(AnonymousClass441 previous) {
        if (this instanceof C37V) {
            ((C37V) this).A02 = previous;
        } else {
            if (!(this instanceof C37T)) {
                throw AnonymousClass001.A0p();
            }
            ((C37T) this).A01 = previous;
        }
    }

    @Override // p000X.AnonymousClass441
    public void D3W(AnonymousClass441 previous) {
        if (this instanceof C37U) {
            ((C37U) this).A01 = previous;
        } else {
            if (!(this instanceof C37V)) {
                throw AnonymousClass001.A0p();
            }
            ((C37V) this).A03 = previous;
        }
    }

    @Override // p000X.AnonymousClass441
    public void D65(InterfaceC89394Ex valueReference) {
        this.A02 = valueReference;
    }

    @Override // p000X.AnonymousClass441
    public void D6u(long time) {
        if (this instanceof C37U) {
            ((C37U) this).A02 = time;
        } else {
            if (!(this instanceof C37V)) {
                throw AnonymousClass001.A0p();
            }
            ((C37V) this).A05 = time;
        }
    }

    @Override // p000X.AnonymousClass441
    public Object getKey() {
        return get();
    }
}

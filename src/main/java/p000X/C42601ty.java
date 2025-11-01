package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42601ty {
    public final int A00;
    public final int A01;
    public final boolean A02;
    public final /* synthetic */ AtomicReferenceArray A03;
    public volatile /* synthetic */ Object _next$volatile;
    public volatile /* synthetic */ long _state$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater A06 = AtomicReferenceFieldUpdater.newUpdater(C42601ty.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A05 = AtomicLongFieldUpdater.newUpdater(C42601ty.class, "_state$volatile");
    public static final C0AO A04 = new C0AO("REMOVE_FROZEN");

    public C42601ty(int i, boolean z) {
        this.A00 = i;
        this.A02 = z;
        int i2 = i - 1;
        this.A01 = i2;
        this.A03 = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if ((i & i2) != 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
    }

    @NeverInline
    public static final long A00(C42601ty c42601ty) {
        long j;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = A05;
        do {
            j = atomicLongFieldUpdater.get(c42601ty);
            if ((j & 1152921504606846976L) != 0) {
                return j;
            }
            j2 = j | 1152921504606846976L;
        } while (!atomicLongFieldUpdater.compareAndSet(c42601ty, j, j2));
        return j2;
    }

    public static final C42601ty A01(C42601ty c42601ty, long j) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A06;
        while (true) {
            C42601ty c42601ty2 = (C42601ty) atomicReferenceFieldUpdater.get(c42601ty);
            if (c42601ty2 != null) {
                return c42601ty2;
            }
            C42601ty c42601ty3 = new C42601ty(c42601ty.A00 * 2, c42601ty.A02);
            int i = (int) ((1073741823 & j) >> 0);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = c42601ty.A01;
                if ((i & i3) != (i3 & i2)) {
                    Object c78383ka = c42601ty.A03.get(i3 & i);
                    if (c78383ka == null) {
                        c78383ka = new C78383ka(i);
                    }
                    c42601ty3.A03.set(c42601ty3.A01 & i, c78383ka);
                    i++;
                }
            }
            A05.set(c42601ty3, j & (-1152921504606846977L));
            AbstractC42711uA.A00(c42601ty, null, c42601ty3, atomicReferenceFieldUpdater);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A02(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = A05;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (j & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i = (int) ((1073741823 & j) >> 0);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.A01;
            if (((i2 + 2) & i3) == (i & i3)) {
                break;
            }
            if (!this.A02 && this.A03.get(i2 & i3) != null) {
                int i4 = this.A00;
                if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                    break;
                }
            } else if (atomicLongFieldUpdater.compareAndSet(this, j, (j & (-1152921503533105153L)) | (((i2 + 1) & 1073741823) << 30))) {
                this.A03.set(i2 & i3, obj);
                C42601ty c42601tyA01 = this;
                while ((atomicLongFieldUpdater.get(c42601tyA01) & 1152921504606846976L) != 0) {
                    c42601tyA01 = A01(c42601tyA01, A00(c42601tyA01));
                    AtomicReferenceArray atomicReferenceArray = c42601tyA01.A03;
                    int i5 = c42601tyA01.A01 & i2;
                    Object obj2 = atomicReferenceArray.get(i5);
                    if (!(obj2 instanceof C78383ka) || ((C78383ka) obj2).A00 != i2) {
                        return 0;
                    }
                    atomicReferenceArray.set(i5, obj);
                }
                return 0;
            }
        }
    }

    public final Object A03() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = A05;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j) != 0) {
                return A04;
            }
            int i = this.A01;
            int i2 = ((int) ((1152921503533105152L & j) >> 30)) & i;
            int i3 = i & ((int) ((1073741823 & j) >> 0));
            if (i2 == i3) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.A03;
            Object obj = atomicReferenceArray.get(i3);
            if (obj == null) {
                if (this.A02) {
                    return null;
                }
            } else {
                if (obj instanceof C78383ka) {
                    return null;
                }
                long j2 = ((r4 + 1) & 1073741823) << 0;
                if (atomicLongFieldUpdater.compareAndSet(this, j, (j & (-1073741824)) | j2)) {
                    atomicReferenceArray.set(i3, null);
                    return obj;
                }
                if (this.A02) {
                    C42601ty c42601tyA01 = this;
                    while (true) {
                        long j3 = atomicLongFieldUpdater.get(c42601tyA01);
                        int i4 = (int) ((1073741823 & j3) >> 0);
                        if ((1152921504606846976L & j3) != 0) {
                            c42601tyA01 = A01(c42601tyA01, A00(c42601tyA01));
                        } else {
                            if (atomicLongFieldUpdater.compareAndSet(c42601tyA01, j3, (j3 & (-1073741824)) | j2)) {
                                c42601tyA01.A03.set(c42601tyA01.A01 & i4, null);
                                return obj;
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean A04() {
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = A05;
        do {
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, j | 2305843009213693952L));
        return true;
    }
}

package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.2tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C63402tt {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A00 = AtomicReferenceFieldUpdater.newUpdater(C63402tt.class, Object.class, "_cur$volatile");
    public volatile /* synthetic */ Object _cur$volatile;

    public final int A00() {
        long j = C42601ty.A05.get(A00.get(this));
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j) >> 0)));
    }

    public final Object A01() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A00;
        while (true) {
            C42601ty c42601ty = (C42601ty) atomicReferenceFieldUpdater.get(this);
            Object objA03 = c42601ty.A03();
            if (objA03 != C42601ty.A04) {
                return objA03;
            }
            AbstractC42711uA.A00(this, c42601ty, C42601ty.A01(c42601ty, C42601ty.A00(c42601ty)), atomicReferenceFieldUpdater);
        }
    }

    public final boolean A02(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A00;
        while (true) {
            C42601ty c42601ty = (C42601ty) atomicReferenceFieldUpdater.get(this);
            int iA02 = c42601ty.A02(obj);
            if (iA02 == 0) {
                return true;
            }
            if (iA02 != 1) {
                return false;
            }
            AbstractC42711uA.A00(this, c42601ty, C42601ty.A01(c42601ty, C42601ty.A00(c42601ty)), atomicReferenceFieldUpdater);
        }
    }
}

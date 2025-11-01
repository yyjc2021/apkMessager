package p000X;

import android.util.LongSparseArray;
import android.util.SparseIntArray;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4cD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C94794cD {
    public static C94794cD A04;
    public static final C94804cE A05 = new C94804cE();
    public final LongSparseArray A02 = new LongSparseArray();
    public final LongSparseArray A00 = new LongSparseArray();
    public final SparseIntArray A03 = new SparseIntArray();
    public final C0SN A01 = new C0SN(0);

    @NeverInline
    public C94794cD() {
    }

    public synchronized C4D5 A00(long j) {
        return (C4D5) this.A02.get(j);
    }

    public synchronized void A01() {
        this.A02.clear();
        this.A00.clear();
        this.A01.clear();
    }

    public synchronized void A02(C4D5 c4d5) {
        int markerId = c4d5.getMarkerId();
        LongSparseArray longSparseArray = this.A00;
        long j = markerId;
        C4D5 c4d52 = (C4D5) longSparseArray.get(j);
        if (c4d52 != null) {
            c4d5.Bib("ttrc_marker_overlap", true);
            c4d52.Bib("ttrc_marker_overlap", true);
        }
        this.A02.put(c4d5.BLJ(), c4d5);
        longSparseArray.put(j, c4d5);
        SparseIntArray sparseIntArray = this.A03;
        sparseIntArray.put(markerId, sparseIntArray.get(markerId, 0) + 1);
        this.A01.add(Integer.valueOf(markerId));
    }

    public synchronized void A03(C4D5 c4d5) {
        int markerId = c4d5.getMarkerId();
        this.A00.remove(markerId);
        this.A02.remove(c4d5.BLJ());
        SparseIntArray sparseIntArray = this.A03;
        int i = sparseIntArray.get(markerId);
        sparseIntArray.put(markerId, i - 1);
        if (i == 1) {
            this.A01.remove(Integer.valueOf(markerId));
        }
    }
}

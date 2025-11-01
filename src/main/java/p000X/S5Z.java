package p000X;

import androidx.compose.runtime.snapshots.Snapshot;

/* loaded from: classes11.dex */
public final class S5Z extends AbstractC57288SkM {
    public static final Object A05 = AnonymousClass001.A0S();
    public int A00;
    public int A01;
    public long A02;
    public THL A03;
    public Object A04;

    /* JADX WARN: Removed duplicated region for block: B:89:0x009e A[PHI: r2
      0x009e: PHI (r2v5 int) = (r2v4 int), (r2v7 int) binds: [B:73:0x0044, B:88:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A02(Snapshot snapshot) {
        THL thl;
        AbstractC57288SkM abstractC57288SkMA04;
        synchronized (TWG.A08) {
            thl = this.A03;
        }
        int i = 7;
        if (AnonymousClass001.A1N(thl.A01)) {
            C59779TxW c59779TxWA00 = TKN.A00();
            Object[] objArr = c59779TxWA00.A01;
            int i2 = c59779TxWA00.A00;
            for (int i3 = 0; i3 < i2; i3++) {
                ((U97) objArr[i3]).DBo();
            }
            try {
                Object[] objArr2 = thl.A04;
                int[] iArr = thl.A02;
                long[] jArr = thl.A03;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    int iIdentityHashCode = 7;
                    while (true) {
                        long j = jArr[i4];
                        if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA09 = AbstractC56224RyX.A09(i4, length);
                            for (int i5 = 0; i5 < iA09; i5++) {
                                if ((j & 255) < 128) {
                                    int i6 = (i4 << 3) + i5;
                                    UA8 ua8 = (UA8) objArr2[i6];
                                    if (iArr[i6] == 1) {
                                        if (ua8 instanceof S5R) {
                                            S5R s5r = (S5R) ua8;
                                            abstractC57288SkMA04 = S5R.A00((S5Z) TWG.A04(snapshot, s5r.A00), s5r, snapshot, s5r.A02, false);
                                        } else {
                                            abstractC57288SkMA04 = TWG.A04(snapshot, ua8.Aox());
                                        }
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(abstractC57288SkMA04)) * 31) + C18O.A00(abstractC57288SkMA04.A00);
                                    }
                                }
                                j >>= 8;
                            }
                            if (iA09 != 8) {
                                break;
                            }
                            if (i4 == length) {
                                break;
                            }
                            i4++;
                        }
                    }
                    i = iIdentityHashCode;
                }
            } finally {
                Object[] objArr3 = c59779TxWA00.A01;
                int i7 = c59779TxWA00.A00;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((U97) objArr3[i8]).APH();
                }
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(Snapshot snapshot) {
        boolean z;
        boolean z2;
        Object obj = TWG.A08;
        synchronized (obj) {
            z = false;
            if (this.A02 == snapshot.A04()) {
                z2 = this.A01 != snapshot.A03();
            }
        }
        if (this.A04 != A05 && (!z2 || this.A00 == A02(snapshot))) {
            z = true;
            if (z2) {
                synchronized (obj) {
                    this.A02 = snapshot.A04();
                    this.A01 = snapshot.A03();
                }
            }
        }
        return z;
    }
}

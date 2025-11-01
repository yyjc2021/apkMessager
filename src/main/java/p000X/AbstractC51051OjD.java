package p000X;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.OjD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51051OjD implements InterfaceC55708Rn9, InterfaceC56113RwD {
    public int A00;
    public final int A01;
    public final C6M3 A02;
    public final int[] A03;
    public final long[] A04;
    public final C132756Mc[] A05;

    public AbstractC51051OjD(C6M3 c6m3, int... iArr) {
        C132756Mc[] c132756McArr;
        int i;
        int length = iArr.length;
        if (length <= 0) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        this.A02 = c6m3;
        this.A01 = length;
        C132756Mc[] c132756McArr2 = new C132756Mc[length];
        this.A05 = c132756McArr2;
        int i2 = 0;
        do {
            int i3 = iArr[i2];
            c132756McArr = c6m3.A04;
            c132756McArr2[i2] = c132756McArr[i3];
            i2++;
        } while (i2 < length);
        Arrays.sort(c132756McArr2, new C50913Ogt(16));
        int i4 = this.A01;
        int[] iArr2 = new int[i4];
        this.A03 = iArr2;
        for (int i5 = 0; i5 < i4; i5++) {
            C132756Mc c132756Mc = this.A05[i5];
            while (true) {
                if (i >= c132756McArr.length) {
                    i = -1;
                    break;
                }
                i = c132756Mc != c132756McArr[i] ? i + 1 : 0;
            }
            iArr2[i5] = i;
        }
        this.A04 = new long[i4];
    }

    @Override // p000X.InterfaceC132646Lr
    public int ASG(List list, long j) {
        return list.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // p000X.InterfaceC132646Lr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ASR(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zBc4 = Bc4(i, jElapsedRealtime);
        int i2 = 0;
        while (true) {
            if (i2 < this.A01) {
                if (zBc4) {
                    break;
                }
                if (i2 != i) {
                    zBc4 = true;
                    if (Bc4(i2, jElapsedRealtime)) {
                        zBc4 = false;
                    }
                }
                i2++;
            } else if (!zBc4) {
                return false;
            }
        }
        long[] jArr = this.A04;
        long j2 = jArr[i];
        long j3 = jElapsedRealtime + j;
        if (((jElapsedRealtime ^ j3) & (j ^ j3)) < 0) {
            j3 = Long.MAX_VALUE;
        }
        jArr[i] = Math.max(j2, j3);
        return true;
    }

    @Override // p000X.InterfaceC55949Rt4
    public final C132756Mc ApV(int i) {
        return this.A05[i];
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int Asu(int i) {
        return this.A03[i];
    }

    @Override // p000X.InterfaceC132646Lr
    public final C132756Mc BCn() {
        return this.A05[BCo()];
    }

    @Override // p000X.InterfaceC132646Lr
    public final int BCp() {
        return this.A03[BCo()];
    }

    @Override // p000X.InterfaceC55949Rt4
    public final C6M3 BKd() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int BT7(int i) {
        for (int i2 = 0; i2 < this.A01; i2++) {
            if (this.A03[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int BT8(C132756Mc c132756Mc) {
        boolean zEquals;
        for (int i = 0; i < this.A01; i++) {
            C132756Mc[] c132756McArr = this.A05;
            C132756Mc c132756Mc2 = c132756McArr[i];
            if (c132756Mc2 != c132756Mc) {
                if (c132756Mc2.A0Y != null) {
                    zEquals = c132756McArr[i].A0Y.equals(c132756Mc.A0Y);
                } else if (c132756Mc.A0Y == null) {
                    zEquals = c132756McArr[i].equals(c132756Mc);
                } else {
                    continue;
                }
                if (!zEquals) {
                }
            }
            return i;
        }
        return -1;
    }

    @Override // p000X.InterfaceC132646Lr
    public boolean Bc4(int i, long j) {
        return this.A04[i] > j;
    }

    @Override // p000X.InterfaceC55708Rn9
    public /* synthetic */ void Bly(QGV qgv) {
    }

    public void CKN(boolean z) {
    }

    public void CKl(float f) {
    }

    public /* synthetic */ boolean D7T(R0D r0d, List list, long j) {
        return false;
    }

    @Override // p000X.InterfaceC132646Lr
    public void disable() {
    }

    @Override // p000X.InterfaceC132646Lr
    public void enable() {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                AbstractC51051OjD abstractC51051OjD = (AbstractC51051OjD) obj;
                if (this.A02 != abstractC51051OjD.A02 || !Arrays.equals(this.A03, abstractC51051OjD.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iIdentityHashCode = (System.identityHashCode(this.A02) * 31) + Arrays.hashCode(this.A03);
        this.A00 = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int length() {
        return this.A03.length;
    }
}

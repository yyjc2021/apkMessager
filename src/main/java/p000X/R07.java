package p000X;

import android.os.SystemClock;
import androidx.media3.common.util.Util;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class R07 implements InterfaceC132646Lr {
    public int A00;
    public final C132756Mc[] A01;
    public final long[] A02;
    public final int A03;
    public final C6M3 A04;
    public final int[] A05;

    public R07(C6M3 c6m3, int[] iArr) {
        int i;
        int length = iArr.length;
        AbstractC116205dI.A06(C18O.A1T(length));
        AbstractC116205dI.A01(c6m3);
        this.A04 = c6m3;
        this.A03 = length;
        C132756Mc[] c132756McArr = new C132756Mc[length];
        this.A01 = c132756McArr;
        for (int i2 = 0; i2 < length; i2++) {
            c132756McArr[i2] = c6m3.A04[iArr[i2]];
        }
        Arrays.sort(c132756McArr, new C50913Ogt(1));
        int i3 = this.A03;
        int[] iArr2 = new int[i3];
        this.A05 = iArr2;
        for (int i4 = 0; i4 < i3; i4++) {
            C132756Mc c132756Mc = this.A01[i4];
            while (true) {
                C132756Mc[] c132756McArr2 = c6m3.A04;
                if (i >= c132756McArr2.length) {
                    i = -1;
                    break;
                }
                i = c132756Mc != c132756McArr2[i] ? i + 1 : 0;
            }
            iArr2[i4] = i;
        }
        this.A02 = new long[i3];
    }

    @Override // p000X.InterfaceC132646Lr
    public int ASG(List list, long j) {
        int i;
        int i2;
        if (this instanceof C51462Otj) {
            C51462Otj c51462Otj = (C51462Otj) this;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = c51462Otj.A07;
            if (j2 == -9223372036854775807L || jElapsedRealtime - j2 >= c51462Otj.A0B || (!list.isEmpty() && !AbstractC53412Zr.A05(list).equals(c51462Otj.A0D))) {
                c51462Otj.A07 = jElapsedRealtime;
                c51462Otj.A0D = list.isEmpty() ? null : (AbstractC51459Otg) AbstractC53412Zr.A05(list);
                int i3 = 0;
                if (!list.isEmpty()) {
                    int size = list.size();
                    long jA09 = Util.A09(c51462Otj.A02, ((R0D) list.get(size - 1)).A03 - j);
                    long j3 = c51462Otj.A0A;
                    if (jA09 < j3) {
                        return size;
                    }
                    if (!list.isEmpty()) {
                        AbstractC53412Zr.A05(list);
                    }
                    C132756Mc c132756Mc = ((R07) c51462Otj).A01[C51462Otj.A00(c51462Otj, jElapsedRealtime)];
                    while (i3 < size) {
                        R0D r0d = (R0D) list.get(i3);
                        C132756Mc c132756Mc2 = r0d.A04;
                        if (Util.A09(c51462Otj.A02, r0d.A03 - j) < j3 || c132756Mc2.A05 >= c132756Mc.A05 || (i = c132756Mc2.A0D) == -1 || i > c51462Otj.A03 || (i2 = c132756Mc2.A0Q) == -1 || i2 > c51462Otj.A04 || i >= c132756Mc.A0D) {
                            i3++;
                        }
                    }
                    return size;
                }
                return i3;
            }
        }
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
            if (i2 < this.A03) {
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
        long[] jArr = this.A02;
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
        return this.A01[i];
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int Asu(int i) {
        return this.A05[i];
    }

    @Override // p000X.InterfaceC132646Lr
    public final C132756Mc BCn() {
        return this.A01[BCo()];
    }

    @Override // p000X.InterfaceC132646Lr
    public final int BCp() {
        return this.A05[BCo()];
    }

    @Override // p000X.InterfaceC55949Rt4
    public final C6M3 BKd() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int BT7(int i) {
        for (int i2 = 0; i2 < this.A03; i2++) {
            if (this.A05[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int BT8(C132756Mc c132756Mc) {
        for (int i = 0; i < this.A03; i++) {
            if (this.A01[i] == c132756Mc) {
                return i;
            }
        }
        return -1;
    }

    @Override // p000X.InterfaceC132646Lr
    public boolean Bc4(int i, long j) {
        return this.A02[i] > j;
    }

    @Override // p000X.InterfaceC132646Lr
    public void CKN(boolean z) {
    }

    @Override // p000X.InterfaceC132646Lr
    public void CKl(float f) {
        if (this instanceof C51462Otj) {
            ((C51462Otj) this).A02 = f;
        }
    }

    @Override // p000X.InterfaceC132646Lr
    public /* synthetic */ boolean D7T(R0D r0d, List list, long j) {
        return false;
    }

    @Override // p000X.InterfaceC132646Lr
    public void disable() {
        if (this instanceof C51462Otj) {
            ((C51462Otj) this).A0D = null;
        }
    }

    @Override // p000X.InterfaceC132646Lr
    public void enable() {
        if (this instanceof C51462Otj) {
            C51462Otj c51462Otj = (C51462Otj) this;
            c51462Otj.A07 = -9223372036854775807L;
            c51462Otj.A0D = null;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                R07 r07 = (R07) obj;
                if (!this.A04.equals(r07.A04) || !Arrays.equals(this.A05, r07.A05)) {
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
        int iIdentityHashCode = (System.identityHashCode(this.A04) * 31) + Arrays.hashCode(this.A05);
        this.A00 = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // p000X.InterfaceC55949Rt4
    public final int length() {
        return this.A05.length;
    }
}

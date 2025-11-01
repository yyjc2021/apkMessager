package p000X;

import android.os.SystemClock;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Otj */
/* loaded from: classes10.dex */
public final class C51462Otj extends R07 {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public InterfaceC111315Jt A0C;
    public AbstractC51459Otg A0D;
    public C5Jz A0E;
    public ImmutableList A0F;

    /* JADX WARN: Multi-variable type inference failed */
    public static int A00(C51462Otj c51462Otj, long j) {
        long bitrateEstimate = (long) (((long) (c51462Otj.A0E.getBitrateEstimate() * c51462Otj.A00)) / c51462Otj.A02);
        ImmutableList immutableList = c51462Otj.A0F;
        if (!immutableList.isEmpty()) {
            int i = 1;
            while (i < immutableList.size() - 1 && ((C52813Ptp) immutableList.get(i)).A01 < bitrateEstimate) {
                i++;
            }
            C52813Ptp c52813Ptp = (C52813Ptp) immutableList.get(i - 1);
            C52813Ptp c52813Ptp2 = (C52813Ptp) immutableList.get(i);
            long j2 = c52813Ptp.A01;
            float f = (bitrateEstimate - j2) / (c52813Ptp2.A01 - j2);
            bitrateEstimate = c52813Ptp.A00 + ((long) (f * (c52813Ptp2.A00 - r3)));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ((R07) c51462Otj).A03; i3++) {
            if (j == Long.MIN_VALUE || !c51462Otj.Bc4(i3, j)) {
                if (((R07) c51462Otj).A01[i3].A05 <= bitrateEstimate) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }

    public static void A01(List list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            ImmutableList.Builder builder = (ImmutableList.Builder) list.get(i);
            if (builder != null) {
                long j3 = jArr[i];
                C52813Ptp c52813Ptp = new C52813Ptp();
                c52813Ptp.A01 = j;
                c52813Ptp.A00 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c52813Ptp);
            }
        }
    }

    @Override // p000X.InterfaceC132646Lr
    public int BCo() {
        return this.A06;
    }

    @Override // p000X.InterfaceC132646Lr
    public Object BCu() {
        return null;
    }

    @Override // p000X.InterfaceC132646Lr
    public int BCv() {
        return this.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0091  */
    @Override // p000X.InterfaceC132646Lr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJ3(List list, InterfaceC56080RvV[] interfaceC56080RvVArr, long j, long j2, long j3) {
        long jAed;
        int iA00;
        long jMin;
        int iBT8;
        long j4 = j3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.A06;
        if (i < interfaceC56080RvVArr.length) {
            interfaceC56080RvV = interfaceC56080RvVArr[i];
            if (interfaceC56080RvV.BlR()) {
                jAed = interfaceC56080RvV.Aed() - interfaceC56080RvV.Aef();
                break;
            }
            for (InterfaceC56080RvV interfaceC56080RvV : interfaceC56080RvVArr) {
                if (interfaceC56080RvV.BlR()) {
                    jAed = interfaceC56080RvV.Aed() - interfaceC56080RvV.Aef();
                    break;
                }
            }
            jAed = -9223372036854775807L;
            if (!list.isEmpty()) {
                R0D r0d = (R0D) AbstractC53412Zr.A05(list);
                long j5 = r0d.A03;
                if (j5 != -9223372036854775807L) {
                    long j6 = r0d.A02;
                    if (j6 != -9223372036854775807L) {
                        jAed = j6 - j5;
                    }
                }
            }
        }
        int i2 = this.A05;
        if (i2 == 0) {
            this.A05 = 1;
            iA00 = A00(this, jElapsedRealtime);
        } else {
            int i3 = this.A06;
            if (!list.isEmpty() && (iBT8 = BT8(((R0D) AbstractC53412Zr.A05(list)).A04)) != -1) {
                i2 = ((R0D) AbstractC53412Zr.A05(list)).A00;
                i3 = iBT8;
            }
            iA00 = A00(this, jElapsedRealtime);
            if (!Bc4(i3, jElapsedRealtime)) {
                C132756Mc[] c132756McArr = super.A01;
                C132756Mc c132756Mc = c132756McArr[i3];
                C132756Mc c132756Mc2 = c132756McArr[iA00];
                if (j3 == -9223372036854775807L) {
                    jMin = this.A09;
                } else {
                    if (jAed != -9223372036854775807L) {
                        j4 = j3 - jAed;
                    }
                    jMin = Math.min((long) (j4 * this.A01), this.A09);
                }
                int i4 = c132756Mc2.A05;
                int i5 = c132756Mc.A05;
                if ((i4 > i5 && j2 < jMin) || (i4 < i5 && j2 >= this.A08)) {
                    iA00 = i3;
                }
            }
            if (iA00 != i3) {
                i2 = 3;
            }
            this.A05 = i2;
        }
        this.A06 = iA00;
    }
}

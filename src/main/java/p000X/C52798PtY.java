package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.PtY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52798PtY {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public C132756Mc A08;
    public long[] A09;
    public long[] A0A;
    public QK3[] A0B;

    public C52798PtY A00(C132756Mc c132756Mc) {
        int i = this.A00;
        int i2 = this.A03;
        long j = this.A07;
        long j2 = this.A06;
        long j3 = this.A04;
        long j4 = this.A05;
        int i3 = this.A02;
        QK3[] qk3Arr = this.A0B;
        int i4 = this.A01;
        long[] jArr = this.A09;
        long[] jArr2 = this.A0A;
        C52798PtY c52798PtY = new C52798PtY();
        c52798PtY.A00 = i;
        c52798PtY.A03 = i2;
        c52798PtY.A07 = j;
        c52798PtY.A06 = j2;
        c52798PtY.A04 = j3;
        c52798PtY.A05 = j4;
        c52798PtY.A08 = c132756Mc;
        c52798PtY.A02 = i3;
        c52798PtY.A0B = qk3Arr;
        c52798PtY.A01 = i4;
        c52798PtY.A09 = jArr;
        c52798PtY.A0A = jArr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52798PtY;
    }
}

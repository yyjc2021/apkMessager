package p000X;

import java.util.Locale;

/* loaded from: classes10.dex */
public final class QS4 {
    public long A00;
    public long A01;
    public InterfaceC56096Rvl A02;
    public AbstractC54000QlN A03;
    public final long A04;
    public final InterfaceC55607RlU A05;
    public final InterfaceC55707Rn8 A06;
    public final C52825Pu4 A07;
    public final boolean A08;

    public QS4(InterfaceC55607RlU interfaceC55607RlU, InterfaceC55707Rn8 interfaceC55707Rn8, InterfaceC56096Rvl interfaceC56096Rvl, C52825Pu4 c52825Pu4, AbstractC54000QlN abstractC54000QlN, long j, long j2, long j3, boolean z) {
        this.A04 = j;
        this.A00 = j2;
        this.A03 = abstractC54000QlN;
        this.A07 = c52825Pu4;
        this.A01 = j3;
        this.A05 = interfaceC55607RlU;
        this.A02 = interfaceC56096Rvl;
        this.A08 = z;
        this.A06 = interfaceC55707Rn8 == null ? new C6K4() : interfaceC55707Rn8;
    }

    public long A00() {
        if (this.A02.BCc(this.A00) == -1) {
            return -1L;
        }
        InterfaceC56096Rvl interfaceC56096Rvl = this.A02;
        return AbstractC50864Ofz.A0M(interfaceC56096Rvl.Aow() + this.A01, interfaceC56096Rvl.BCc(this.A00));
    }

    public long A01(long j) {
        return AbstractC50864Ofz.A0M(this.A02.Aou(this.A00, j) + this.A01, this.A02.Aag(this.A00, j));
    }

    public long A02(long j) throws C52127Pcb {
        InterfaceC56096Rvl interfaceC56096Rvl = this.A02;
        long j2 = this.A01;
        long j3 = j - j2;
        long jAow = interfaceC56096Rvl.Aow();
        if (j3 >= jAow) {
            return interfaceC56096Rvl.Akt(j3, this.A00);
        }
        throw new C52127Pcb(String.format(Locale.US, "Segment number without shift number is behind, segmentNum=%d ,segmentNumShift=%d ,firstSegmentNum=%d", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(jAow)));
    }

    public long A03(long j) {
        return InterfaceC56096Rvl.A00(this, j) + this.A02.Akt(j - this.A01, this.A00);
    }

    public long A04(long j) {
        return this.A02.BCe(j, this.A00) + this.A01;
    }

    public boolean A05(long j) {
        InterfaceC56096Rvl interfaceC56096Rvl = this.A02;
        long jA0M = AbstractC50864Ofz.A0M(interfaceC56096Rvl.Aow(), interfaceC56096Rvl.BCc(this.A00));
        return j < (this.A04 + this.A02.BJk(jA0M)) + this.A02.Akt(jA0M, this.A00);
    }
}

package p000X;

import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class RDQ implements InterfaceC56096Rvl {
    public long A00;
    public C54307R0b A01;

    @Override // p000X.InterfaceC56096Rvl
    public long Aag(long j, long j2) {
        return this.A01.A00;
    }

    @Override // p000X.InterfaceC56096Rvl
    public long Akt(long j, long j2) {
        return this.A01.A02[(int) j];
    }

    @Override // p000X.InterfaceC56096Rvl
    public long Aou(long j, long j2) {
        return 0L;
    }

    @Override // p000X.InterfaceC56096Rvl
    public long Aow() {
        return 0L;
    }

    @Override // p000X.InterfaceC56096Rvl
    public long B23(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // p000X.InterfaceC56096Rvl
    public int B6o(long j) {
        return -1;
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BCc(long j) {
        return this.A01.A00;
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BCe(long j, long j2) {
        C54307R0b c54307R0b = this.A01;
        return Util.A07(c54307R0b.A04, j + this.A00, true);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BCf(long j) {
        return -1L;
    }

    @Override // p000X.InterfaceC56096Rvl
    public C53607QRo BCg(long j) {
        return new C53607QRo(null, this.A01.A03[(int) j], r2.A01[r1]);
    }

    @Override // p000X.InterfaceC56096Rvl
    public long BJk(long j) {
        return this.A01.A04[(int) j] - this.A00;
    }

    @Override // p000X.InterfaceC56096Rvl
    public boolean BXI() {
        return true;
    }
}

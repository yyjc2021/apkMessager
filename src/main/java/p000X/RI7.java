package p000X;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes10.dex */
public final class RI7 implements InterfaceC56108Rw8 {
    public InterfaceC56107Rw7 A00;

    @Override // p000X.InterfaceC56108Rw8
    public void A81(int i) throws EOFException, InterruptedIOException {
        ((C6OG) this.A00).A03(i, false);
    }

    @Override // p000X.InterfaceC56108Rw8
    public long B55() {
        return ((C6OG) this.A00).A02 + r0.A01;
    }

    @Override // p000X.InterfaceC56108Rw8
    public long B6d() {
        return ((C6OG) this.A00).A02;
    }

    @Override // p000X.InterfaceC56108Rw8
    public int Cgo(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iMin;
        C24750yX.A0G(bArr, 0);
        C6OG c6og = (C6OG) this.A00;
        C6OG.A02(c6og, i2);
        int i3 = c6og.A00;
        int i4 = c6og.A01;
        int i5 = i3 - i4;
        if (i5 == 0) {
            iMin = C6OG.A00(c6og, c6og.A03, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c6og.A00 += iMin;
        } else {
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(c6og.A03, c6og.A01, bArr, i, iMin);
        c6og.A01 += iMin;
        return iMin;
    }

    @Override // p000X.InterfaceC56108Rw8
    public void Cgq(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        this.A00.Cgq(bArr, i, i2);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean Cgr(byte[] bArr, int i, int i2, boolean z) {
        C24750yX.A0G(bArr, 0);
        return this.A00.Cgr(bArr, 0, i2, z);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean Ckv(byte[] bArr, int i, int i2, boolean z) {
        C24750yX.A0G(bArr, 0);
        return this.A00.Ckv(bArr, 0, i2, z);
    }

    @Override // p000X.InterfaceC56108Rw8
    public void Cs1() {
        ((C6OG) this.A00).A01 = 0;
    }

    @Override // p000X.InterfaceC56108Rw8
    public int DB0(int i) {
        return this.A00.DB0(i);
    }

    @Override // p000X.InterfaceC56108Rw8
    public void DB5(int i) throws EOFException, InterruptedIOException {
        ((C6OG) this.A00).DB6(i, false);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean DB6(int i, boolean z) {
        return this.A00.DB6(i, true);
    }

    @Override // p000X.InterfaceC56108Rw8
    public long getLength() {
        return ((C6OG) this.A00).A04;
    }

    @Override // p000X.InterfaceC56108Rw8, p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        return this.A00.read(bArr, i, i2);
    }

    @Override // p000X.InterfaceC56108Rw8
    public void readFully(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        this.A00.readFully(bArr, i, i2);
    }
}

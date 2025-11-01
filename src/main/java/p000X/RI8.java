package p000X;

/* loaded from: classes10.dex */
public final class RI8 implements InterfaceC56108Rw8 {
    public long A00;
    public InterfaceC56108Rw8 A01;

    @Override // p000X.InterfaceC56108Rw8
    public void A81(int i) {
        this.A01.A81(i);
    }

    @Override // p000X.InterfaceC56108Rw8
    public long B55() {
        return this.A01.B55() - this.A00;
    }

    @Override // p000X.InterfaceC56108Rw8
    public long B6d() {
        return this.A01.B6d() - this.A00;
    }

    @Override // p000X.InterfaceC56108Rw8
    public int Cgo(byte[] bArr, int i, int i2) {
        return this.A01.Cgo(bArr, i, i2);
    }

    @Override // p000X.InterfaceC56108Rw8
    public void Cgq(byte[] bArr, int i, int i2) {
        this.A01.Cgq(bArr, i, i2);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean Cgr(byte[] bArr, int i, int i2, boolean z) {
        return this.A01.Cgr(bArr, 0, i2, z);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean Ckv(byte[] bArr, int i, int i2, boolean z) {
        return this.A01.Ckv(bArr, 0, i2, z);
    }

    @Override // p000X.InterfaceC56108Rw8
    public void Cs1() {
        this.A01.Cs1();
    }

    @Override // p000X.InterfaceC56108Rw8
    public int DB0(int i) {
        return this.A01.DB0(i);
    }

    @Override // p000X.InterfaceC56108Rw8
    public void DB5(int i) {
        this.A01.DB5(i);
    }

    @Override // p000X.InterfaceC56108Rw8
    public boolean DB6(int i, boolean z) {
        return this.A01.DB6(i, true);
    }

    @Override // p000X.InterfaceC56108Rw8
    public long getLength() {
        return this.A01.getLength() - this.A00;
    }

    @Override // p000X.InterfaceC56108Rw8, p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        return this.A01.read(bArr, i, i2);
    }

    @Override // p000X.InterfaceC56108Rw8
    public void readFully(byte[] bArr, int i, int i2) {
        this.A01.readFully(bArr, i, i2);
    }
}

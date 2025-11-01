package p000X;

/* loaded from: classes9.dex */
public final class O5G implements OVX {
    public static final byte[] A04 = {0};
    public int A00;
    public OVY A01;
    public byte[] A02;
    public byte[] A03;

    @Override // p000X.OVX
    public byte[] AHM(byte[] data) {
        byte[] bArr = this.A03;
        return NMl.A03(this.A02, bArr.length > 0 ? this.A01.AHJ(NMl.A00(data, bArr), this.A00) : this.A01.AHJ(data, this.A00));
    }
}

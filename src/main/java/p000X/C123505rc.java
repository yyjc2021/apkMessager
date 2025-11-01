package p000X;

/* renamed from: X.5rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123505rc extends AbstractC64232va implements InterfaceC75753dZ {
    public final long A03;
    public long A02 = Long.MIN_VALUE;
    public long A00 = Long.MIN_VALUE;
    public long A01 = Long.MIN_VALUE;

    public C123505rc(int i) {
        this.A03 = i;
    }

    @Override // p000X.AbstractC64232va
    public float A03(long j) {
        if (this.A01 == Long.MIN_VALUE) {
            this.A02 = j;
            this.A01 = j;
            this.A00 = j + (this.A03 * 1000000);
            return 0.0f;
        }
        long j2 = this.A00;
        this.A01 = j;
        if (j >= j2) {
            return 1.0f;
        }
        long j3 = this.A02;
        return (j - j3) / (j2 - j3);
    }

    @Override // p000X.InterfaceC75753dZ
    public boolean BXc() {
        return this.A01 >= this.A00;
    }
}

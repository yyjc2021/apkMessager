package p000X;

/* renamed from: X.PuC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52833PuC {
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC56102Rvs A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public long A07;

    public void A00(long j, int i, boolean z) {
        long j2 = this.A02;
        AbstractC116205dI.A06(AnonymousClass001.A1N((j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1))));
        if (this.A00 == 182 && z && this.A05) {
            this.A03.CtU(null, this.A06 ? 1 : 0, (int) (j - this.A07), i, j2);
        }
        if (this.A00 != 179) {
            this.A07 = j;
        }
    }

    public void A01(byte[] bArr, int i, int i2) {
        if (this.A04) {
            int i3 = this.A01;
            int i4 = (i + 1) - i3;
            if (i4 >= i2) {
                this.A01 = i3 + (i2 - i);
            } else {
                this.A06 = AnonymousClass001.A1O((bArr[i4] & 192) >> 6);
                this.A04 = false;
            }
        }
    }
}

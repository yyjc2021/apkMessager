package p000X;

/* loaded from: classes10.dex */
public final class QRA {
    public int A00;
    public boolean A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public final byte[] A06 = new byte[10];

    public void A00(InterfaceC56108Rw8 interfaceC56108Rw8) {
        if (this.A01) {
            return;
        }
        byte[] bArr = this.A06;
        interfaceC56108Rw8.Cgq(bArr, 0, 10);
        interfaceC56108Rw8.Cs1();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                if ((40 << ((bArr[(b & 255) == 187 ? '\t' : '\b'] >> 4) & 7)) != 0) {
                    this.A01 = true;
                }
            }
        }
    }

    public void A01(C52826Pu5 c52826Pu5, InterfaceC56102Rvs interfaceC56102Rvs) {
        if (this.A00 > 0) {
            interfaceC56102Rvs.CtU(c52826Pu5, this.A02, this.A04, this.A03, this.A05);
            this.A00 = 0;
        }
    }

    public void A02(C52826Pu5 c52826Pu5, InterfaceC56102Rvs interfaceC56102Rvs, int i, int i2, int i3, long j) {
        AbstractC116205dI.A08(AbstractC36437HSs.A1Z(this.A03, i2 + i3), "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.A01) {
            int i4 = this.A00;
            int i5 = i4 + 1;
            this.A00 = i5;
            if (i4 == 0) {
                this.A05 = j;
                this.A02 = i;
                this.A04 = 0;
            }
            this.A04 += i2;
            this.A03 = i3;
            if (i5 >= 16) {
                A01(c52826Pu5, interfaceC56102Rvs);
            }
        }
    }
}

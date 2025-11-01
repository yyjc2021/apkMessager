package p000X;

/* loaded from: classes10.dex */
public final class QR7 {
    public int A00;
    public boolean A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public final byte[] A06 = new byte[10];

    public void A00(InterfaceC56107Rw7 interfaceC56107Rw7) {
        if (this.A01) {
            return;
        }
        byte[] bArr = this.A06;
        interfaceC56107Rw7.Cgq(bArr, 0, 10);
        ((C6OG) interfaceC56107Rw7).A01 = 0;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                if ((40 << ((bArr[(b & 255) == 187 ? '\t' : '\b'] >> 4) & 7)) != 0) {
                    this.A01 = true;
                }
            }
        }
    }

    public void A01(C133386Oo c133386Oo, InterfaceC55965RtN interfaceC55965RtN) {
        if (this.A00 > 0) {
            interfaceC55965RtN.CtS(c133386Oo, this.A02, this.A04, this.A03, this.A05);
            this.A00 = 0;
        }
    }

    public void A02(C133386Oo c133386Oo, InterfaceC55965RtN interfaceC55965RtN, int i, int i2, int i3, long j) {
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
                A01(c133386Oo, interfaceC55965RtN);
            }
        }
    }
}

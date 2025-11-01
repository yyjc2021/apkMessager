package p000X;

import org.tukaani.p133xz.lzma.LZMAEncoder;
import org.tukaani.p133xz.p134lz.LZEncoder;

/* renamed from: X.0Rq */
/* loaded from: classes.dex */
public final class C10830Rq {
    public final short[] A00 = new short[768];
    public final /* synthetic */ C10820Rp A01;
    public final /* synthetic */ C10820Rp A02;

    public C10830Rq(C10820Rp c10820Rp) {
        this.A02 = c10820Rp;
        this.A01 = c10820Rp;
    }

    public void A00() {
        C10820Rp c10820Rp = this.A02;
        C10820Rp c10820Rp2 = C10820Rp.$redex_init_class;
        LZMAEncoder lZMAEncoder = c10820Rp.A04;
        LZEncoder lZEncoder = lZMAEncoder.A07;
        int i = lZMAEncoder.A03;
        byte[] bArr = lZEncoder.A08;
        int i2 = lZEncoder.A02;
        int i3 = 256;
        int i4 = (bArr[i2 - i] & 255) | 256;
        C10720Rc c10720Rc = ((AbstractC10880Rw) lZMAEncoder).A01;
        if (c10720Rc.A00 < 7) {
            do {
                lZMAEncoder.A0B.A03(this.A00, i4 >>> 8, (i4 >>> 7) & 1);
                i4 <<= 1;
            } while (i4 < 65536);
        } else {
            int i5 = bArr[i2 - ((((AbstractC10880Rw) lZMAEncoder).A02[0] + 1) + i)] & 255;
            do {
                i5 <<= 1;
                lZMAEncoder.A0B.A03(this.A00, (i5 & i3) + i3 + (i4 >>> 8), (i4 >>> 7) & 1);
                i4 <<= 1;
                i3 &= (i5 ^ i4) ^ (-1);
            } while (i4 < 65536);
        }
        c10720Rc.A00();
    }
}

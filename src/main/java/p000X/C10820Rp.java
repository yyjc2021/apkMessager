package p000X;

import org.tukaani.p133xz.lzma.LZMAEncoder;
import org.tukaani.p133xz.rangecoder.RangeEncoder;

/* renamed from: X.0Rp */
/* loaded from: classes.dex */
public final class C10820Rp {
    public static final C10820Rp $redex_init_class = null;
    public C10830Rq[] A00;
    public final int A01;
    public final int A02 = (1 << 0) - 1;
    public final /* synthetic */ AbstractC10880Rw A03;
    public final /* synthetic */ LZMAEncoder A04;

    public C10820Rp(LZMAEncoder lZMAEncoder, int i) {
        this.A04 = lZMAEncoder;
        this.A03 = lZMAEncoder;
        this.A01 = i;
        int i2 = 1 << i;
        C10830Rq[] c10830RqArr = new C10830Rq[i2];
        this.A00 = c10830RqArr;
        for (int i3 = 0; i3 < i2; i3++) {
            c10830RqArr[i3] = new C10830Rq(this);
        }
    }

    static {
        if (LZMAEncoder.A0F == null) {
            try {
                LZMAEncoder.A0F = Class.forName("org.tukaani.xz.lzma.LZMAEncoder");
            } catch (ClassNotFoundException e) {
                throw AnonymousClass002.A0A(e);
            }
        }
    }

    public int A00(C10720Rc c10720Rc, int i, int i2, int i3, int i4) {
        int iA04;
        LZMAEncoder lZMAEncoder = this.A04;
        short[][] sArr = ((AbstractC10880Rw) lZMAEncoder).A0A;
        int i5 = c10720Rc.A00;
        short s = sArr[i5][((AbstractC10880Rw) lZMAEncoder).A00 & i4];
        int[] iArr = RangeEncoder.A06;
        int i6 = iArr[s >>> 4];
        int i7 = this.A01;
        int i8 = (i3 >> (8 - i7)) + ((i4 & this.A02) << i7);
        boolean z = i5 < 7;
        C10830Rq[] c10830RqArr = this.A00;
        if (z) {
            C10830Rq c10830Rq = c10830RqArr[i8];
            int i9 = i | 256;
            iA04 = 0;
            do {
                iA04 = AnonymousClass002.A04(iArr, c10830Rq.A00[i9 >>> 8], (-((i9 >>> 7) & 1)) & 2047, iA04);
                i9 <<= 1;
            } while (i9 < 65536);
        } else {
            C10830Rq c10830Rq2 = c10830RqArr[i8];
            int i10 = 256;
            int i11 = i | 256;
            iA04 = 0;
            do {
                i2 <<= 1;
                iA04 = AnonymousClass002.A04(iArr, c10830Rq2.A00[(i2 & i10) + i10 + (i11 >>> 8)], (-((i11 >>> 7) & 1)) & 2047, iA04);
                i11 <<= 1;
                i10 &= (i2 ^ i11) ^ (-1);
            } while (i11 < 65536);
        }
        return i6 + iA04;
    }
}

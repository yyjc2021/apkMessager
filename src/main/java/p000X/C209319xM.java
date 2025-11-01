package p000X;

import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* renamed from: X.9xM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209319xM {
    public final C207819tc A00;
    public final C206709rD A01;
    public final C207829td A02;

    public C209319xM(C207829td c207829td) {
        this.A02 = c207829td;
        C207819tc c207819tc = new C207819tc();
        this.A00 = c207819tc;
        C206709rD c206709rD = new C206709rD();
        this.A01 = c206709rD;
        c207819tc.A04 = (short) 0;
        c207819tc.A03 = (short) 0;
        c207819tc.A00 = 0;
        c207819tc.A02 = 0;
        c207819tc.A01 = 0;
        c206709rD.A00 = false;
        c206709rD.A01 = false;
    }

    public void A00() {
        C207829td c207829td = this.A02;
        c207829td.A01 = 0;
        c207829td.A04 = 0;
        c207829td.A02 = 0;
        c207829td.A03 = 0;
        c207829td.A00 = 0;
        C207819tc c207819tc = this.A00;
        c207819tc.A04 = (short) 0;
        c207819tc.A03 = (short) 0;
        c207819tc.A00 = 0;
        c207819tc.A02 = 0;
        c207819tc.A01 = 0;
        C206709rD c206709rD = this.A01;
        c206709rD.A00 = false;
        c206709rD.A01 = false;
    }

    public void A01(byte[] bArr, int i) {
        int i2;
        short s;
        if (bArr == null || i == 0) {
            return;
        }
        ShortBuffer shortBufferAsShortBuffer = ByteBuffer.wrap(bArr).asShortBuffer();
        int iMin = Math.min(i, bArr.length) / 2;
        for (int i3 = 0; i3 < iMin; i3++) {
            short s2 = shortBufferAsShortBuffer.get(i3);
            C206709rD c206709rD = this.A01;
            C207819tc c207819tc = this.A00;
            short sAbs = (short) Math.abs((int) s2);
            if (!c206709rD.A01 && s2 != 0) {
                c206709rD.A01 = true;
            }
            if (!c206709rD.A00 && sAbs > 184) {
                c206709rD.A00 = true;
            }
            short s3 = c207819tc.A03;
            if (s3 <= 32440 || ((s = c207819tc.A04) <= 32440 ? s >= -32440 || s2 >= -32440 : s2 <= 32440)) {
                int i4 = c207819tc.A00;
                if (i4 > 0) {
                    c207819tc.A02 += i4 + 1;
                    i2 = 0;
                }
                if ((c207819tc.A04 != 0 && sAbs > 2048) || (s2 == 0 && s3 > 2048)) {
                    c207819tc.A01++;
                }
                c207819tc.A04 = s2;
                c207819tc.A03 = sAbs;
            } else {
                i2 = c207819tc.A00 + 1;
            }
            c207819tc.A00 = i2;
            if (c207819tc.A04 != 0) {
            }
            c207819tc.A04 = s2;
            c207819tc.A03 = sAbs;
        }
        C207829td c207829td = this.A02;
        c207829td.A01++;
        C206709rD c206709rD2 = this.A01;
        if (!c206709rD2.A01) {
            c207829td.A04++;
        }
        if (!c206709rD2.A00) {
            c207829td.A02++;
        }
        c206709rD2.A00 = false;
        c206709rD2.A01 = false;
    }
}

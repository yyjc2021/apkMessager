package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: X.6Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132256Kd implements C6KZ {
    public long A02;
    public long A03;
    public C132246Kc A04;
    public C132246Kc A05;
    public C54032Qmd A06;
    public boolean A07;
    public C132246Kc A08;
    public C132246Kc A09;
    public ByteBuffer A0A;
    public ByteBuffer A0B;
    public ShortBuffer A0C;
    public boolean A0D;
    public float A01 = 1.0f;
    public float A00 = 1.0f;

    public C132256Kd() {
        C132246Kc c132246Kc = C132246Kc.A04;
        this.A08 = c132246Kc;
        this.A09 = c132246Kc;
        this.A04 = c132246Kc;
        this.A05 = c132246Kc;
        ByteBuffer byteBuffer = C6KZ.A00;
        this.A0A = byteBuffer;
        this.A0C = byteBuffer.asShortBuffer();
        this.A0B = byteBuffer;
    }

    @Override // p000X.C6KZ
    public C132246Kc AHR(C132246Kc c132246Kc) throws C52303PkH {
        if (c132246Kc.A02 != 2) {
            throw new C52303PkH(c132246Kc);
        }
        int i = c132246Kc.A03;
        this.A08 = c132246Kc;
        C132246Kc c132246Kc2 = new C132246Kc(i, c132246Kc.A01, 2);
        this.A09 = c132246Kc2;
        this.A07 = true;
        return c132246Kc2;
    }

    @Override // p000X.C6KZ
    public ByteBuffer B3i() {
        int i;
        C54032Qmd c54032Qmd = this.A06;
        if (c54032Qmd != null && (i = c54032Qmd.A05 * c54032Qmd.A0G * 2) > 0) {
            if (this.A0A.capacity() < i) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                this.A0A = byteBufferOrder;
                this.A0C = byteBufferOrder.asShortBuffer();
            } else {
                this.A0A.clear();
                this.A0C.clear();
            }
            ShortBuffer shortBuffer = this.A0C;
            int iRemaining = shortBuffer.remaining();
            int i2 = c54032Qmd.A0G;
            int iMin = Math.min(iRemaining / i2, c54032Qmd.A05);
            shortBuffer.put(c54032Qmd.A0B, 0, i2 * iMin);
            int i3 = c54032Qmd.A05 - iMin;
            c54032Qmd.A05 = i3;
            short[] sArr = c54032Qmd.A0B;
            System.arraycopy(sArr, iMin * i2, sArr, 0, i3 * i2);
            this.A03 += i;
            this.A0A.limit(i);
            this.A0B = this.A0A;
        }
        ByteBuffer byteBuffer = this.A0B;
        this.A0B = C6KZ.A00;
        return byteBuffer;
    }

    @Override // p000X.C6KZ
    public boolean BV1() {
        int i = this.A09.A03;
        if (i != -1) {
            return Math.abs(this.A01 - 1.0f) >= 1.0E-4f || Math.abs(this.A00 - 1.0f) >= 1.0E-4f || i != this.A08.A03;
        }
        return false;
    }

    @Override // p000X.C6KZ
    public boolean BX2() {
        if (!this.A0D) {
            return false;
        }
        C54032Qmd c54032Qmd = this.A06;
        return c54032Qmd == null || (c54032Qmd.A05 * c54032Qmd.A0G) * 2 == 0;
    }

    @Override // p000X.C6KZ
    public void CkR() {
        C54032Qmd c54032Qmd = this.A06;
        if (c54032Qmd != null) {
            int i = c54032Qmd.A00;
            float f = c54032Qmd.A0F;
            float f2 = c54032Qmd.A0D;
            int i2 = c54032Qmd.A05 + ((int) ((((i / (f / f2)) + c54032Qmd.A06) / (c54032Qmd.A0E * f2)) + 0.5f));
            short[] sArr = c54032Qmd.A0A;
            int i3 = c54032Qmd.A0J * 2;
            short[] sArrA04 = C54032Qmd.A04(c54032Qmd, sArr, i, i3 + i);
            c54032Qmd.A0A = sArrA04;
            int i4 = 0;
            while (true) {
                int i5 = c54032Qmd.A0G;
                if (i4 >= i3 * i5) {
                    break;
                }
                sArrA04[(i5 * i) + i4] = 0;
                i4++;
            }
            c54032Qmd.A00 += i3;
            C54032Qmd.A01(c54032Qmd);
            if (c54032Qmd.A05 > i2) {
                c54032Qmd.A05 = i2;
            }
            c54032Qmd.A00 = 0;
            c54032Qmd.A09 = 0;
            c54032Qmd.A06 = 0;
        }
        this.A0D = true;
    }

    @Override // p000X.C6KZ
    public void CkS(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C54032Qmd c54032Qmd = this.A06;
            AbstractC116205dI.A01(c54032Qmd);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.A02 += iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = c54032Qmd.A0G;
            int i2 = iRemaining2 / i;
            short[] sArrA04 = C54032Qmd.A04(c54032Qmd, c54032Qmd.A0A, c54032Qmd.A00, i2);
            c54032Qmd.A0A = sArrA04;
            shortBufferAsShortBuffer.get(sArrA04, c54032Qmd.A00 * i, ((i * i2) * 2) / 2);
            c54032Qmd.A00 += i2;
            C54032Qmd.A01(c54032Qmd);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // p000X.C6KZ
    public void flush() {
        if (BV1()) {
            C132246Kc c132246Kc = this.A08;
            this.A04 = c132246Kc;
            C132246Kc c132246Kc2 = this.A09;
            this.A05 = c132246Kc2;
            if (this.A07) {
                this.A06 = new C54032Qmd(this.A01, this.A00, c132246Kc.A03, c132246Kc.A01, c132246Kc2.A03);
            } else {
                C54032Qmd c54032Qmd = this.A06;
                if (c54032Qmd != null) {
                    c54032Qmd.A00 = 0;
                    c54032Qmd.A05 = 0;
                    c54032Qmd.A06 = 0;
                    c54032Qmd.A04 = 0;
                    c54032Qmd.A03 = 0;
                    c54032Qmd.A09 = 0;
                    c54032Qmd.A08 = 0;
                    c54032Qmd.A07 = 0;
                    c54032Qmd.A02 = 0;
                    c54032Qmd.A01 = 0;
                }
            }
        }
        this.A0B = C6KZ.A00;
        this.A02 = 0L;
        this.A03 = 0L;
        this.A0D = false;
    }

    @Override // p000X.C6KZ
    public void reset() {
        this.A01 = 1.0f;
        this.A00 = 1.0f;
        C132246Kc c132246Kc = C132246Kc.A04;
        this.A08 = c132246Kc;
        this.A09 = c132246Kc;
        this.A04 = c132246Kc;
        this.A05 = c132246Kc;
        ByteBuffer byteBuffer = C6KZ.A00;
        this.A0A = byteBuffer;
        this.A0C = byteBuffer.asShortBuffer();
        this.A0B = byteBuffer;
        this.A07 = false;
        this.A06 = null;
        this.A02 = 0L;
        this.A03 = 0L;
        this.A0D = false;
    }
}

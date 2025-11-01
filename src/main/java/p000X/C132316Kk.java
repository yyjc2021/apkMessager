package p000X;

import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* renamed from: X.6Kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132316Kk extends AbstractC51003OiN {
    public int A00;
    public int A01;
    public long A02;
    public int A03;
    public int A04;
    public boolean A05;
    public byte[] A06 = Util.A07;

    @Override // p000X.AbstractC51003OiN
    public C132246Kc A03(C132246Kc c132246Kc) throws C52303PkH {
        if (c132246Kc.A02 != 2) {
            throw new C52303PkH(c132246Kc);
        }
        this.A05 = true;
        return (this.A01 == 0 && this.A00 == 0) ? C132246Kc.A04 : c132246Kc;
    }

    @Override // p000X.AbstractC51003OiN
    public void A04() {
        if (this.A05) {
            this.A05 = false;
            int i = this.A00;
            int i2 = super.A00.A00;
            this.A06 = new byte[i * i2];
            this.A04 = this.A01 * i2;
        }
        this.A03 = 0;
    }

    @Override // p000X.AbstractC51003OiN
    public void A05() {
        if (this.A05) {
            if (this.A03 > 0) {
                this.A02 += r1 / super.A00.A00;
            }
            this.A03 = 0;
        }
    }

    @Override // p000X.AbstractC51003OiN
    public void A06() {
        this.A06 = Util.A07;
    }

    @Override // p000X.AbstractC51003OiN, p000X.C6KZ
    public ByteBuffer B3i() {
        int i;
        if (super.BX2() && (i = this.A03) > 0) {
            ByteBuffer byteBufferA02 = A02(i);
            byteBufferA02.put(this.A06, 0, this.A03);
            byteBufferA02.flip();
            this.A03 = 0;
        }
        ByteBuffer byteBuffer = super.A01;
        super.A01 = C6KZ.A00;
        return byteBuffer;
    }

    @Override // p000X.AbstractC51003OiN, p000X.C6KZ
    public boolean BX2() {
        return super.BX2() && this.A03 == 0;
    }

    @Override // p000X.C6KZ
    public void CkS(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i != 0) {
            int i2 = this.A04;
            int iMin = Math.min(i, i2);
            this.A02 += iMin / super.A00.A00;
            this.A04 = i2 - iMin;
            byteBuffer.position(iPosition + iMin);
            if (this.A04 <= 0) {
                int i3 = i - iMin;
                int length = (this.A03 + i3) - this.A06.length;
                ByteBuffer byteBufferA02 = A02(length);
                int iMax = Math.max(0, Math.min(length, this.A03));
                byteBufferA02.put(this.A06, 0, iMax);
                int iMax2 = Math.max(0, Math.min(length - iMax, i3));
                byteBuffer.limit(byteBuffer.position() + iMax2);
                byteBufferA02.put(byteBuffer);
                byteBuffer.limit(iLimit);
                int i4 = i3 - iMax2;
                int i5 = this.A03 - iMax;
                this.A03 = i5;
                byte[] bArr = this.A06;
                System.arraycopy(bArr, iMax, bArr, 0, i5);
                byteBuffer.get(this.A06, this.A03, i4);
                this.A03 += i4;
                byteBufferA02.flip();
            }
        }
    }
}

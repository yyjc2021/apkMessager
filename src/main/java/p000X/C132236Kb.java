package p000X;

import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* renamed from: X.6Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132236Kb extends AbstractC51003OiN {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public boolean A05;
    public boolean A06;
    public byte[] A07;
    public byte[] A08;

    public C132236Kb() {
        byte[] bArr = Util.A07;
        this.A07 = bArr;
        this.A08 = bArr;
    }

    private void A00(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int iRemaining = byteBuffer.remaining();
        int i2 = this.A02;
        int iMin = Math.min(iRemaining, i2);
        int i3 = i2 - iMin;
        System.arraycopy(bArr, i - i3, this.A08, 0, i3);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.A08, i3, iMin);
    }

    private void A01(byte[] bArr, int i) {
        ByteBuffer byteBufferA02 = A02(i);
        byteBufferA02.put(bArr, 0, i);
        byteBufferA02.flip();
        if (i > 0) {
            this.A06 = true;
        }
    }

    @Override // p000X.AbstractC51003OiN
    public C132246Kc A03(C132246Kc c132246Kc) throws C52303PkH {
        if (c132246Kc.A02 == 2) {
            return this.A05 ? c132246Kc : C132246Kc.A04;
        }
        throw new C52303PkH(c132246Kc);
    }

    @Override // p000X.AbstractC51003OiN
    public void A04() {
        if (this.A05) {
            C132246Kc c132246Kc = super.A00;
            int i = c132246Kc.A00;
            this.A00 = i;
            long j = c132246Kc.A03;
            int i2 = ((int) ((150000 * j) / 1000000)) * i;
            if (this.A07.length != i2) {
                this.A07 = new byte[i2];
            }
            int i3 = ((int) ((20000 * j) / 1000000)) * i;
            this.A02 = i3;
            if (this.A08.length != i3) {
                this.A08 = new byte[i3];
            }
        }
        this.A03 = 0;
        this.A04 = 0L;
        this.A01 = 0;
        this.A06 = false;
    }

    @Override // p000X.AbstractC51003OiN
    public void A05() {
        int i = this.A01;
        if (i > 0) {
            A01(this.A07, i);
        }
        if (this.A06) {
            return;
        }
        this.A04 += this.A02 / this.A00;
    }

    @Override // p000X.AbstractC51003OiN
    public void A06() {
        this.A05 = false;
        this.A02 = 0;
        byte[] bArr = Util.A07;
        this.A07 = bArr;
        this.A08 = bArr;
    }

    @Override // p000X.AbstractC51003OiN, p000X.C6KZ
    public boolean BV1() {
        return this.A05;
    }

    @Override // p000X.C6KZ
    public void CkS(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        int i;
        int iLimit2;
        int iLimit3;
        long j;
        int i2;
        while (byteBuffer.hasRemaining() && !super.A01.hasRemaining()) {
            int i3 = this.A03;
            if (i3 != 0) {
                iLimit = byteBuffer.limit();
                int iPosition2 = byteBuffer.position();
                if (i3 != 1) {
                    while (true) {
                        if (iPosition2 >= byteBuffer.limit()) {
                            iLimit2 = byteBuffer.limit();
                            break;
                        } else {
                            if (Math.abs((int) byteBuffer.getShort(iPosition2)) > 1024) {
                                int i4 = this.A00;
                                iLimit2 = i4 * (iPosition2 / i4);
                                break;
                            }
                            iPosition2 += 2;
                        }
                    }
                    byteBuffer.limit(iLimit2);
                    this.A04 += byteBuffer.remaining() / this.A00;
                    A00(byteBuffer, this.A08, this.A02);
                    if (iLimit2 < iLimit) {
                        A01(this.A08, this.A02);
                        i = 0;
                        this.A03 = i;
                    }
                } else {
                    while (true) {
                        if (iPosition2 >= byteBuffer.limit()) {
                            iLimit3 = byteBuffer.limit();
                            break;
                        } else {
                            if (Math.abs((int) byteBuffer.getShort(iPosition2)) > 1024) {
                                int i5 = this.A00;
                                iLimit3 = i5 * (iPosition2 / i5);
                                break;
                            }
                            iPosition2 += 2;
                        }
                    }
                    int iPosition3 = iLimit3 - byteBuffer.position();
                    byte[] bArr = this.A07;
                    int length = bArr.length;
                    int i6 = this.A01;
                    int i7 = length - i6;
                    if (iLimit3 >= iLimit || iPosition3 >= i7) {
                        int iMin = Math.min(iPosition3, i7);
                        byteBuffer.limit(byteBuffer.position() + iMin);
                        byteBuffer.get(this.A07, this.A01, iMin);
                        int i8 = this.A01 + iMin;
                        this.A01 = i8;
                        byte[] bArr2 = this.A07;
                        if (i8 == bArr2.length) {
                            i = 2;
                            if (this.A06) {
                                A01(bArr2, this.A02);
                                j = this.A04;
                                i8 = this.A01;
                                i2 = this.A02 * 2;
                            } else {
                                j = this.A04;
                                i2 = this.A02;
                            }
                            this.A04 = j + ((i8 - i2) / this.A00);
                            A00(byteBuffer, this.A07, i8);
                            this.A01 = 0;
                            this.A03 = i;
                        }
                    } else {
                        A01(bArr, i6);
                        this.A01 = 0;
                        this.A03 = 0;
                    }
                }
                byteBuffer.limit(iLimit);
            } else {
                iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.A07.length));
                int iLimit4 = byteBuffer.limit();
                while (true) {
                    iLimit4 -= 2;
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else if (Math.abs((int) byteBuffer.getShort(iLimit4)) > 1024) {
                        int i9 = this.A00;
                        iPosition = ((iLimit4 / i9) * i9) + i9;
                        break;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    i = 1;
                    this.A03 = i;
                    byteBuffer.limit(iLimit);
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    ByteBuffer byteBufferA02 = A02(iRemaining);
                    byteBufferA02.put(byteBuffer);
                    byteBufferA02.flip();
                    if (iRemaining > 0) {
                        this.A06 = true;
                    }
                    byteBuffer.limit(iLimit);
                }
            }
        }
    }
}

package p000X;

import android.media.MediaCodec;
import com.facebook.media.attachment.Kaleidoscope;
import java.nio.ByteBuffer;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.QkJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53981QkJ {
    public int A00;
    public long A01;
    public C6OJ A02;
    public C52619PqQ A03;
    public C52619PqQ A04;
    public C52619PqQ A05;
    public C52620PqR A06;

    public static int A00(C53981QkJ c53981QkJ, int i) {
        C52412Pmt c52412Pmt;
        C52619PqQ c52619PqQ = c53981QkJ.A05;
        C52619PqQ c52619PqQ2 = c52619PqQ;
        if (c52619PqQ.A03 == null) {
            C52620PqR c52620PqR = c53981QkJ.A06;
            synchronized (c52620PqR) {
                int i2 = c52620PqR.A00 + 1;
                c52620PqR.A00 = i2;
                int i3 = c52620PqR.A01;
                if (i3 > 0) {
                    C52412Pmt[] c52412PmtArr = c52620PqR.A03;
                    int i4 = i3 - 1;
                    c52620PqR.A01 = i4;
                    c52412Pmt = c52412PmtArr[i4];
                    AbstractC116205dI.A01(c52412Pmt);
                    c52620PqR.A03[c52620PqR.A01] = null;
                } else {
                    byte[] bArr = new byte[c52620PqR.A02];
                    c52412Pmt = new C52412Pmt();
                    c52412Pmt.A00 = bArr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C52412Pmt[] c52412PmtArr2 = c52620PqR.A03;
                    int length = c52412PmtArr2.length;
                    if (i2 > length) {
                        c52620PqR.A03 = (C52412Pmt[]) Arrays.copyOf(c52412PmtArr2, length * 2);
                    }
                }
            }
            c52619PqQ2 = c53981QkJ.A05;
            long j = c52619PqQ2.A00;
            int i5 = c53981QkJ.A00;
            C52619PqQ c52619PqQ3 = new C52619PqQ();
            AbstractC116205dI.A06(AnonymousClass001.A1T(c52619PqQ3.A03));
            c52619PqQ3.A01 = j;
            c52619PqQ3.A00 = j + i5;
            c52619PqQ.A03 = c52412Pmt;
            c52619PqQ.A02 = c52619PqQ3;
        }
        return Math.min(i, (int) (c52619PqQ2.A00 - c53981QkJ.A01));
    }

    public static C52619PqQ A01(C6OJ c6oj, C53865Qhc c53865Qhc, C52619PqQ c52619PqQ, QJB qjb) {
        ByteBuffer byteBuffer;
        long j;
        int iA0G;
        if ((c53865Qhc.A00 & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) == 1073741824) {
            long j2 = qjb.A01;
            c6oj.A0V(1);
            C52619PqQ c52619PqQA03 = A03(c52619PqQ, c6oj.A02, 1, j2);
            long j3 = j2 + 1;
            byte b = c6oj.A02[0];
            boolean zA1N = AnonymousClass001.A1N(b & 128);
            int i = b & 127;
            QKO qko = c53865Qhc.A02;
            byte[] bArr = qko.A00;
            if (bArr == null) {
                qko.A00 = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c52619PqQ = A03(c52619PqQA03, qko.A00, i, j3);
            long j4 = j3 + i;
            if (zA1N) {
                c6oj.A0V(2);
                c52619PqQ = A03(c52619PqQ, c6oj.A02, 2, j4);
                j4 += 2;
                iA0G = c6oj.A0G();
            } else {
                iA0G = 1;
            }
            int[] iArr = qko.A02;
            if (iArr == null || iArr.length < iA0G) {
                iArr = new int[iA0G];
            }
            int[] iArr2 = qko.A03;
            if (iArr2 == null || iArr2.length < iA0G) {
                iArr2 = new int[iA0G];
            }
            if (zA1N) {
                int i2 = iA0G * 6;
                c6oj.A0V(i2);
                c52619PqQ = A03(c52619PqQ, c6oj.A02, i2, j4);
                j4 += i2;
                c6oj.A0X(0);
                for (int i3 = 0; i3 < iA0G; i3++) {
                    iArr[i3] = c6oj.A0G();
                    iArr2[i3] = c6oj.A0E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = qjb.A00 - ((int) (j4 - qjb.A01));
            }
            C52826Pu5 c52826Pu5 = qjb.A02;
            byte[] bArr2 = c52826Pu5.A03;
            byte[] bArr3 = qko.A00;
            int i4 = c52826Pu5.A01;
            int i5 = c52826Pu5.A02;
            int i6 = c52826Pu5.A00;
            qko.A02 = iArr;
            qko.A03 = iArr2;
            qko.A01 = bArr2;
            qko.A00 = bArr3;
            MediaCodec.CryptoInfo cryptoInfo = qko.A04;
            cryptoInfo.numSubSamples = iA0G;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i4;
            C52494PoL c52494PoL = qko.A05;
            AbstractC116205dI.A01(c52494PoL);
            MediaCodec.CryptoInfo.Pattern pattern = c52494PoL.A00;
            pattern.set(i5, i6);
            c52494PoL.A01.setPattern(pattern);
            long j5 = qjb.A01;
            int i7 = (int) (j4 - j5);
            qjb.A01 = j5 + i7;
            qjb.A00 -= i7;
        }
        if ((c53865Qhc.A00 & 268435456) != 268435456) {
            int iPosition = qjb.A00;
            byteBuffer = c53865Qhc.A03;
            if (byteBuffer != null) {
                int iCapacity = byteBuffer.capacity();
                iPosition += byteBuffer.position();
                if (iCapacity >= iPosition) {
                    c53865Qhc.A03 = byteBuffer;
                    j = qjb.A01;
                    return A02(c52619PqQ, byteBuffer, qjb.A00, j);
                }
            }
            C53865Qhc.A00(c53865Qhc, iPosition);
            throw C0RU.createAndThrow();
        }
        c6oj.A0V(4);
        C52619PqQ c52619PqQA032 = A03(c52619PqQ, c6oj.A02, 4, qjb.A01);
        int iA0E = c6oj.A0E();
        qjb.A01 += 4;
        qjb.A00 -= 4;
        ByteBuffer byteBuffer2 = c53865Qhc.A03;
        if (byteBuffer2 == null) {
            C53865Qhc.A00(c53865Qhc, iA0E);
        } else {
            int iCapacity2 = byteBuffer2.capacity();
            int iPosition2 = byteBuffer2.position() + iA0E;
            if (iCapacity2 >= iPosition2) {
                c53865Qhc.A03 = byteBuffer2;
                c52619PqQ = A02(c52619PqQA032, byteBuffer2, iA0E, qjb.A01);
                qjb.A01 += iA0E;
                int i8 = qjb.A00 - iA0E;
                qjb.A00 = i8;
                ByteBuffer byteBuffer3 = c53865Qhc.A04;
                if (byteBuffer3 == null || byteBuffer3.capacity() < i8) {
                    c53865Qhc.A04 = ByteBuffer.allocate(i8);
                } else {
                    c53865Qhc.A04.clear();
                }
                j = qjb.A01;
                byteBuffer = c53865Qhc.A04;
                return A02(c52619PqQ, byteBuffer, qjb.A00, j);
            }
            C53865Qhc.A00(c53865Qhc, iPosition2);
        }
        throw C0RU.createAndThrow();
    }

    public static C52619PqQ A02(C52619PqQ c52619PqQ, ByteBuffer byteBuffer, int i, long j) {
        while (j >= c52619PqQ.A00) {
            c52619PqQ = c52619PqQ.A02;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (c52619PqQ.A00 - j));
            byteBuffer.put(c52619PqQ.A03.A00, (int) (j - c52619PqQ.A01), iMin);
            i -= iMin;
            j += iMin;
            if (j == c52619PqQ.A00) {
                c52619PqQ = c52619PqQ.A02;
            }
        }
        return c52619PqQ;
    }

    public static C52619PqQ A03(C52619PqQ c52619PqQ, byte[] bArr, int i, long j) {
        while (j >= c52619PqQ.A00) {
            c52619PqQ = c52619PqQ.A02;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (c52619PqQ.A00 - j));
            System.arraycopy(c52619PqQ.A03.A00, (int) (j - c52619PqQ.A01), bArr, i - i2, iMin);
            i2 -= iMin;
            j += iMin;
            if (j == c52619PqQ.A00) {
                c52619PqQ = c52619PqQ.A02;
            }
        }
        return c52619PqQ;
    }

    public void A04(long j) {
        C52619PqQ c52619PqQ;
        if (j == -1) {
            return;
        }
        while (true) {
            c52619PqQ = this.A03;
            if (j < c52619PqQ.A00) {
                break;
            }
            C52620PqR c52620PqR = this.A06;
            C52412Pmt c52412Pmt = c52619PqQ.A03;
            synchronized (c52620PqR) {
                C52412Pmt[] c52412PmtArr = c52620PqR.A03;
                int i = c52620PqR.A01;
                c52620PqR.A01 = i + 1;
                c52412PmtArr[i] = c52412Pmt;
                c52620PqR.A00--;
                c52620PqR.notifyAll();
            }
            C52619PqQ c52619PqQ2 = this.A03;
            c52619PqQ2.A03 = null;
            C52619PqQ c52619PqQ3 = c52619PqQ2.A02;
            c52619PqQ2.A02 = null;
            this.A03 = c52619PqQ3;
        }
        if (this.A04.A01 < c52619PqQ.A01) {
            this.A04 = c52619PqQ;
        }
    }
}

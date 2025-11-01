package p000X;

import android.media.MediaCodec;
import com.facebook.media.attachment.Kaleidoscope;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: X.6Ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133356Ol {
    public long A00;
    public C133366Om A01;
    public C133366Om A02;
    public C133366Om A03;
    public final C6OJ A04 = new C6OJ(32);
    public final InterfaceC163387kN A05;

    public C133356Ol(InterfaceC163387kN interfaceC163387kN) {
        this.A05 = interfaceC163387kN;
        C133366Om c133366Om = new C133366Om(0L);
        this.A01 = c133366Om;
        this.A02 = c133366Om;
        this.A03 = c133366Om;
    }

    public static int A00(C133356Ol c133356Ol, int i) {
        C6L6 c6l6;
        C133366Om c133366Om = c133356Ol.A03;
        C133366Om c133366Om2 = c133366Om;
        if (c133366Om.A03 == null) {
            C6L5 c6l5 = (C6L5) c133356Ol.A05;
            synchronized (c6l5) {
                int i2 = c6l5.A00 + 1;
                c6l5.A00 = i2;
                int i3 = c6l5.A01;
                if (i3 > 0) {
                    C6L6[] c6l6Arr = c6l5.A02;
                    int i4 = i3 - 1;
                    c6l5.A01 = i4;
                    c6l6 = c6l6Arr[i4];
                    AbstractC116205dI.A01(c6l6);
                    c6l5.A02[c6l5.A01] = null;
                } else {
                    c6l6 = new C6L6(new byte[65536]);
                    C6L6[] c6l6Arr2 = c6l5.A02;
                    int length = c6l6Arr2.length;
                    if (i2 > length) {
                        c6l5.A02 = (C6L6[]) Arrays.copyOf(c6l6Arr2, length * 2);
                    }
                }
            }
            c133366Om2 = c133356Ol.A03;
            C133366Om c133366Om3 = new C133366Om(c133366Om2.A00);
            c133366Om.A03 = c6l6;
            c133366Om.A02 = c133366Om3;
        }
        return Math.min(i, (int) (c133366Om2.A00 - c133356Ol.A00));
    }

    public static C133366Om A01(C6OJ c6oj, C6KI c6ki, C133366Om c133366Om, C133376On c133376On) {
        long j;
        ByteBuffer byteBuffer;
        int iA0G;
        if (c6ki.A00(Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING)) {
            long j2 = c133376On.A01;
            c6oj.A0V(1);
            C133366Om c133366OmA03 = A03(c133366Om, c6oj.A02, 1, j2);
            long j3 = j2 + 1;
            byte b = c6oj.A02[0];
            boolean zA1N = AnonymousClass001.A1N(b & 128);
            int i = b & 127;
            C6KJ c6kj = c6ki.A05;
            byte[] bArr = c6kj.A00;
            if (bArr == null) {
                c6kj.A00 = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c133366Om = A03(c133366OmA03, c6kj.A00, i, j3);
            long j4 = j3 + i;
            if (zA1N) {
                c6oj.A0V(2);
                c133366Om = A03(c133366Om, c6oj.A02, 2, j4);
                j4 += 2;
                iA0G = c6oj.A0G();
            } else {
                iA0G = 1;
            }
            int[] iArr = c6kj.A02;
            if (iArr == null || iArr.length < iA0G) {
                iArr = new int[iA0G];
            }
            int[] iArr2 = c6kj.A03;
            if (iArr2 == null || iArr2.length < iA0G) {
                iArr2 = new int[iA0G];
            }
            if (zA1N) {
                int i2 = iA0G * 6;
                c6oj.A0V(i2);
                c133366Om = A03(c133366Om, c6oj.A02, i2, j4);
                j4 += i2;
                c6oj.A0X(0);
                for (int i3 = 0; i3 < iA0G; i3++) {
                    iArr[i3] = c6oj.A0G();
                    iArr2[i3] = c6oj.A0E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = c133376On.A00 - ((int) (j4 - c133376On.A01));
            }
            C133386Oo c133386Oo = c133376On.A02;
            byte[] bArr2 = c133386Oo.A03;
            byte[] bArr3 = c6kj.A00;
            int i4 = c133386Oo.A01;
            int i5 = c133386Oo.A02;
            int i6 = c133386Oo.A00;
            c6kj.A02 = iArr;
            c6kj.A03 = iArr2;
            c6kj.A01 = bArr2;
            c6kj.A00 = bArr3;
            MediaCodec.CryptoInfo cryptoInfo = c6kj.A04;
            cryptoInfo.numSubSamples = iA0G;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i4;
            C6KK c6kk = c6kj.A05;
            AbstractC116205dI.A01(c6kk);
            MediaCodec.CryptoInfo.Pattern pattern = c6kk.A00;
            pattern.set(i5, i6);
            c6kk.A01.setPattern(pattern);
            long j5 = c133376On.A01;
            int i7 = (int) (j4 - j5);
            c133376On.A01 = j5 + i7;
            c133376On.A00 -= i7;
        }
        if (c6ki.A00(268435456)) {
            c6oj.A0V(4);
            C133366Om c133366OmA032 = A03(c133366Om, c6oj.A02, 4, c133376On.A01);
            int iA0E = c6oj.A0E();
            c133376On.A01 += 4;
            c133376On.A00 -= 4;
            c6ki.A03(iA0E);
            c133366Om = A02(c133366OmA032, c6ki.A01, iA0E, c133376On.A01);
            c133376On.A01 += iA0E;
            int i8 = c133376On.A00 - iA0E;
            c133376On.A00 = i8;
            ByteBuffer byteBuffer2 = c6ki.A02;
            if (byteBuffer2 == null || byteBuffer2.capacity() < i8) {
                c6ki.A02 = ByteBuffer.allocate(i8);
            } else {
                c6ki.A02.clear();
            }
            j = c133376On.A01;
            byteBuffer = c6ki.A02;
        } else {
            c6ki.A03(c133376On.A00);
            j = c133376On.A01;
            byteBuffer = c6ki.A01;
        }
        return A02(c133366Om, byteBuffer, c133376On.A00, j);
    }

    public static C133366Om A02(C133366Om c133366Om, ByteBuffer byteBuffer, int i, long j) {
        while (j >= c133366Om.A00) {
            c133366Om = c133366Om.A02;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (c133366Om.A00 - j));
            byteBuffer.put(c133366Om.A03.A00, (int) (j - c133366Om.A01), iMin);
            i -= iMin;
            j += iMin;
            if (j == c133366Om.A00) {
                c133366Om = c133366Om.A02;
            }
        }
        return c133366Om;
    }

    public static C133366Om A03(C133366Om c133366Om, byte[] bArr, int i, long j) {
        while (j >= c133366Om.A00) {
            c133366Om = c133366Om.A02;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (c133366Om.A00 - j));
            System.arraycopy(c133366Om.A03.A00, (int) (j - c133366Om.A01), bArr, i - i2, iMin);
            i2 -= iMin;
            j += iMin;
            if (j == c133366Om.A00) {
                c133366Om = c133366Om.A02;
            }
        }
        return c133366Om;
    }

    public static void A04(C133366Om c133366Om, C133356Ol c133356Ol) {
        if (c133366Om.A03 != null) {
            C133366Om c133366Om2 = c133366Om;
            C6L5 c6l5 = (C6L5) c133356Ol.A05;
            synchronized (c6l5) {
                do {
                    C6L6[] c6l6Arr = c6l5.A02;
                    int i = c6l5.A01;
                    c6l5.A01 = i + 1;
                    C6L6 c6l6 = c133366Om2.A03;
                    if (c6l6 == null) {
                        AbstractC116205dI.A01(c6l6);
                        throw C0RU.createAndThrow();
                    }
                    c6l6Arr[i] = c6l6;
                    c6l5.A00--;
                    c133366Om2 = c133366Om2.A02;
                    if (c133366Om2 == null) {
                        break;
                    }
                } while (c133366Om2.A03 != null);
                c6l5.notifyAll();
            }
            c133366Om.A03 = null;
            c133366Om.A02 = null;
        }
    }

    public void A05(long j) {
        C133366Om c133366Om;
        if (j == -1) {
            return;
        }
        while (true) {
            c133366Om = this.A01;
            if (j < c133366Om.A00) {
                break;
            }
            InterfaceC163387kN interfaceC163387kN = this.A05;
            C6L6 c6l6 = c133366Om.A03;
            C6L5 c6l5 = (C6L5) interfaceC163387kN;
            synchronized (c6l5) {
                C6L6[] c6l6Arr = c6l5.A02;
                int i = c6l5.A01;
                c6l5.A01 = i + 1;
                c6l6Arr[i] = c6l6;
                c6l5.A00--;
                c6l5.notifyAll();
            }
            C133366Om c133366Om2 = this.A01;
            c133366Om2.A03 = null;
            C133366Om c133366Om3 = c133366Om2.A02;
            c133366Om2.A02 = null;
            this.A01 = c133366Om3;
        }
        if (this.A02.A01 < c133366Om.A01) {
            this.A02 = c133366Om;
        }
    }
}

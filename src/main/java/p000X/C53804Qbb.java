package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Map;

/* renamed from: X.Qbb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53804Qbb {
    public static BigInteger A00(Map map, char[] cArr, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 400) {
            return A01(cArr, i, i2);
        }
        BigInteger bigInteger = C54030Qma.A00;
        int i4 = i2 - (((i3 + 31) >>> 5) << 4);
        return A00(map, cArr, i4, i2).add(C54087QoM.A05(A00(map, cArr, i, i4), (BigInteger) AbstractC93744aC.A0h(map, i2 - i4)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6 A[LOOP:1: B:26:0x00ae->B:28:0x00b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3 A[EDGE_INSN: B:45:0x00c3->B:29:0x00c3 BREAK  A[LOOP:1: B:26:0x00ae->B:28:0x00b6], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BigInteger A01(char[] cArr, int i, int i2) {
        boolean zA1S;
        long j;
        int i3 = i2 - i;
        BigInteger bigInteger = C54030Qma.A00;
        long j2 = ((i3 * 3402) >>> 10) + 1;
        if (j2 <= 0 || j2 >= 2147483647L) {
            throw AbstractC93754aD.A0k("numBits=", j2);
        }
        int i4 = (((int) ((j2 + 63) >>> 6)) + 1) << 1;
        int[] iArr = new int[i4];
        int iMin = i4;
        int i5 = (i3 & 7) + i;
        int i6 = 0;
        boolean zA1W = true;
        for (int i7 = i; i7 < i5; i7++) {
            char c = cArr[i7];
            zA1W &= AbstractC22357AkI.A1W((char) (c - '0'), 10);
            i6 = ((i6 * 10) + c) - 48;
        }
        if (zA1W) {
            if (i6 >= 0) {
                zA1S = true;
                if (i6 != 0) {
                }
                while (i5 < i2) {
                    int iA01 = C54045Qmw.A01(cArr[i5] | (cArr[i5 + 1] << 16) | (cArr[i5 + 2] << 32) | (cArr[i5 + 3] << 48), AbstractC50867Og2.A0K(cArr, i5));
                    zA1S &= C18O.A1S(iA01);
                    long j3 = iA01;
                    int i8 = i4;
                    while (true) {
                        i8--;
                        if (i8 < iMin) {
                            break;
                        }
                        long j4 = ((iArr[i8] & KeyPairVersion.UINT32MAX) * 100000000) + j3;
                        iArr[i8] = (int) j4;
                        j3 = j4 >>> 32;
                    }
                    if (j3 != 0) {
                        iArr[i8] = (int) j3;
                        iMin = i8;
                    }
                    i5 += 8;
                }
                if (!zA1S) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
                byte[] bArr = new byte[i4 << 2];
                IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).asIntBuffer();
                for (int i9 = 0; i9 < i4; i9++) {
                    intBufferAsIntBuffer.put(i9, iArr[i9]);
                }
                return new BigInteger(bArr);
            }
            j = i6 & KeyPairVersion.UINT32MAX;
            while (true) {
                iMin--;
                if (j != 0) {
                    break;
                }
                long j5 = (iArr[iMin] & KeyPairVersion.UINT32MAX) + j;
                iArr[iMin] = (int) j5;
                j = j5 >>> 32;
            }
            iMin = Math.min(i4, iMin + 1);
            while (i5 < i2) {
            }
            if (!zA1S) {
            }
        } else {
            i6 = -1;
        }
        zA1S = false;
        j = i6 & KeyPairVersion.UINT32MAX;
        while (true) {
            iMin--;
            if (j != 0) {
            }
            long j52 = (iArr[iMin] & KeyPairVersion.UINT32MAX) + j;
            iArr[iMin] = (int) j52;
            j = j52 >>> 32;
        }
        iMin = Math.min(i4, iMin + 1);
        while (i5 < i2) {
        }
        if (!zA1S) {
        }
    }
}

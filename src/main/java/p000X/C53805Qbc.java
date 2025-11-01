package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Map;

/* renamed from: X.Qbc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53805Qbc {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[LOOP:1: B:26:0x008d->B:28:0x0095, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2 A[EDGE_INSN: B:45:0x00a2->B:29:0x00a2 BREAK  A[LOOP:1: B:26:0x008d->B:28:0x0095], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BigInteger A00(CharSequence charSequence, int i, int i2) {
        boolean zA1S;
        long j;
        int i3;
        int i4 = i2 - i;
        BigInteger bigInteger = C54030Qma.A00;
        long j2 = ((i4 * 3402) >>> 10) + 1;
        if (j2 <= 0 || j2 >= 2147483647L) {
            throw AbstractC93754aD.A0k("numBits=", j2);
        }
        int i5 = (((int) ((j2 + 63) >>> 6)) + 1) << 1;
        int[] iArr = new int[i5];
        int iMin = i5;
        int i6 = (i4 & 7) + i;
        int i7 = 0;
        boolean zA1W = true;
        for (int i8 = i; i8 < i6; i8++) {
            char cCharAt = charSequence.charAt(i8);
            zA1W &= AbstractC22357AkI.A1W((char) (cCharAt - '0'), 10);
            i7 = ((i7 * 10) + cCharAt) - 48;
        }
        if (zA1W) {
            if (i7 >= 0) {
                zA1S = true;
                if (i7 != 0) {
                }
                while (i6 < i2) {
                    int iA02 = C54045Qmw.A02(charSequence, i6);
                    zA1S &= C18O.A1S(iA02);
                    long j3 = iA02;
                    int i9 = i5;
                    while (true) {
                        i9--;
                        if (i9 < iMin) {
                            break;
                        }
                        long j4 = ((iArr[i9] & KeyPairVersion.UINT32MAX) * 100000000) + j3;
                        iArr[i9] = (int) j4;
                        j3 = j4 >>> 32;
                    }
                    if (j3 != 0) {
                        iArr[i9] = (int) j3;
                        iMin = i9;
                    }
                    i6 += 8;
                }
                if (!zA1S) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
                byte[] bArr = new byte[i5 << 2];
                IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).asIntBuffer();
                for (int i10 = 0; i10 < i5; i10++) {
                    intBufferAsIntBuffer.put(i10, iArr[i10]);
                }
                return new BigInteger(bArr);
            }
            j = i7 & KeyPairVersion.UINT32MAX;
            i3 = i5;
            while (true) {
                i3--;
                if (j != 0) {
                    break;
                }
                long j5 = (iArr[i3] & KeyPairVersion.UINT32MAX) + j;
                iArr[i3] = (int) j5;
                j = j5 >>> 32;
            }
            iMin = Math.min(i5, i3 + 1);
            while (i6 < i2) {
            }
            if (!zA1S) {
            }
        } else {
            i7 = -1;
        }
        zA1S = false;
        j = i7 & KeyPairVersion.UINT32MAX;
        i3 = i5;
        while (true) {
            i3--;
            if (j != 0) {
            }
            long j52 = (iArr[i3] & KeyPairVersion.UINT32MAX) + j;
            iArr[i3] = (int) j52;
            j = j52 >>> 32;
        }
        iMin = Math.min(i5, i3 + 1);
        while (i6 < i2) {
        }
        if (!zA1S) {
        }
    }

    public static BigInteger A01(CharSequence charSequence, Map map, int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 400) {
            return A00(charSequence, i, i2);
        }
        BigInteger bigInteger = C54030Qma.A00;
        int i4 = i2 - (((i3 + 31) >>> 5) << 4);
        return A01(charSequence, map, i4, i2).add(C54087QoM.A05(A01(charSequence, map, i, i4), (BigInteger) AbstractC93744aC.A0h(map, i2 - i4)));
    }
}

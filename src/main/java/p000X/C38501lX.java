package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: X.1lX */
/* loaded from: classes2.dex */
public final class C38501lX {
    public static final char[] A02 = C38511lY.A02(true);
    public static final byte[] A01 = C38511lY.A01(true);
    public static final C38501lX A00 = new C38501lX();

    public static int A00(int i, int i2) {
        if (i2 < 56320 || i2 > 57343) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Broken surrogate pair: first char 0x", Integer.toHexString(i), ", second 0x", Integer.toHexString(i2), "; illegal combination"));
        }
        return ((i << 10) + i2) - 56613888;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x00f1, code lost:
    
        r5.A00 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00f7, code lost:
    
        return r5.A05();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x003f, code lost:
    
        if (r5 != null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0045, code lost:
    
        return java.util.Arrays.copyOfRange(r4, 0, r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] A01(String str) {
        int iCharAt;
        int i;
        String str2;
        StringBuilder sbA0k;
        int length = str.length();
        int iMin = Math.min(Math.max(24, length + 6 + (length >> 1)), 32000);
        byte[] bArr = new byte[iMin];
        C8R0 c8r0 = null;
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            if (i2 >= length) {
                break;
            }
            int i4 = i2 + 1;
            iCharAt = str.charAt(i2);
            while (iCharAt <= 127) {
                if (i3 >= iMin) {
                    if (c8r0 == null) {
                        c8r0 = new C8R0(bArr, i3);
                    }
                    C8R0.A00(c8r0);
                    bArr = c8r0.A01;
                    iMin = bArr.length;
                    i3 = 0;
                }
                int i5 = i3 + 1;
                bArr[i3] = (byte) iCharAt;
                if (i4 >= length) {
                    i3 = i5;
                    break loop0;
                }
                iCharAt = str.charAt(i4);
                i4++;
                i3 = i5;
            }
            if (c8r0 == null) {
                c8r0 = new C8R0(bArr, i3);
            }
            if (i3 >= iMin) {
                C8R0.A00(c8r0);
                bArr = c8r0.A01;
                iMin = bArr.length;
                i3 = 0;
            }
            if (iCharAt >= 2048) {
                if (iCharAt >= 55296 && iCharAt <= 57343) {
                    if (iCharAt <= 56319 && i4 < length) {
                        i2 = i4 + 1;
                        iCharAt = A00(iCharAt, str.charAt(i4));
                        if (iCharAt > 1114111) {
                            break;
                        }
                        int i6 = i3 + 1;
                        bArr[i3] = (byte) ((iCharAt >> 18) | 240);
                        if (i6 >= iMin) {
                            C8R0.A00(c8r0);
                            bArr = c8r0.A01;
                            iMin = bArr.length;
                            i6 = 0;
                        }
                        int i7 = i6 + 1;
                        bArr[i6] = (byte) (((iCharAt >> 12) & 63) | 128);
                        if (i7 >= iMin) {
                            C8R0.A00(c8r0);
                            bArr = c8r0.A01;
                            iMin = bArr.length;
                            i7 = 0;
                        }
                        i = i7 + 1;
                        bArr[i7] = (byte) (((iCharAt >> 6) & 63) | 128);
                        if (i < iMin) {
                            C8R0.A00(c8r0);
                            bArr = c8r0.A01;
                            iMin = bArr.length;
                            i = 0;
                        }
                        i3 = i + 1;
                        bArr[i] = (byte) ((iCharAt & 63) | 128);
                    } else {
                        break;
                    }
                } else {
                    int i8 = i3 + 1;
                    bArr[i3] = (byte) ((iCharAt >> 12) | 224);
                    if (i8 >= iMin) {
                        C8R0.A00(c8r0);
                        bArr = c8r0.A01;
                        iMin = bArr.length;
                        i8 = 0;
                    }
                    i = i8 + 1;
                    bArr[i8] = (byte) (((iCharAt >> 6) & 63) | 128);
                }
            } else {
                i = i3 + 1;
                bArr[i3] = (byte) ((iCharAt >> 6) | 192);
            }
            i2 = i4;
            if (i < iMin) {
            }
            i3 = i + 1;
            bArr[i] = (byte) ((iCharAt & 63) | 128);
        }
        if (iCharAt > 1114111) {
            sbA0k = AnonymousClass001.A0n("Illegal character point (0x");
            C18N.A1Q(sbA0k, iCharAt);
            str2 = ") to output; max is 0x10FFFF as per RFC 4627";
        } else {
            str2 = ")";
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(iCharAt <= 56319 ? "Unmatched first part of surrogate pair (0x" : "Unmatched second part of surrogate pair (0x");
            C18N.A1Q(sbA0k, iCharAt);
        }
        throw AnonymousClass001.A0L(AnonymousClass001.A0e(str2, sbA0k));
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] A02(String str) {
        int i;
        String str2;
        StringBuilder sbA0k;
        int i2;
        int length = str.length();
        byte[] bArr = new byte[Math.min(Math.max(24, length + 6 + (length >> 1)), 32000)];
        C8R0 c8r0 = null;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i3 < length) {
            int[] iArr = C38511lY.A07;
            do {
                char cCharAt = str.charAt(i3);
                if (cCharAt > '\u007f' || iArr[cCharAt] != 0) {
                    if (c8r0 == null) {
                        c8r0 = new C8R0(bArr, i4);
                    }
                    if (i4 >= bArr.length) {
                        C8R0.A00(c8r0);
                        bArr = c8r0.A01;
                        i4 = 0;
                    }
                    int i5 = i3 + 1;
                    int iCharAt = str.charAt(i3);
                    if (iCharAt <= 127) {
                        int i6 = iArr[iCharAt];
                        c8r0.A00 = i4;
                        c8r0.A02(92);
                        byte b = (byte) i6;
                        if (i6 < 0) {
                            c8r0.A02(117);
                            c8r0.A02(48);
                            c8r0.A02(48);
                            byte[] bArr2 = A01;
                            c8r0.A02(bArr2[iCharAt >> 4]);
                            b = bArr2[iCharAt & 15];
                        }
                        c8r0.A02(b);
                        i4 = c8r0.A00;
                        bArr = c8r0.A01;
                        i3 = i5;
                    } else {
                        if (iCharAt <= 2047) {
                            i = i4 + 1;
                            bArr[i4] = (byte) ((iCharAt >> 6) | 192);
                        } else {
                            if (iCharAt >= 55296 && iCharAt <= 57343) {
                                if (iCharAt <= 56319 && i5 < length) {
                                    i3 = i5 + 1;
                                    iCharAt = A00(iCharAt, str.charAt(i5));
                                    if (iCharAt <= 1114111) {
                                        int i7 = i4 + 1;
                                        bArr[i4] = (byte) ((iCharAt >> 18) | 240);
                                        if (i7 >= bArr.length) {
                                            C8R0.A00(c8r0);
                                            bArr = c8r0.A01;
                                            i7 = 0;
                                        }
                                        int i8 = i7 + 1;
                                        bArr[i7] = (byte) (((iCharAt >> 12) & 63) | 128);
                                        if (i8 >= bArr.length) {
                                            C8R0.A00(c8r0);
                                            bArr = c8r0.A01;
                                            i8 = 0;
                                        }
                                        i = i8 + 1;
                                        bArr[i8] = (byte) (((iCharAt >> 6) & 63) | 128);
                                        i2 = (iCharAt & 63) | 128;
                                        if (i >= bArr.length) {
                                            C8R0.A00(c8r0);
                                            bArr = c8r0.A01;
                                            i = 0;
                                        }
                                        i4 = i + 1;
                                        bArr[i] = (byte) i2;
                                    }
                                }
                                if (iCharAt > 1114111) {
                                    sbA0k = AnonymousClass001.A0n("Illegal character point (0x");
                                    C18N.A1Q(sbA0k, iCharAt);
                                    str2 = ") to output; max is 0x10FFFF as per RFC 4627";
                                } else {
                                    str2 = ")";
                                    sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append(iCharAt <= 56319 ? "Unmatched first part of surrogate pair (0x" : "Unmatched second part of surrogate pair (0x");
                                    C18N.A1Q(sbA0k, iCharAt);
                                }
                                throw AnonymousClass001.A0L(AnonymousClass001.A0e(str2, sbA0k));
                            }
                            int i9 = i4 + 1;
                            bArr[i4] = (byte) ((iCharAt >> 12) | 224);
                            if (i9 >= bArr.length) {
                                C8R0.A00(c8r0);
                                bArr = c8r0.A01;
                                i9 = 0;
                            }
                            i = i9 + 1;
                            bArr[i9] = (byte) (((iCharAt >> 6) & 63) | 128);
                        }
                        i2 = (iCharAt & 63) | 128;
                        i3 = i5;
                        if (i >= bArr.length) {
                        }
                        i4 = i + 1;
                        bArr[i] = (byte) i2;
                    }
                } else {
                    if (i4 >= bArr.length) {
                        if (c8r0 == null) {
                            c8r0 = new C8R0(bArr, i4);
                        }
                        C8R0.A00(c8r0);
                        bArr = c8r0.A01;
                        i4 = 0;
                    }
                    bArr[i4] = (byte) cCharAt;
                    i3++;
                    i4++;
                }
            } while (i3 < length);
        }
        if (c8r0 == null) {
            return Arrays.copyOfRange(bArr, 0, i4);
        }
        c8r0.A00 = i4;
        return c8r0.A05();
    }

    public char[] A03(String str) {
        int i;
        int length = str.length();
        char[] cArrA0G = new char[Math.min(Math.max(16, length + Math.min((length >> 3) + 6, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)), 32000)];
        int[] iArr = C38511lY.A07;
        C96504fY c96504fY = null;
        char[] cArr = null;
        int i2 = 0;
        int i3 = 0;
        loop0: while (i2 < length) {
            do {
                char cCharAt = str.charAt(i2);
                if (cCharAt >= '\u0080' || iArr[cCharAt] == 0) {
                    if (i3 >= cArrA0G.length) {
                        if (c96504fY == null) {
                            c96504fY = new C96504fY(null);
                            c96504fY.A07 = cArrA0G;
                            c96504fY.A00 = cArrA0G.length;
                            c96504fY.A02 = -1;
                        }
                        try {
                            cArrA0G = c96504fY.A0G();
                            i3 = 0;
                        } catch (IOException e) {
                            throw new IllegalStateException(e);
                        }
                    }
                    cArrA0G[i3] = cCharAt;
                    i2++;
                    i3++;
                } else {
                    if (cArr == null) {
                        cArr = new char[]{'\\', 0, '0', '0', 0, 0};
                    }
                    int i4 = i2 + 1;
                    char cCharAt2 = str.charAt(i2);
                    int i5 = iArr[cCharAt2];
                    if (i5 < 0) {
                        cArr[1] = 'u';
                        char[] cArr2 = A02;
                        cArr[4] = cArr2[cCharAt2 >> 4];
                        cArr[5] = cArr2[cCharAt2 & 15];
                        i = 6;
                    } else {
                        cArr[1] = (char) i5;
                        i = 2;
                    }
                    int i6 = i3 + i;
                    int length2 = cArrA0G.length;
                    if (i6 > length2) {
                        int i7 = length2 - i3;
                        if (i7 > 0) {
                            System.arraycopy(cArr, 0, cArrA0G, i3, i7);
                        }
                        if (c96504fY == null) {
                            c96504fY = new C96504fY(null);
                            c96504fY.A07 = cArrA0G;
                            c96504fY.A00 = length2;
                            c96504fY.A02 = -1;
                        }
                        try {
                            cArrA0G = c96504fY.A0G();
                            i6 = i - i7;
                            System.arraycopy(cArr, i7, cArrA0G, 0, i6);
                        } catch (IOException e2) {
                            throw new IllegalStateException(e2);
                        }
                    } else {
                        System.arraycopy(cArr, 0, cArrA0G, i3, i);
                    }
                    i3 = i6;
                    i2 = i4;
                }
            } while (i2 < length);
        }
        if (c96504fY == null) {
            return Arrays.copyOfRange(cArrA0G, 0, i3);
        }
        c96504fY.A00 = i3;
        try {
            return c96504fY.A0E();
        } catch (IOException e3) {
            throw new IllegalStateException(e3);
        }
    }
}

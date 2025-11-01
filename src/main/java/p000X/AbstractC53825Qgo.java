package p000X;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: X.Qgo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53825Qgo {
    public static final Charset A00 = Charset.forName("UTF-8");

    public static String A00(byte[] bArr) {
        int i;
        try {
            int length = bArr.length;
            byte[] bArr2 = AbstractC51979PQo.A00;
            int i2 = (length / 3) * 4;
            if (length % 3 > 0) {
                i2 += 4;
            }
            byte[] bArr3 = new byte[i2];
            int i3 = -1;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int i6 = i4 + 3;
                if (i6 > length) {
                    break;
                }
                int i7 = ((bArr[i4] & 255) << 16) | ((bArr[i4 + 1] & 255) << 8) | (bArr[i4 + 2] & 255);
                bArr3[i5] = bArr2[(i7 >> 18) & 63];
                bArr3[i5 + 1] = bArr2[(i7 >> 12) & 63];
                bArr3[i5 + 2] = bArr2[(i7 >> 6) & 63];
                bArr3[i5 + 3] = bArr2[i7 & 63];
                i4 = i6;
                i5 += 4;
                i3--;
                if (i3 == 0) {
                    bArr3[i5] = 10;
                    i5++;
                    i3 = 19;
                }
            }
            if (i4 != length - 1) {
                if (i4 == length - 2) {
                    int i8 = ((bArr[i4] & 255) << 10) | ((bArr[i4 + 1] & 255) << 2);
                    int i9 = i5 + 1;
                    bArr3[i5] = bArr2[(i8 >> 12) & 63];
                    int i10 = i9 + 1;
                    bArr3[i9] = bArr2[(i8 >> 6) & 63];
                    i = i10 + 1;
                    bArr3[i10] = bArr2[i8 & 63];
                }
                return new String(bArr3, "US-ASCII");
            }
            int i11 = (bArr[i4] & 255) << 4;
            int i12 = i5 + 1;
            bArr3[i5] = bArr2[(i11 >> 6) & 63];
            int i13 = i12 + 1;
            bArr3[i12] = bArr2[i11 & 63];
            i = i13 + 1;
            bArr3[i13] = 61;
            bArr3[i] = 61;
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
    
        if (r12 != 4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        if (r2 != r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00fe, code lost:
    
        r1 = new byte[r2];
        java.lang.System.arraycopy(r3, 0, r1, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0104, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] A01(String str) {
        int i;
        byte[] bytes = str.getBytes(A00);
        int length = bytes.length;
        int i2 = 0;
        int i3 = (length * 3) / 4;
        byte[] bArr = new byte[i3];
        int[] iArr = AbstractC51978PQn.A00;
        int i4 = 0;
        int iA08 = 0;
        loop0: while (true) {
            int i5 = 0;
            while (true) {
                int i6 = i2;
                if (i2 < length) {
                    if (i5 == 0) {
                        while (i6 + 4 <= length && (i4 = (iArr[bytes[i6] & 255] << 18) | (iArr[bytes[i6 + 1] & 255] << 12) | (iArr[bytes[i6 + 2] & 255] << 6) | iArr[bytes[i6 + 3] & 255]) >= 0) {
                            bArr[AbstractC50863Ofy.A08(i4, bArr, iA08 + 2, iA08)] = (byte) (i4 >> 8);
                            bArr[iA08] = (byte) (i4 >> 16);
                            iA08 += 3;
                            i6 += 4;
                        }
                        if (i6 >= length) {
                            break loop0;
                        }
                    }
                    i2 = i6 + 1;
                    i = iArr[bytes[i6] & 255];
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 != 3) {
                                    if (i5 != 4) {
                                        if (i5 == 5 && i != -1) {
                                            break loop0;
                                        }
                                    } else if (i == -2) {
                                        i5 = 5;
                                    } else if (i != -1) {
                                        break loop0;
                                    }
                                } else {
                                    if (i >= 0) {
                                        break;
                                    }
                                    if (i == -2) {
                                        bArr[iA08 + 1] = (byte) (i4 >> 2);
                                        bArr[iA08] = (byte) (i4 >> 10);
                                        iA08 += 2;
                                        i5 = 5;
                                    } else if (i != -1) {
                                        break loop0;
                                    }
                                }
                            } else if (i >= 0) {
                                i |= i4 << 6;
                            } else if (i == -2) {
                                bArr[iA08] = (byte) (i4 >> 4);
                                iA08++;
                                i5 = 4;
                            } else if (i != -1) {
                                break loop0;
                            }
                        } else if (i >= 0) {
                            i |= i4 << 6;
                        } else if (i != -1) {
                            break loop0;
                        }
                        i5++;
                        i4 = i;
                    } else if (i >= 0) {
                        i5++;
                        i4 = i;
                    } else if (i != -1) {
                        break loop0;
                    }
                } else if (i5 != 1) {
                    if (i5 == 2) {
                        bArr[iA08] = (byte) (i4 >> 4);
                        iA08++;
                    } else if (i5 == 3) {
                        int i7 = iA08 + 1;
                        iA08 = AbstractC50863Ofy.A08(i4 >> 10, bArr, iA08, i7);
                        bArr[i7] = (byte) (i4 >> 2);
                    }
                }
            }
            int i8 = i | (i4 << 6);
            bArr[AbstractC50863Ofy.A08(i8, bArr, iA08 + 2, iA08)] = (byte) (i8 >> 8);
            bArr[iA08] = (byte) (i8 >> 16);
            iA08 += 3;
            i4 = i8;
        }
        throw AnonymousClass001.A0L("bad base-64");
    }
}

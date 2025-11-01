package p000X;

import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes10.dex */
public abstract class QQO {
    public static final String A00(ByteBuffer buffer, int index, int size) throws Pd4 {
        if ((index | size | ((buffer.limit() - index) - size)) < 0) {
            throw AbstractC50866Og1.A0g("buffer limit=%d, index=%d, limit=%d", AbstractC44815L6u.A1Z(Integer.valueOf(buffer.limit()), index, size));
        }
        int i = index + size;
        char[] cArr = new char[size];
        int i2 = 0;
        while (index < i) {
            byte b = buffer.get(index);
            if (b < 0) {
                break;
            }
            index++;
            cArr[i2] = (char) b;
            i2++;
        }
        while (true) {
            int i3 = i2;
            if (index >= i) {
                return AbstractC76803hP.A0J(cArr, 0, i2);
            }
            int i4 = index + 1;
            byte b2 = buffer.get(index);
            if (b2 < 0) {
                if (b2 >= -32) {
                    if (b2 >= -16) {
                        if (i4 >= i - 2) {
                            break;
                        }
                        int i5 = i4 + 1;
                        int i6 = i5 + 1;
                        index = i6 + 1;
                        AbstractC53807Qbe.A00(cArr, b2, buffer.get(i4), buffer.get(i5), buffer.get(i6), i2);
                        i2 = i2 + 1 + 1;
                    } else {
                        if (i4 >= i - 1) {
                            break;
                        }
                        int i7 = i4 + 1;
                        index = i7 + 1;
                        i2++;
                        AbstractC53807Qbe.A01(cArr, b2, buffer.get(i4), buffer.get(i7), i3);
                    }
                } else {
                    if (i4 >= i) {
                        break;
                    }
                    index = i4 + 1;
                    i2++;
                    AbstractC53807Qbe.A02(cArr, b2, buffer.get(i4), i3);
                }
            } else {
                i2++;
                cArr[i3] = (char) b2;
                while (i4 < i) {
                    byte b3 = buffer.get(i4);
                    if (b3 < 0) {
                        break;
                    }
                    i4++;
                    cArr[i2] = (char) b3;
                    i2++;
                }
                index = i4;
            }
        }
        throw Pd4.A01("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0141  */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01(CharSequence charSequence, byte[] bArr, int i, int i2) {
        char c;
        long j;
        long j2;
        int i3;
        int i4;
        byte b;
        char cCharAt;
        int i5;
        int i6;
        int i7;
        int i8;
        char c2;
        char c3;
        char cCharAt2;
        if (this instanceof Pa9) {
            int length = charSequence.length();
            int i9 = i2 + i;
            int iA08 = 0;
            while (iA08 < length && iA08 + i < i9 && (cCharAt2 = charSequence.charAt(iA08)) < '\u0080') {
                iA08 = AbstractC50863Ofy.A08(cCharAt2, bArr, i + iA08, iA08);
            }
            if (iA08 == length) {
                return i + length;
            }
            int iA082 = i + iA08;
            while (iA08 < length) {
                char cCharAt3 = charSequence.charAt(iA08);
                if (cCharAt3 >= '\u0080') {
                    if (cCharAt3 >= '\u0800') {
                        if ((cCharAt3 >= '\ud800' && '\udfff' >= cCharAt3) || iA082 > i9 - 3) {
                            if (iA082 > i9 - 4) {
                                if ('\ud800' > cCharAt3 || cCharAt3 > '\udfff' || ((i6 = iA08 + 1) != charSequence.length() && Character.isSurrogatePair(cCharAt3, charSequence.charAt(i6)))) {
                                    throw AbstractC50865Og0.A0f(cCharAt3, iA082);
                                }
                                throw new C52321Pkc(iA08, length);
                            }
                            if (iA08 + 1 != charSequence.length()) {
                                iA08++;
                                char cCharAt4 = charSequence.charAt(iA08);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    ?? codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    int i10 = iA082 + 1;
                                    iA082 = AbstractC50863Ofy.A08((codePoint >>> 18) | 240, bArr, iA082, i10);
                                    AbstractC50863Ofy.A1D(codePoint >>> 12, bArr, i10);
                                    i7 = iA082 + 1;
                                    i8 = ((codePoint >>> 6) & 63) | 128;
                                    c2 = codePoint;
                                    iA082 = AbstractC50863Ofy.A08(i8, bArr, iA082, i7);
                                    AbstractC50863Ofy.A1D(c2, bArr, i7);
                                }
                            }
                            throw new C52321Pkc(iA08 - 1, length);
                        }
                        int i11 = iA082 + 1;
                        iA082 = AbstractC50863Ofy.A08((cCharAt3 >>> '\f') | 480, bArr, iA082, i11);
                        AbstractC50863Ofy.A1D(cCharAt3 >>> 6, bArr, i11);
                        i5 = iA082 + 1;
                        c3 = (cCharAt3 & '?') | 128;
                        bArr[iA082] = (byte) c3;
                        iA082 = i5;
                    }
                    iA08++;
                } else if (iA082 < i9) {
                    i5 = iA082 + 1;
                    c3 = cCharAt3;
                    bArr[iA082] = (byte) c3;
                    iA082 = i5;
                    iA08++;
                }
                if (iA082 <= i9 - 2) {
                    i7 = iA082 + 1;
                    i8 = (cCharAt3 >>> 6) | AppLinksTransportProvider.DATAX_OUTGOING_MTU;
                    c2 = cCharAt3;
                }
                iA082 = AbstractC50863Ofy.A08(i8, bArr, iA082, i7);
                AbstractC50863Ofy.A1D(c2, bArr, i7);
                iA08++;
            }
            return iA082;
        }
        long j3 = i;
        long j4 = i2 + j3;
        int length2 = charSequence.length();
        if (length2 > i2 || bArr.length - i2 < i) {
            throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0f("Failed writing ", " at index ", charSequence.charAt(length2 - 1), i + i2));
        }
        int i12 = 0;
        while (true) {
            c = '\u0080';
            if (i12 >= length2 || (cCharAt = charSequence.charAt(i12)) >= '\u0080') {
                break;
            }
            C51188OmG.A07(bArr, (byte) cCharAt, j3);
            i12++;
            j3 = 1 + j3;
        }
        if (i12 != length2) {
            while (i12 < length2) {
                char cCharAt5 = charSequence.charAt(i12);
                if (cCharAt5 >= c) {
                    if (cCharAt5 >= '\u0800') {
                        if ((cCharAt5 >= '\ud800' && '\udfff' >= cCharAt5) || j3 > j4 - 3) {
                            if (j3 > j4 - 4) {
                                if ('\ud800' > cCharAt5 || cCharAt5 > '\udfff' || ((i4 = i12 + 1) != length2 && Character.isSurrogatePair(cCharAt5, charSequence.charAt(i4)))) {
                                    throw new ArrayIndexOutOfBoundsException(AbstractC50863Ofy.A0u(ECK.A1E("Failed writing ", " at index ", cCharAt5), j3));
                                }
                                throw new C52321Pkc(i12, length2);
                            }
                            if (i12 + 1 != length2) {
                                i12++;
                                char cCharAt6 = charSequence.charAt(i12);
                                if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                    long j5 = j3 + 1;
                                    C51188OmG.A07(bArr, (byte) ((codePoint2 >>> 18) | 240), j3);
                                    long j6 = j5 + 1;
                                    C51188OmG.A07(bArr, (byte) (((codePoint2 >>> 12) & 63) | 128), j5);
                                    j = j6 + 1;
                                    C51188OmG.A07(bArr, (byte) (((codePoint2 >>> 6) & 63) | 128), j6);
                                    j2 = j + 1;
                                    b = (byte) ((codePoint2 & 63) | 128);
                                    C51188OmG.A07(bArr, b, j);
                                }
                            }
                            throw new C52321Pkc(i12 - 1, length2);
                        }
                        long j7 = j3 + 1;
                        C51188OmG.A07(bArr, (byte) ((cCharAt5 >>> '\f') | 480), j3);
                        j = j7 + 1;
                        C51188OmG.A07(bArr, (byte) (((cCharAt5 >>> 6) & 63) | 128), j7);
                        j2 = j + 1;
                        i3 = (cCharAt5 & '?') | 128;
                        b = (byte) i3;
                        C51188OmG.A07(bArr, b, j);
                    }
                    i12++;
                    c = '\u0080';
                    j3 = j2;
                } else if (j3 < j4) {
                    j2 = j3 + 1;
                    C51188OmG.A07(bArr, (byte) cCharAt5, j3);
                    i12++;
                    c = '\u0080';
                    j3 = j2;
                }
                if (j3 <= j4 - 2) {
                    j = j3 + 1;
                    C51188OmG.A07(bArr, (byte) ((cCharAt5 >>> 6) | AppLinksTransportProvider.DATAX_OUTGOING_MTU), j3);
                    j2 = j + 1;
                    i3 = (cCharAt5 & '?') | 128;
                }
                b = (byte) i3;
                C51188OmG.A07(bArr, b, j);
                i12++;
                c = '\u0080';
                j3 = j2;
            }
        }
        return (int) j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0198, code lost:
    
        if (r1 == 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x019b, code lost:
    
        if (r1 == 1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x019e, code lost:
    
        if (r1 != 2) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01a0, code lost:
    
        r9 = p000X.C51188OmG.A02;
        r0 = p000X.C51188OmG.A01;
        r2 = r9.A02(r17, r0 + r4);
        r1 = r9.A02(r17, r0 + (r4 + 1));
        r0 = p000X.AbstractC51203Omc.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01b4, code lost:
    
        if (r6 > (-12)) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01b6, code lost:
    
        if (r2 > (-65)) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01b8, code lost:
    
        if (r1 <= (-65)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01bc, code lost:
    
        r1 = p000X.C51188OmG.A02.A02(r17, p000X.C51188OmG.A01 + r4);
        r0 = p000X.AbstractC51203Omc.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01c9, code lost:
    
        if (r6 > (-12)) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01cb, code lost:
    
        if (r1 <= (-65)) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01ce, code lost:
    
        r0 = p000X.AbstractC51203Omc.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01e0, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0132 A[LOOP:3: B:101:0x0138->B:98:0x0132, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A02(byte[] bArr, int i, int i2) {
        char c;
        int iA02;
        int i3;
        AbstractC51184OmA abstractC51184OmA;
        long j;
        long j2;
        int i4 = i;
        if (!(this instanceof PaA)) {
            while (i4 < i2 && bArr[i4] >= 0) {
                i4++;
            }
            if (i4 < i2) {
                while (i4 < i2) {
                    int i5 = i4 + 1;
                    int i6 = bArr[i4];
                    if (i6 < 0) {
                        if (i6 >= -32) {
                            if (i6 < -16) {
                                if (i5 < i2 - 1) {
                                    int i7 = i5 + 1;
                                    char c2 = bArr[i5];
                                    if (c2 > '\uffbf') {
                                        return -1;
                                    }
                                    if (i6 == -32) {
                                        if (c2 < '\uffa0') {
                                            return -1;
                                        }
                                    } else if (i6 == -19 && c2 >= '\uffa0') {
                                        return -1;
                                    }
                                    i4 = i7 + 1;
                                    c = bArr[i7];
                                }
                            } else if (i5 < i2 - 2) {
                                int i8 = i5 + 1;
                                int i9 = bArr[i5];
                                if (i9 > -65 || AbstractC50864Ofz.A03(i6, i9) != 0) {
                                    return -1;
                                }
                                int i10 = i8 + 1;
                                if (bArr[i8] > '\uffbf') {
                                    return -1;
                                }
                                i5 = i10 + 1;
                                if (bArr[i10] > '\uffbf') {
                                    return -1;
                                }
                            }
                            QQO qqo = AbstractC51203Omc.A00;
                            iA02 = bArr[i5 - 1];
                            int i11 = i2 - i5;
                            if (i11 != 0) {
                                if (i11 == 1) {
                                    byte bA02 = bArr[i5];
                                    if (iA02 > -12 || bA02 > -65) {
                                        return -1;
                                    }
                                    i3 = bA02 << 8;
                                } else {
                                    if (i11 != 2) {
                                        throw new AssertionError();
                                    }
                                    byte bA022 = bArr[i5];
                                    byte bA023 = bArr[i5 + 1];
                                    if (iA02 > -12 || bA022 > -65 || bA023 > -65) {
                                        return -1;
                                    }
                                    iA02 ^= bA022 << 8;
                                    i3 = bA023 << 16;
                                }
                            }
                            if (iA02 > -12) {
                                return -1;
                            }
                            return iA02;
                        }
                        if (i5 >= i2) {
                            return i6;
                        }
                        if (i6 < -62) {
                            return -1;
                        }
                        i4 = i5 + 1;
                        c = bArr[i5];
                        if (c > '\uffbf') {
                            return -1;
                        }
                    }
                    i4 = i5;
                }
            }
            return 0;
        }
        int length = bArr.length;
        if ((i | i2 | (length - i2)) < 0) {
            throw AbstractC50866Og1.A0g("Array length=%d, index=%d, limit=%d", AbstractC44815L6u.A1Z(Integer.valueOf(length), i4, i2));
        }
        long j3 = i4;
        int i12 = (int) (i2 - j3);
        long j4 = j3;
        int i13 = 0;
        if (i12 >= 16) {
            int i14 = 8 - (((int) j3) & 7);
            while (true) {
                if (i13 >= i14) {
                    while (i13 + 8 <= i12) {
                        if ((C51188OmG.A02.A07(bArr, C51188OmG.A01 + j4) & (-9187201950435737472L)) != 0) {
                            break;
                        }
                        j4 += 8;
                        i13 += 8;
                    }
                    while (true) {
                        if (i13 >= i12) {
                            i13 = i12;
                            break;
                        }
                        long j5 = j4 + 1;
                        if (C51188OmG.A02.A02(bArr, C51188OmG.A01 + j4) < 0) {
                            break;
                        }
                        i13++;
                        j4 = j5;
                    }
                } else {
                    long j6 = 1 + j4;
                    if (C51188OmG.A02.A02(bArr, C51188OmG.A01 + j4) < 0) {
                        break;
                    }
                    i13++;
                    j4 = j6;
                }
            }
        }
        int i15 = i12 - i13;
        long j7 = j3 + i13;
        while (true) {
            iA02 = 0;
            while (true) {
                if (i15 > 0) {
                    long j8 = j7 + 1;
                    iA02 = C51188OmG.A02.A02(bArr, C51188OmG.A01 + j7);
                    if (iA02 < 0) {
                        j7 = j8;
                        break;
                    }
                    i15--;
                    j7 = j8;
                } else if (i15 == 0) {
                    break;
                }
            }
            int i16 = i15 - 1;
            if (iA02 >= -32) {
                if (iA02 >= -16) {
                    if (i16 < 3) {
                        break;
                    }
                    i15 = i16 - 3;
                    long j9 = j7 + 1;
                    AbstractC51184OmA abstractC51184OmA2 = C51188OmG.A02;
                    long j10 = C51188OmG.A01;
                    byte bA024 = abstractC51184OmA2.A02(bArr, j10 + j7);
                    if (bA024 > -65 || AbstractC50864Ofz.A03(iA02, bA024) != 0) {
                        return -1;
                    }
                    j7 = j9 + 1;
                    if (abstractC51184OmA2.A02(bArr, j10 + j9) > -65) {
                        return -1;
                    }
                } else {
                    if (i16 < 2) {
                        break;
                    }
                    i15 = i16 - 2;
                    long j11 = j7 + 1;
                    abstractC51184OmA = C51188OmG.A02;
                    long j12 = C51188OmG.A01;
                    byte bA025 = abstractC51184OmA.A02(bArr, j12 + j7);
                    if (bA025 > -65) {
                        return -1;
                    }
                    if (iA02 == -32) {
                        if (bA025 < -96) {
                            return -1;
                        }
                    } else if (iA02 == -19 && bA025 >= -96) {
                        return -1;
                    }
                    j = 1 + j11;
                    j2 = j12 + j11;
                    if (abstractC51184OmA.A02(bArr, j2) <= -65) {
                        return -1;
                    }
                    j7 = j;
                }
            } else {
                if (i16 == 0) {
                    return iA02;
                }
                i15 = i16 - 1;
                if (iA02 < -62) {
                    return -1;
                }
            }
            j = 1 + j7;
            abstractC51184OmA = C51188OmG.A02;
            j2 = C51188OmG.A01 + j7;
            if (abstractC51184OmA.A02(bArr, j2) <= -65) {
            }
        }
        return iA02 ^ i3;
    }

    public String A03(byte[] bytes, int index, int size) throws Pd4 {
        if (!(this instanceof Pa9)) {
            Charset charset = AbstractC53355QDl.A04;
            String strA0v = AbstractC50863Ofy.A0v(charset, bytes, index, size);
            if (!strA0v.contains("\ufffd") || Arrays.equals(strA0v.getBytes(charset), Arrays.copyOfRange(bytes, index, size + index))) {
                return strA0v;
            }
            throw Pd4.A01("Protocol message had invalid UTF-8.");
        }
        int length = bytes.length;
        if ((index | size | ((length - index) - size)) < 0) {
            throw AbstractC50866Og1.A0g("buffer length=%d, index=%d, size=%d", AbstractC44815L6u.A1Z(Integer.valueOf(length), index, size));
        }
        int i = index + size;
        char[] cArr = new char[size];
        int i2 = 0;
        while (index < i) {
            byte b = bytes[index];
            if (b < 0) {
                break;
            }
            index++;
            cArr[i2] = (char) b;
            i2++;
        }
        while (true) {
            int i3 = i2;
            if (index >= i) {
                return AbstractC76803hP.A0J(cArr, 0, i2);
            }
            int i4 = index + 1;
            byte b2 = bytes[index];
            if (b2 < 0) {
                if (b2 >= -32) {
                    if (b2 >= -16) {
                        if (i4 >= i - 2) {
                            break;
                        }
                        int i5 = i4 + 1;
                        int i6 = i5 + 1;
                        index = i6 + 1;
                        AbstractC53807Qbe.A00(cArr, b2, bytes[i4], bytes[i5], bytes[i6], i2);
                        i2 = i2 + 1 + 1;
                    } else {
                        if (i4 >= i - 1) {
                            break;
                        }
                        int i7 = i4 + 1;
                        index = i7 + 1;
                        i2++;
                        AbstractC53807Qbe.A01(cArr, b2, bytes[i4], bytes[i7], i3);
                    }
                } else {
                    if (i4 >= i) {
                        break;
                    }
                    index = i4 + 1;
                    i2++;
                    AbstractC53807Qbe.A02(cArr, b2, bytes[i4], i3);
                }
            } else {
                i2++;
                cArr[i3] = (char) b2;
                while (i4 < i) {
                    byte b3 = bytes[i4];
                    if (b3 < 0) {
                        break;
                    }
                    i4++;
                    cArr[i2] = (char) b3;
                    i2++;
                }
                index = i4;
            }
        }
        throw Pd4.A01("Protocol message had invalid UTF-8.");
    }
}

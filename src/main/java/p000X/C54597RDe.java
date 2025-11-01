package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;
import sun.misc.Unsafe;

/* renamed from: X.RDe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54597RDe implements InterfaceC55961RtH {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC55564RkX A04;
    public QTT A05;
    public int[] A06;
    public int[] A07;
    public Object[] A08;
    public static final int[] A0A = new int[0];
    public static final Unsafe A09 = C54092Qoa.A03();

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010 A[PHI: r5 r6
      0x0010: PHI (r5v1 int) = (r5v0 int), (r5v2 int) binds: [B:3:0x0006, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x0010: PHI (r6v1 int) = (r6v0 int), (r6v3 int) binds: [B:3:0x0006, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(C53485QJo c53485QJo, InterfaceC55961RtH interfaceC55961RtH, Object obj, byte[] bArr, int i, int i2) throws C52142Pcq {
        int iA06 = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iA06 = A06(c53485QJo, bArr, i3, iA06);
            i3 = c53485QJo.A00;
            if (i3 >= 0) {
                if (i3 <= i2 - iA06) {
                    int i4 = c53485QJo.A01 + 1;
                    c53485QJo.A01 = i4;
                    if (i4 >= 100) {
                        throw C52142Pcq.A00("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    int i5 = i3 + iA06;
                    interfaceC55961RtH.DOM(c53485QJo, obj, bArr, iA06, i5);
                    c53485QJo.A01--;
                    c53485QJo.A03 = obj;
                    return i5;
                }
            }
        }
        throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int A01(C53485QJo c53485QJo, InterfaceC55961RtH interfaceC55961RtH, Object obj, byte[] bArr, int i, int i2, int i3) throws C52142Pcq {
        C54597RDe c54597RDe = (C54597RDe) interfaceC55961RtH;
        int i4 = c53485QJo.A01 + 1;
        c53485QJo.A01 = i4;
        if (i4 >= 100) {
            throw C52142Pcq.A00("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iA0H = c54597RDe.A0H(c53485QJo, obj, bArr, i, i2, i3);
        c53485QJo.A01--;
        c53485QJo.A03 = obj;
        return iA0H;
    }

    public static int A02(C53485QJo c53485QJo, C53993Qkp c53993Qkp, byte[] bArr, int i, int i2, int i3) throws C52142Pcq {
        Object pmi;
        int iA04 = i2;
        if ((i >>> 3) == 0) {
            throw C52142Pcq.A00("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iA05 = A05(c53485QJo, bArr, i2);
            c53993Qkp.A02(i, Long.valueOf(c53485QJo.A02));
            return iA05;
        }
        if (i4 == 1) {
            c53993Qkp.A02(i, Long.valueOf(AbstractC50867Og2.A0I(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iA042 = A04(c53485QJo, bArr, i2);
            int i5 = c53485QJo.A00;
            if (i5 < 0) {
                throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            int length = bArr.length;
            if (i5 > length - iA042) {
                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                pmi = RKQ.A00;
            } else {
                RKQ.A00(iA042, iA042 + i5, length);
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, iA042, bArr2, 0, i5);
                pmi = new PMI(bArr2);
            }
            c53993Qkp.A02(i, pmi);
            return iA042 + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw C52142Pcq.A00("Protocol message contained an invalid tag (zero).");
            }
            c53993Qkp.A02(i, Integer.valueOf(A07(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        C53993Qkp c53993QkpA00 = C53993Qkp.A00();
        int i7 = c53485QJo.A01 + 1;
        c53485QJo.A01 = i7;
        if (i7 >= 100) {
            throw C52142Pcq.A00("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (iA04 < i3) {
            iA04 = A04(c53485QJo, bArr, iA04);
            i8 = c53485QJo.A00;
            if (i8 == i6) {
                break;
            }
            iA04 = A02(c53485QJo, c53993QkpA00, bArr, i8, iA04, i3);
        }
        c53485QJo.A01--;
        if (iA04 > i3 || i8 != i6) {
            throw C52142Pcq.A00("Failed to parse the message.");
        }
        c53993Qkp.A02(i, c53993QkpA00);
        return iA04;
    }

    public static int A03(C53485QJo c53485QJo, byte[] bArr, int i) throws C52142Pcq {
        int iA04 = A04(c53485QJo, bArr, i);
        int i2 = c53485QJo.A00;
        if (i2 < 0) {
            throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int length = bArr.length;
        if (i2 > length - iA04) {
            throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            c53485QJo.A03 = RKQ.A00;
            return iA04;
        }
        RKQ.A00(iA04, iA04 + i2, length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, iA04, bArr2, 0, i2);
        c53485QJo.A03 = new PMI(bArr2);
        return iA04 + i2;
    }

    public static int A04(C53485QJo c53485QJo, byte[] bArr, int i) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return A06(c53485QJo, bArr, b, i2);
        }
        c53485QJo.A00 = b;
        return i2;
    }

    public static int A05(C53485QJo c53485QJo, byte[] bArr, int i) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            c53485QJo.A02 = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & 127) << 7);
        int i4 = 7;
        while (b < 0) {
            b = bArr[i3];
            i4 += 7;
            j2 |= (b & 127) << i4;
            i3++;
        }
        c53485QJo.A02 = j2;
        return i3;
    }

    public static int A06(C53485QJo c53485QJo, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = bArr[i2];
        int i7 = i2 + 1;
        int i8 = i & StringTreeSet.OFFSET_BASE_ENCODING;
        if (i6 < 0) {
            int i9 = i8 | ((i6 & StringTreeSet.OFFSET_BASE_ENCODING) << 7);
            int i10 = i7 + 1;
            int i11 = bArr[i7];
            if (i11 < 0) {
                i8 = i9 | ((i11 & StringTreeSet.OFFSET_BASE_ENCODING) << 14);
                i7 = i10 + 1;
                int i12 = bArr[i10];
                i3 = i12 << 21;
                if (i12 < 0) {
                    i9 = i8 | ((i12 & StringTreeSet.OFFSET_BASE_ENCODING) << 21);
                    i10 = i7 + 1;
                    int i13 = bArr[i7];
                    i4 = i13 << 28;
                    if (i13 < 0) {
                        i5 = i9 | ((i13 & StringTreeSet.OFFSET_BASE_ENCODING) << 28);
                        while (true) {
                            i7 = i10 + 1;
                            if (bArr[i10] >= 0) {
                                break;
                            }
                            i10 = i7;
                        }
                    }
                }
                c53485QJo.A00 = i5;
                return i7;
            }
            i4 = i11 << 14;
            c53485QJo.A00 = i9 | i4;
            return i10;
        }
        i3 = i6 << 7;
        i5 = i8 | i3;
        c53485QJo.A00 = i5;
        return i7;
    }

    public static int A07(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C54597RDe A08(InterfaceC55563RkW interfaceC55563RkW, QTT qtt) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int iCharAt6;
        int i2;
        int[] iArr;
        int i3;
        char cCharAt;
        int i4;
        char cCharAt2;
        int i5;
        char cCharAt3;
        int i6;
        char cCharAt4;
        int i7;
        char cCharAt5;
        int i8;
        char cCharAt6;
        int i9;
        char cCharAt7;
        int i10;
        char cCharAt8;
        int i11;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i12;
        Field fieldA0C;
        char cCharAt9;
        Object obj;
        Field fieldA0C2;
        Object obj2;
        Field fieldA0C3;
        char cCharAt10;
        char cCharAt11;
        char cCharAt12;
        int i13;
        char cCharAt13;
        if (!(interfaceC55563RkW instanceof RDY)) {
            throw null;
        }
        RDY rdy = (RDY) interfaceC55563RkW;
        int length = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".length();
        if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0) >= '\ud800') {
            int i14 = 1;
            while (true) {
                i = i14 + 1;
                if ("\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i14) < '\ud800') {
                    break;
                }
                i14 = i;
            }
        } else {
            i = 1;
        }
        int i15 = i + 1;
        int iCharAt7 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i);
        if (iCharAt7 >= 55296) {
            int iA06 = iCharAt7 & 8191;
            int i16 = 13;
            while (true) {
                i13 = i15 + 1;
                cCharAt13 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i15);
                if (cCharAt13 < '\ud800') {
                    break;
                }
                iA06 = AbstractC50863Ofy.A06(cCharAt13, i16, iA06);
                i16 += 13;
                i15 = i13;
            }
            iCharAt7 = iA06 | (cCharAt13 << i16);
            i15 = i13;
        }
        if (iCharAt7 == 0) {
            iArr = A0A;
            iCharAt = 0;
            i2 = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt6 = 0;
        } else {
            int i17 = i15 + 1;
            iCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i15);
            if (iCharAt >= 55296) {
                int iA062 = iCharAt & 8191;
                int i18 = 13;
                while (true) {
                    i10 = i17 + 1;
                    cCharAt8 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i17);
                    if (cCharAt8 < '\ud800') {
                        break;
                    }
                    iA062 = AbstractC50863Ofy.A06(cCharAt8, i18, iA062);
                    i18 += 13;
                    i17 = i10;
                }
                iCharAt = iA062 | (cCharAt8 << i18);
                i17 = i10;
            }
            int i19 = i17 + 1;
            int iCharAt8 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i17);
            if (iCharAt8 >= 55296) {
                int iA063 = iCharAt8 & 8191;
                int i20 = 13;
                while (true) {
                    i9 = i19 + 1;
                    cCharAt7 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i19);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    iA063 = AbstractC50863Ofy.A06(cCharAt7, i20, iA063);
                    i20 += 13;
                    i19 = i9;
                }
                iCharAt8 = iA063 | (cCharAt7 << i20);
                i19 = i9;
            }
            int i21 = i19 + 1;
            iCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i19);
            if (iCharAt2 >= 55296) {
                int iA064 = iCharAt2 & 8191;
                int i22 = 13;
                while (true) {
                    i8 = i21 + 1;
                    cCharAt6 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i21);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    iA064 = AbstractC50863Ofy.A06(cCharAt6, i22, iA064);
                    i22 += 13;
                    i21 = i8;
                }
                iCharAt2 = iA064 | (cCharAt6 << i22);
                i21 = i8;
            }
            int i23 = i21 + 1;
            iCharAt3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i21);
            if (iCharAt3 >= 55296) {
                int iA065 = iCharAt3 & 8191;
                int i24 = 13;
                while (true) {
                    i7 = i23 + 1;
                    cCharAt5 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i23);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    iA065 = AbstractC50863Ofy.A06(cCharAt5, i24, iA065);
                    i24 += 13;
                    i23 = i7;
                }
                iCharAt3 = iA065 | (cCharAt5 << i24);
                i23 = i7;
            }
            int i25 = i23 + 1;
            iCharAt4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i23);
            if (iCharAt4 >= 55296) {
                int iA066 = iCharAt4 & 8191;
                int i26 = 13;
                while (true) {
                    i6 = i25 + 1;
                    cCharAt4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i25);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    iA066 = AbstractC50863Ofy.A06(cCharAt4, i26, iA066);
                    i26 += 13;
                    i25 = i6;
                }
                iCharAt4 = iA066 | (cCharAt4 << i26);
                i25 = i6;
            }
            int i27 = i25 + 1;
            iCharAt5 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i25);
            if (iCharAt5 >= 55296) {
                int iA067 = iCharAt5 & 8191;
                int i28 = 13;
                while (true) {
                    i5 = i27 + 1;
                    cCharAt3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i27);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    iA067 = AbstractC50863Ofy.A06(cCharAt3, i28, iA067);
                    i28 += 13;
                    i27 = i5;
                }
                iCharAt5 = iA067 | (cCharAt3 << i28);
                i27 = i5;
            }
            int i29 = i27 + 1;
            int iCharAt9 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i27);
            if (iCharAt9 >= 55296) {
                int iA068 = iCharAt9 & 8191;
                int i30 = 13;
                while (true) {
                    i4 = i29 + 1;
                    cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i29);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    iA068 = AbstractC50863Ofy.A06(cCharAt2, i30, iA068);
                    i30 += 13;
                    i29 = i4;
                }
                iCharAt9 = iA068 | (cCharAt2 << i30);
                i29 = i4;
            }
            i15 = i29 + 1;
            iCharAt6 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i29);
            if (iCharAt6 >= 55296) {
                int iA069 = iCharAt6 & 8191;
                int i31 = 13;
                while (true) {
                    i3 = i15 + 1;
                    cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i15);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    iA069 = AbstractC50863Ofy.A06(cCharAt, i31, iA069);
                    i31 += 13;
                    i15 = i3;
                }
                iCharAt6 = iA069 | (cCharAt << i31);
                i15 = i3;
            }
            i2 = iCharAt + iCharAt + iCharAt8;
            iArr = new int[iCharAt6 + iCharAt5 + iCharAt9];
        }
        Unsafe unsafe = A09;
        Object[] objArr = rdy.A02;
        InterfaceC55564RkX interfaceC55564RkX = rdy.A01;
        Class<?> cls = interfaceC55564RkX.getClass();
        int i32 = iCharAt6 + iCharAt5;
        int[] iArr2 = new int[iCharAt4 * 3];
        Object[] objArr2 = new Object[iCharAt4 + iCharAt4];
        int i33 = iCharAt6;
        int i34 = i32;
        int i35 = 0;
        int i36 = 0;
        while (i15 < length) {
            int i37 = i15 + 1;
            int iCharAt10 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i15);
            int i38 = i37;
            if (iCharAt10 >= 55296) {
                int iA0610 = iCharAt10 & 8191;
                int i39 = 13;
                while (true) {
                    i37++;
                    cCharAt12 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i38);
                    if (cCharAt12 < '\ud800') {
                        break;
                    }
                    iA0610 = AbstractC50863Ofy.A06(cCharAt12, i39, iA0610);
                    i39 += 13;
                    i38 = i37;
                }
                iCharAt10 = iA0610 | (cCharAt12 << i39);
            }
            int i40 = i37 + 1;
            int iCharAt11 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i37);
            if (iCharAt11 >= 55296) {
                int iA0611 = iCharAt11 & 8191;
                int i41 = i40;
                int i42 = 13;
                while (true) {
                    i40++;
                    cCharAt11 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i41);
                    if (cCharAt11 < '\ud800') {
                        break;
                    }
                    iA0611 = AbstractC50863Ofy.A06(cCharAt11, i42, iA0611);
                    i42 += 13;
                    i41 = i40;
                }
                iCharAt11 = iA0611 | (cCharAt11 << i42);
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i36] = i35;
                i36++;
            }
            int i43 = iCharAt11 & 255;
            int i44 = iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            if (i43 >= 51) {
                i15 = i40 + 1;
                int iCharAt12 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i40);
                if (iCharAt12 >= 55296) {
                    int iA0612 = iCharAt12 & 8191;
                    int i45 = i15;
                    int i46 = 13;
                    while (true) {
                        i15++;
                        cCharAt10 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i45);
                        if (cCharAt10 < '\ud800') {
                            break;
                        }
                        iA0612 = AbstractC50863Ofy.A06(cCharAt10, i46, iA0612);
                        i46 += 13;
                        i45 = i15;
                    }
                    iCharAt12 = iA0612 | (cCharAt10 << i46);
                }
                int i47 = i43 - 51;
                if (i47 == 9 || i47 == 17) {
                    int i48 = i35 / 3;
                    objArr2[i48 + i48 + 1] = objArr[i2];
                    i2++;
                    int i49 = iCharAt12 + iCharAt12;
                    obj = objArr[i49];
                    if (obj instanceof Field) {
                        fieldA0C2 = A0C(cls, (String) obj);
                        objArr[i49] = fieldA0C2;
                    } else {
                        fieldA0C2 = (Field) obj;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0C2);
                    int i50 = i49 + 1;
                    obj2 = objArr[i50];
                    if (obj2 instanceof Field) {
                        fieldA0C3 = A0C(cls, (String) obj2);
                        objArr[i50] = fieldA0C3;
                    } else {
                        fieldA0C3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0C3);
                    i11 = i2;
                    i12 = 0;
                } else {
                    if (i47 == 12) {
                        if ((rdy.A00 & 1) == 0 && i44 == 0) {
                            i44 = 0;
                        }
                    }
                    int i492 = iCharAt12 + iCharAt12;
                    obj = objArr[i492];
                    if (obj instanceof Field) {
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0C2);
                    int i502 = i492 + 1;
                    obj2 = objArr[i502];
                    if (obj2 instanceof Field) {
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0C3);
                    i11 = i2;
                    i12 = 0;
                }
            } else {
                i11 = i2 + 1;
                Field fieldA0C4 = A0C(cls, (String) objArr[i2]);
                if (i43 == 9 || i43 == 17) {
                    int i51 = i35 / 3;
                    objArr2[i51 + i51 + 1] = fieldA0C4.getType();
                } else if (i43 == 27 || i43 == 49) {
                    int i52 = i35 / 3;
                    objArr2[i52 + i52 + 1] = objArr[i11];
                    i11++;
                } else {
                    if (i43 == 12 || i43 == 30 || i43 == 44) {
                        if ((rdy.A00 & 1) != 0 || i44 != 0) {
                        }
                    } else if (i43 == 50) {
                        int i53 = i11 + 1;
                        int i54 = i33 + 1;
                        iArr[i33] = i35;
                        int i55 = i35 / 3;
                        int i56 = i55 + i55;
                        objArr2[i56] = objArr[i11];
                        if (i44 != 0) {
                            i11 = i53 + 1;
                            objArr2[i56 + 1] = objArr[i53];
                            i33 = i54;
                        } else {
                            i11 = i53;
                            i33 = i54;
                        }
                    }
                    i44 = 0;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0C4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) == 0 || i43 > 17) {
                    i15 = i40;
                    i12 = 0;
                    if (i43 >= 18 && i43 <= 49) {
                        iArr[i34] = iObjectFieldOffset;
                        i34++;
                    }
                } else {
                    int i57 = i40 + 1;
                    int iCharAt13 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i40);
                    if (iCharAt13 >= 55296) {
                        int iA0613 = iCharAt13 & 8191;
                        int i58 = 13;
                        while (true) {
                            i15 = i57 + 1;
                            cCharAt9 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i57);
                            if (cCharAt9 < '\ud800') {
                                break;
                            }
                            iA0613 = AbstractC50863Ofy.A06(cCharAt9, i58, iA0613);
                            i58 += 13;
                            i57 = i15;
                        }
                        iCharAt13 = iA0613 | (cCharAt9 << i58);
                    } else {
                        i15 = i57;
                    }
                    int i59 = iCharAt + iCharAt + (iCharAt13 / 32);
                    Object obj3 = objArr[i59];
                    if (obj3 instanceof Field) {
                        fieldA0C = (Field) obj3;
                    } else {
                        fieldA0C = A0C(cls, (String) obj3);
                        objArr[i59] = fieldA0C;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0C);
                    i12 = iCharAt13 % 32;
                }
            }
            int i60 = i35 + 1;
            iArr2[i35] = iCharAt10;
            int i61 = i60 + 1;
            int i62 = (iCharAt11 & 512) != 0 ? Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION : 0;
            int i63 = (iCharAt11 & 256) != 0 ? 268435456 : 0;
            int i64 = 0;
            if (i44 != 0) {
                i64 = Integer.MIN_VALUE;
            }
            iArr2[i60] = iObjectFieldOffset | i62 | i63 | i64 | (i43 << 20);
            i35 = i61 + 1;
            iArr2[i61] = (i12 << 20) | iObjectFieldOffset2;
            i2 = i11;
        }
        C54597RDe c54597RDe = new C54597RDe();
        c54597RDe.A06 = iArr2;
        c54597RDe.A08 = objArr2;
        c54597RDe.A00 = iCharAt2;
        c54597RDe.A01 = iCharAt3;
        c54597RDe.A07 = iArr;
        c54597RDe.A02 = iCharAt6;
        c54597RDe.A03 = i32;
        c54597RDe.A05 = qtt;
        c54597RDe.A04 = interfaceC55564RkX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54597RDe;
    }

    private final InterfaceC55961RtH A09(int i) {
        Object[] objArr = this.A08;
        int i2 = i / 3;
        int i3 = i2 + i2;
        InterfaceC55961RtH interfaceC55961RtH = (InterfaceC55961RtH) objArr[i3];
        if (interfaceC55961RtH != null) {
            return interfaceC55961RtH;
        }
        InterfaceC55961RtH interfaceC55961RtHA00 = QYT.A02.A00((Class) objArr[i3 + 1]);
        objArr[i3] = interfaceC55961RtHA00;
        return interfaceC55961RtHA00;
    }

    private final Object A0A(int i, int i2, Object obj) {
        InterfaceC55961RtH interfaceC55961RtHA09 = A09(i2);
        if (!A0G(obj, i, i2)) {
            return interfaceC55961RtHA09.DO0();
        }
        Object object = A09.getObject(obj, AbstractC50864Ofz.A0P(this.A06, i2));
        if (A0F(object)) {
            return object;
        }
        PMK pmkDO0 = interfaceC55961RtHA09.DO0();
        if (object == null) {
            return pmkDO0;
        }
        interfaceC55961RtHA09.DOJ(pmkDO0, object);
        return pmkDO0;
    }

    private final Object A0B(Object obj, int i) {
        InterfaceC55961RtH interfaceC55961RtHA09 = A09(i);
        int i2 = this.A06[i + 1] & 1048575;
        if (!A0E(i, obj)) {
            return interfaceC55961RtHA09.DO0();
        }
        Object object = A09.getObject(obj, i2);
        if (A0F(object)) {
            return object;
        }
        PMK pmkDO0 = interfaceC55961RtHA09.DO0();
        if (object == null) {
            return pmkDO0;
        }
        interfaceC55961RtHA09.DOJ(pmkDO0, object);
        return pmkDO0;
    }

    public static Field A0C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw AnonymousClass001.A0T(AbstractC10760Rg.A13("Field ", str, " for ", cls.getName(), " not found. Known fields are ", Arrays.toString(declaredFields)));
        }
    }

    private final void A0D(Object obj, int i) {
        int i2 = this.A06[i + 2];
        long j = 1048575 & i2;
        if (j != 1048575) {
            C54092Qoa.A07(obj, j, (1 << (i2 >>> 20)) | C54092Qoa.A00(obj, j));
        }
    }

    private final boolean A0E(int i, Object obj) {
        int[] iArr = this.A06;
        int i2 = iArr[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int i3 = iArr[i + 1];
            long j2 = 1048575 & i3;
            switch ((i3 >>> 20) & 255) {
                case 0:
                    if (Double.doubleToRawLongBits(C54092Qoa.A00.A00(obj, j2)) != 0) {
                        return true;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C54092Qoa.A00.A01(obj, j2)) != 0) {
                        return true;
                    }
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (C54092Qoa.A01(obj, j2) != 0) {
                        return true;
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (C54092Qoa.A00(obj, j2) != 0) {
                        return true;
                    }
                    break;
                case 7:
                    return C54092Qoa.A01 ? C54092Qoa.A0D(obj, j2) : C54092Qoa.A0E(obj, j2);
                case 8:
                    Object objA02 = C54092Qoa.A02(obj, j2);
                    if (objA02 instanceof String) {
                        if (!((String) objA02).isEmpty()) {
                            return true;
                        }
                    } else {
                        if (!(objA02 instanceof RKQ)) {
                            throw AbstractC50863Ofy.A0f();
                        }
                        if (!RKQ.A00.equals(objA02)) {
                            return true;
                        }
                    }
                    break;
                case 9:
                case 17:
                    if (C54092Qoa.A02(obj, j2) != null) {
                        return true;
                    }
                    break;
                case 10:
                    if (!RKQ.A00.equals(C54092Qoa.A02(obj, j2))) {
                        return true;
                    }
                    break;
                default:
                    throw AbstractC50863Ofy.A0f();
            }
        } else {
            if ((C54092Qoa.A00(obj, j) & (1 << (i2 >>> 20))) != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0F(Object obj) {
        if (obj != null) {
            return ((obj instanceof PMK) && (((PMK) obj).zzd & Integer.MIN_VALUE) == 0) ? false : true;
        }
        return false;
    }

    private final boolean A0G(Object obj, int i, int i2) {
        return C54092Qoa.A00(obj, AbstractC50864Ofz.A0Q(this.A06, i2)) == i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0768, code lost:
    
        if (r41 != 0) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x076a, code lost:
    
        if (r2 == r40) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0770, code lost:
    
        throw p000X.C52142Pcq.A00("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0771, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0772, code lost:
    
        if (r2 > r40) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0778, code lost:
    
        if (r18 != r41) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x077a, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x077f, code lost:
    
        throw p000X.C52142Pcq.A00("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x0784, code lost:
    
        throw p000X.C52142Pcq.A00("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x078e, code lost:
    
        throw p000X.C52142Pcq.A00("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
    
        r0 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0798, code lost:
    
        throw p000X.C52142Pcq.A00("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a7, code lost:
    
        if (r0 == 1048575) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a9, code lost:
    
        r14.putInt(r37, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ad, code lost:
    
        r4 = r35.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x04eb, code lost:
    
        r6.add("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b1, code lost:
    
        if (r4 >= r35.A03) goto L588;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        p000X.C54092Qoa.A02(r37, r35.A06[r35.A07[r4] + 1] & 1048575);
        r4 = r4 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ef A[PHI: r8
      0x02ef: PHI (r8v9 int) = (r8v8 int), (r8v10 int) binds: [B:162:0x02e3, B:106:0x020e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x078a A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:291:0x050b -> B:281:0x04e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A0H(C53485QJo c53485QJo, Object obj, byte[] bArr, int i, int i2, int i3) throws C52142Pcq {
        int[] iArr;
        int i4;
        C53993Qkp c53993QkpA00;
        Object objValueOf;
        Object objA0A;
        int i5;
        Object objValueOf2;
        int i6;
        int i7;
        byte b;
        long j;
        int iA07;
        long jA0I;
        Unsafe unsafe;
        Object obj2;
        long j2;
        Object objA0B;
        int iA02 = i;
        if (!A0F(obj)) {
            throw AnonymousClass001.A0L("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
        Unsafe unsafe2 = A09;
        int i8 = -1;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1048575;
        while (true) {
            if (iA02 < i2) {
                int iA04 = iA02 + 1;
                i10 = bArr[iA02];
                if (i10 < 0) {
                    iA04 = A06(c53485QJo, bArr, i10, iA04);
                    i10 = c53485QJo.A00;
                }
                int i13 = i10 >>> 3;
                if (i13 > i8) {
                    int i14 = i9 / 3;
                    if (i13 >= this.A00 && i13 <= this.A01) {
                        iArr = this.A06;
                        int length = (iArr.length / 3) - 1;
                        while (i14 <= length) {
                            int i15 = (length + i14) >>> 1;
                            i4 = i15 * 3;
                            int i16 = iArr[i4];
                            if (i13 == i16) {
                                i9 = i4;
                                if (i4 == -1) {
                                    int i17 = i10 & 7;
                                    int i18 = iArr[i4 + 1];
                                    int i19 = (i18 >>> 20) & 255;
                                    long j3 = i18 & 1048575;
                                    Object objA0v = "";
                                    if (i19 > 17) {
                                        if (i19 != 27) {
                                            if (i19 > 49) {
                                                if (i19 != 50) {
                                                    long j4 = iArr[i4 + 2] & 1048575;
                                                    switch (i19) {
                                                        case 51:
                                                            if (i17 == 1) {
                                                                iA02 = iA04 + 8;
                                                                objValueOf = Double.valueOf(Double.longBitsToDouble(AbstractC50867Og2.A0I(bArr, iA04)));
                                                                unsafe2.putObject(obj, j3, objValueOf);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 52:
                                                            if (i17 == 5) {
                                                                iA02 = iA04 + 4;
                                                                objValueOf = Float.valueOf(Float.intBitsToFloat(A07(bArr, iA04)));
                                                                unsafe2.putObject(obj, j3, objValueOf);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 53:
                                                        case 54:
                                                            if (i17 == 0) {
                                                                iA02 = A05(c53485QJo, bArr, iA04);
                                                                objValueOf = Long.valueOf(c53485QJo.A02);
                                                                unsafe2.putObject(obj, j3, objValueOf);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 55:
                                                        case 62:
                                                            if (i17 == 0) {
                                                                iA02 = A04(c53485QJo, bArr, iA04);
                                                                objValueOf = Integer.valueOf(c53485QJo.A00);
                                                                unsafe2.putObject(obj, j3, objValueOf);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                                        case 65:
                                                            if (i17 == 1) {
                                                                iA02 = iA04 + 8;
                                                                objValueOf = Long.valueOf(AbstractC50867Og2.A0I(bArr, iA04));
                                                                unsafe2.putObject(obj, j3, objValueOf);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 57:
                                                        case 64:
                                                            if (i17 == 5) {
                                                                iA02 = iA04 + 4;
                                                                objValueOf = Integer.valueOf(A07(bArr, iA04));
                                                                unsafe2.putObject(obj, j3, objValueOf);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 58:
                                                            if (i17 == 0) {
                                                                iA02 = A05(c53485QJo, bArr, iA04);
                                                                objValueOf = Boolean.valueOf(AnonymousClass001.A1N((c53485QJo.A02 > 0L ? 1 : (c53485QJo.A02 == 0L ? 0 : -1))));
                                                                unsafe2.putObject(obj, j3, objValueOf);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 59:
                                                            if (i17 == 2) {
                                                                iA02 = A04(c53485QJo, bArr, iA04);
                                                                int i20 = c53485QJo.A00;
                                                                if (i20 == 0) {
                                                                    unsafe2.putObject(obj, j3, "");
                                                                } else {
                                                                    int i21 = iA02 + i20;
                                                                    if ((i18 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0 && !QTU.A00(bArr, iA02, i21)) {
                                                                        throw C52142Pcq.A00("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    unsafe2.putObject(obj, j3, AbstractC50863Ofy.A0v(AbstractC53327QCj.A00, bArr, iA02, i20));
                                                                    iA02 = i21;
                                                                }
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 60:
                                                            if (i17 == 2) {
                                                                objA0A = A0A(i13, i4, obj);
                                                                iA02 = A00(c53485QJo, A09(i4), objA0A, bArr, iA04, i2);
                                                                unsafe2.putObject(obj, this.A06[r30] & 1048575, objA0A);
                                                                C54092Qoa.A07(obj, this.A06[r15] & 1048575, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 61:
                                                            if (i17 == 2) {
                                                                iA02 = A03(c53485QJo, bArr, iA04);
                                                                unsafe2.putObject(obj, j3, c53485QJo.A03);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                                            if (i17 == 0) {
                                                                iA02 = A04(c53485QJo, bArr, iA04);
                                                                i5 = c53485QJo.A00;
                                                                objValueOf2 = Integer.valueOf(i5);
                                                                unsafe2.putObject(obj, j3, objValueOf2);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 66:
                                                            if (i17 == 0) {
                                                                iA02 = A04(c53485QJo, bArr, iA04);
                                                                int i22 = c53485QJo.A00;
                                                                i5 = (i22 >>> 1) ^ (-(i22 & 1));
                                                                objValueOf2 = Integer.valueOf(i5);
                                                                unsafe2.putObject(obj, j3, objValueOf2);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 67:
                                                            if (i17 == 0) {
                                                                iA02 = A05(c53485QJo, bArr, iA04);
                                                                long j5 = c53485QJo.A02;
                                                                objValueOf2 = Long.valueOf((j5 >>> 1) ^ (-(1 & j5)));
                                                                unsafe2.putObject(obj, j3, objValueOf2);
                                                                unsafe2.putInt(obj, j4, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                        case 68:
                                                            if (i17 == 3) {
                                                                objA0A = A0A(i13, i4, obj);
                                                                iA02 = A01(c53485QJo, A09(i4), objA0A, bArr, iA04, i2, (i10 & (-8)) | 4);
                                                                unsafe2.putObject(obj, this.A06[r30] & 1048575, objA0A);
                                                                C54092Qoa.A07(obj, this.A06[r15] & 1048575, i13);
                                                                if (iA02 == iA04) {
                                                                }
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    if (i17 == 2) {
                                                        unsafe2.getObject(obj, j3);
                                                        throw AbstractC50865Og0.A0m();
                                                    }
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk = (PMK) obj;
                                                    c53993QkpA00 = pmk.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                            } else {
                                                long j6 = i18;
                                                Ry7 ry7DO1 = (Ry7) unsafe2.getObject(obj, j3);
                                                if (!((C55214Rce) ry7DO1).A01) {
                                                    int size = ry7DO1.size();
                                                    ry7DO1 = ry7DO1.DO1(size + size);
                                                    unsafe2.putObject(obj, j3, ry7DO1);
                                                }
                                                switch (i19) {
                                                    case 18:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                                        if (i17 == 2) {
                                                            if (A04(c53485QJo, bArr, iA04) + c53485QJo.A00 <= bArr.length) {
                                                                throw AnonymousClass001.A0R("size");
                                                            }
                                                            throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i17 == 1) {
                                                            throw AbstractC50865Og0.A0m();
                                                        }
                                                        iA02 = iA04;
                                                        if (iA02 == iA04) {
                                                            iA04 = iA02;
                                                            if (i10 != i3) {
                                                            }
                                                            PMK pmk2 = (PMK) obj;
                                                            c53993QkpA00 = pmk2.zzc;
                                                            if (c53993QkpA00 == C53993Qkp.A04) {
                                                            }
                                                            iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                            i8 = i13;
                                                            i9 = i4;
                                                        } else {
                                                            i8 = i13;
                                                        }
                                                        break;
                                                    case 19:
                                                    case 36:
                                                        if (i17 == 2) {
                                                            if (A04(c53485QJo, bArr, iA04) + c53485QJo.A00 <= bArr.length) {
                                                                throw AnonymousClass001.A0R("size");
                                                            }
                                                            throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i17 == 5) {
                                                            throw AbstractC50865Og0.A0m();
                                                        }
                                                        iA02 = iA04;
                                                        if (iA02 == iA04) {
                                                        }
                                                        break;
                                                    case 20:
                                                    case 21:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                        if (i17 == 2) {
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i23 = c53485QJo.A00 + iA02;
                                                            if (iA02 < i23) {
                                                                A05(c53485QJo, bArr, iA02);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            if (iA02 != i23) {
                                                                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            if (iA02 == iA04) {
                                                            }
                                                        } else {
                                                            if (i17 == 0) {
                                                                A05(c53485QJo, bArr, iA04);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                        }
                                                        break;
                                                    case 22:
                                                    case 29:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                                        if (i17 == 2) {
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i24 = c53485QJo.A00 + iA02;
                                                            if (iA02 < i24) {
                                                                A04(c53485QJo, bArr, iA02);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            if (iA02 != i24) {
                                                                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            if (iA02 == iA04) {
                                                            }
                                                        } else {
                                                            if (i17 == 0) {
                                                                A04(c53485QJo, bArr, iA04);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                        }
                                                        break;
                                                    case 23:
                                                    case 32:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                                    case 46:
                                                        if (i17 == 2) {
                                                            if (A04(c53485QJo, bArr, iA04) + c53485QJo.A00 <= bArr.length) {
                                                                throw AnonymousClass001.A0R("size");
                                                            }
                                                            throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i17 == 1) {
                                                            throw AbstractC50865Og0.A0m();
                                                        }
                                                        iA02 = iA04;
                                                        if (iA02 == iA04) {
                                                        }
                                                        break;
                                                    case 24:
                                                    case 31:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                                    case 45:
                                                        if (i17 == 2) {
                                                            if (A04(c53485QJo, bArr, iA04) + c53485QJo.A00 <= bArr.length) {
                                                                throw AnonymousClass001.A0R("size");
                                                            }
                                                            throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i17 == 5) {
                                                            throw AbstractC50865Og0.A0m();
                                                        }
                                                        iA02 = iA04;
                                                        if (iA02 == iA04) {
                                                        }
                                                        break;
                                                    case 25:
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                        if (i17 == 2) {
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i25 = c53485QJo.A00 + iA02;
                                                            if (iA02 < i25) {
                                                                A05(c53485QJo, bArr, iA02);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            if (iA02 != i25) {
                                                                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            if (iA02 == iA04) {
                                                            }
                                                        } else {
                                                            if (i17 == 0) {
                                                                A05(c53485QJo, bArr, iA04);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                        }
                                                        break;
                                                    case 26:
                                                        if (i17 == 2) {
                                                            long j7 = j6 & 536870912;
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i26 = c53485QJo.A00;
                                                            if (j7 == 0) {
                                                                if (i26 < 0) {
                                                                    throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                }
                                                                do {
                                                                    if (i26 == 0) {
                                                                        ry7DO1.add("");
                                                                    } else {
                                                                        AbstractC50864Ofz.A1V(AbstractC53327QCj.A00, ry7DO1, bArr, iA02, i26);
                                                                        iA02 += i26;
                                                                    }
                                                                    if (iA02 < i2) {
                                                                        int iA042 = A04(c53485QJo, bArr, iA02);
                                                                        if (i10 == c53485QJo.A00) {
                                                                            iA02 = A04(c53485QJo, bArr, iA042);
                                                                            i26 = c53485QJo.A00;
                                                                        }
                                                                    }
                                                                } while (i26 >= 0);
                                                                throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i26 < 0) {
                                                                throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i26 != 0) {
                                                                int i27 = iA02 + i26;
                                                                if (!QTU.A00(bArr, iA02, i27)) {
                                                                    throw C52142Pcq.A00("Protocol message had invalid UTF-8.");
                                                                }
                                                                String strA0v = AbstractC50863Ofy.A0v(AbstractC53327QCj.A00, bArr, iA02, i26);
                                                                ry7DO1.add(strA0v);
                                                                iA02 = i27;
                                                                while (iA02 < i2) {
                                                                    int iA043 = A04(c53485QJo, bArr, iA02);
                                                                    if (i10 == c53485QJo.A00) {
                                                                        iA02 = A04(c53485QJo, bArr, iA043);
                                                                        int i28 = c53485QJo.A00;
                                                                        if (i28 < 0) {
                                                                            throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                        }
                                                                        if (i28 != 0) {
                                                                            i27 = iA02 + i28;
                                                                            if (!QTU.A00(bArr, iA02, i27)) {
                                                                                throw C52142Pcq.A00("Protocol message had invalid UTF-8.");
                                                                            }
                                                                            strA0v = AbstractC50863Ofy.A0v(AbstractC53327QCj.A00, bArr, iA02, i28);
                                                                            ry7DO1.add(strA0v);
                                                                            iA02 = i27;
                                                                            while (iA02 < i2) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            ry7DO1.add("");
                                                        } else {
                                                            iA02 = iA04;
                                                        }
                                                        if (iA02 == iA04) {
                                                        }
                                                        break;
                                                    case 27:
                                                    default:
                                                        if (i17 == 3) {
                                                            int i29 = (i10 & (-8)) | 4;
                                                            InterfaceC55961RtH interfaceC55961RtHA09 = A09(i4);
                                                            PMK pmkDO0 = interfaceC55961RtHA09.DO0();
                                                            PMK pmk3 = pmkDO0;
                                                            int iA044 = iA04;
                                                            while (true) {
                                                                iA02 = A01(c53485QJo, interfaceC55961RtHA09, pmk3, bArr, iA044, i2, i29);
                                                                interfaceC55961RtHA09.DOB(pmkDO0);
                                                                c53485QJo.A03 = pmkDO0;
                                                                ry7DO1.add(pmkDO0);
                                                                if (iA02 < i2) {
                                                                    iA044 = A04(c53485QJo, bArr, iA02);
                                                                    if (i10 == c53485QJo.A00) {
                                                                        pmkDO0 = interfaceC55961RtHA09.DO0();
                                                                        pmk3 = pmkDO0;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (iA02 == iA04) {
                                                        }
                                                        break;
                                                    case 28:
                                                        if (i17 == 2) {
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i30 = c53485QJo.A00;
                                                            if (i30 < 0) {
                                                                throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            int length2 = bArr.length;
                                                            if (i30 > length2 - iA02) {
                                                                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            do {
                                                                if (i30 == 0) {
                                                                    ry7DO1.add(RKQ.A00);
                                                                } else {
                                                                    RKQ.A00(iA02, iA02 + i30, length2);
                                                                    byte[] bArr2 = new byte[i30];
                                                                    System.arraycopy(bArr, iA02, bArr2, 0, i30);
                                                                    ry7DO1.add(new PMI(bArr2));
                                                                    iA02 += i30;
                                                                }
                                                                if (iA02 < i2) {
                                                                    int iA045 = A04(c53485QJo, bArr, iA02);
                                                                    if (i10 == c53485QJo.A00) {
                                                                        iA02 = A04(c53485QJo, bArr, iA045);
                                                                        i30 = c53485QJo.A00;
                                                                        if (i30 < 0) {
                                                                            throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                        }
                                                                    }
                                                                }
                                                            } while (i30 <= length2 - iA02);
                                                            throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (iA02 == iA04) {
                                                        }
                                                        break;
                                                    case 30:
                                                    case 44:
                                                        if (i17 == 2) {
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i31 = c53485QJo.A00 + iA02;
                                                            if (iA02 < i31) {
                                                                A04(c53485QJo, bArr, iA02);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            if (iA02 != i31) {
                                                                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            QTT qtt = AbstractC53643QUn.A00;
                                                            if (iA02 == iA04) {
                                                            }
                                                        } else {
                                                            if (i17 == 0) {
                                                                A04(c53485QJo, bArr, iA04);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                        }
                                                        break;
                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                    case 47:
                                                        if (i17 == 2) {
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i32 = c53485QJo.A00 + iA02;
                                                            if (iA02 < i32) {
                                                                A04(c53485QJo, bArr, iA02);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            if (iA02 != i32) {
                                                                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            if (iA02 == iA04) {
                                                            }
                                                        } else {
                                                            if (i17 == 0) {
                                                                A04(c53485QJo, bArr, iA04);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                        }
                                                        break;
                                                    case 34:
                                                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                                        if (i17 == 2) {
                                                            iA02 = A04(c53485QJo, bArr, iA04);
                                                            int i33 = c53485QJo.A00 + iA02;
                                                            if (iA02 < i33) {
                                                                A05(c53485QJo, bArr, iA02);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            if (iA02 != i33) {
                                                                throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            if (iA02 == iA04) {
                                                            }
                                                        } else {
                                                            if (i17 == 0) {
                                                                A05(c53485QJo, bArr, iA04);
                                                                throw AbstractC50865Og0.A0m();
                                                            }
                                                            iA02 = iA04;
                                                            if (iA02 == iA04) {
                                                            }
                                                        }
                                                        break;
                                                }
                                            }
                                        } else if (i17 == 2) {
                                            Ry7 ry7DO12 = (Ry7) unsafe2.getObject(obj, j3);
                                            if (!((C55214Rce) ry7DO12).A01) {
                                                int size2 = ry7DO12.size();
                                                int i34 = size2 + size2;
                                                if (size2 == 0) {
                                                    i34 = 10;
                                                }
                                                ry7DO12 = ry7DO12.DO1(i34);
                                                unsafe2.putObject(obj, j3, ry7DO12);
                                            }
                                            InterfaceC55961RtH interfaceC55961RtHA092 = A09(i4);
                                            do {
                                                PMK pmkDO02 = interfaceC55961RtHA092.DO0();
                                                iA02 = A00(c53485QJo, interfaceC55961RtHA092, pmkDO02, bArr, iA04, i2);
                                                interfaceC55961RtHA092.DOB(pmkDO02);
                                                c53485QJo.A03 = pmkDO02;
                                                ry7DO12.add(pmkDO02);
                                                if (iA02 < i2) {
                                                    iA04 = A04(c53485QJo, bArr, iA02);
                                                }
                                                i8 = i13;
                                            } while (i10 == c53485QJo.A00);
                                            i8 = i13;
                                        } else {
                                            if (i10 != i3) {
                                            }
                                            PMK pmk22 = (PMK) obj;
                                            c53993QkpA00 = pmk22.zzc;
                                            if (c53993QkpA00 == C53993Qkp.A04) {
                                            }
                                            iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                            i8 = i13;
                                            i9 = i4;
                                        }
                                    } else {
                                        int i35 = iArr[i4 + 2];
                                        int i36 = 1 << (i35 >>> 20);
                                        int i37 = i35 & 1048575;
                                        int i38 = i12;
                                        if (i37 != i38) {
                                            if (i38 != 1048575) {
                                                unsafe2.putInt(obj, i38, i11);
                                            }
                                            i11 = i37 == 1048575 ? 0 : unsafe2.getInt(obj, i37);
                                            i12 = i37;
                                        }
                                        switch (i19) {
                                            case 0:
                                                if (i17 != 1) {
                                                    if (i10 != i3 && i3 != 0) {
                                                        iA02 = iA04;
                                                        break;
                                                    } else {
                                                        PMK pmk222 = (PMK) obj;
                                                        c53993QkpA00 = pmk222.zzc;
                                                        if (c53993QkpA00 == C53993Qkp.A04) {
                                                            c53993QkpA00 = C53993Qkp.A00();
                                                            pmk222.zzc = c53993QkpA00;
                                                        }
                                                        iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                        i8 = i13;
                                                        i9 = i4;
                                                    }
                                                } else {
                                                    iA02 = iA04 + 8;
                                                    i11 |= i36;
                                                    C54092Qoa.A00.A02(obj, j3, Double.longBitsToDouble(AbstractC50867Og2.A0I(bArr, iA04)));
                                                    i8 = i13;
                                                }
                                            case 1:
                                                if (i17 == 5) {
                                                    iA02 = iA04 + 4;
                                                    i11 |= i36;
                                                    C54092Qoa.A00.A03(obj, j3, Float.intBitsToFloat(A07(bArr, iA04)));
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk2222 = (PMK) obj;
                                                    c53993QkpA00 = pmk2222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 2:
                                            case 3:
                                                if (i17 == 0) {
                                                    i11 |= i36;
                                                    iA02 = A05(c53485QJo, bArr, iA04);
                                                    j = c53485QJo.A02;
                                                    unsafe = unsafe2;
                                                    obj2 = obj;
                                                    j2 = j3;
                                                    jA0I = j;
                                                    unsafe.putLong(obj2, j2, jA0I);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk22222 = (PMK) obj;
                                                    c53993QkpA00 = pmk22222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 4:
                                            case 11:
                                            case 12:
                                                if (i17 == 0) {
                                                    i11 |= i36;
                                                    iA02 = A04(c53485QJo, bArr, iA04);
                                                    iA07 = c53485QJo.A00;
                                                    unsafe2.putInt(obj, j3, iA07);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 5:
                                            case 14:
                                                if (i17 == 1) {
                                                    iA02 = iA04 + 8;
                                                    i11 = i36 | i11;
                                                    jA0I = AbstractC50867Og2.A0I(bArr, iA04);
                                                    unsafe = unsafe2;
                                                    obj2 = obj;
                                                    j2 = j3;
                                                    unsafe.putLong(obj2, j2, jA0I);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk2222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk2222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 6:
                                            case 13:
                                                if (i17 == 5) {
                                                    iA02 = iA04 + 4;
                                                    i11 |= i36;
                                                    iA07 = A07(bArr, iA04);
                                                    unsafe2.putInt(obj, j3, iA07);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk22222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk22222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 7:
                                                if (i17 == 0) {
                                                    i11 |= i36;
                                                    iA02 = A05(c53485QJo, bArr, iA04);
                                                    boolean zA1N = AnonymousClass001.A1N((c53485QJo.A02 > 0L ? 1 : (c53485QJo.A02 == 0L ? 0 : -1)));
                                                    if (C54092Qoa.A01) {
                                                        C54092Qoa.A0A(obj, j3, zA1N);
                                                    } else {
                                                        C54092Qoa.A0B(obj, j3, zA1N);
                                                    }
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk222222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk222222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 8:
                                                if (i17 == 2) {
                                                    int i39 = i18 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                                                    iA02 = A04(c53485QJo, bArr, iA04);
                                                    if (i39 != 0) {
                                                        int i40 = c53485QJo.A00;
                                                        if (i40 < 0) {
                                                            throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        i11 |= i36;
                                                        if (i40 != 0) {
                                                            QTU qtu = QTU.$redex_init_class;
                                                            int length3 = bArr.length;
                                                            if ((((length3 - iA02) - i40) | iA02 | i40) < 0) {
                                                                throw AbstractC50866Og1.A0g("buffer length=%d, index=%d, size=%d", AbstractC44815L6u.A1Z(Integer.valueOf(length3), iA02, i40));
                                                            }
                                                            int i41 = iA02 + i40;
                                                            char[] cArr = new char[i40];
                                                            int i42 = 0;
                                                            while (iA02 < i41) {
                                                                byte b2 = bArr[iA02];
                                                                if (b2 >= 0) {
                                                                    iA02++;
                                                                    cArr[i42] = (char) b2;
                                                                    i42++;
                                                                } else {
                                                                    while (iA02 < i41) {
                                                                        int i43 = iA02 + 1;
                                                                        byte b3 = bArr[iA02];
                                                                        if (b3 >= 0) {
                                                                            int i44 = i42 + 1;
                                                                            cArr[i42] = (char) b3;
                                                                            iA02 = i43;
                                                                            while (true) {
                                                                                i42 = i44;
                                                                                if (iA02 >= i41 || (b = bArr[iA02]) < 0) {
                                                                                    break;
                                                                                }
                                                                                iA02++;
                                                                                i44++;
                                                                                cArr[i42] = (char) b;
                                                                            }
                                                                        } else {
                                                                            if (b3 < -32) {
                                                                                if (i43 >= i41) {
                                                                                    throw C52142Pcq.A00("Protocol message had invalid UTF-8.");
                                                                                }
                                                                                i6 = i42 + 1;
                                                                                iA02 = i43 + 1;
                                                                                byte b4 = bArr[i43];
                                                                                if (b3 < -62 || b4 > -65) {
                                                                                    break;
                                                                                } else {
                                                                                    i7 = ((b3 & 31) << 6) | (b4 & 63);
                                                                                }
                                                                            } else if (b3 < -16) {
                                                                                if (i43 >= i41 - 1) {
                                                                                    throw C52142Pcq.A00("Protocol message had invalid UTF-8.");
                                                                                }
                                                                                i6 = i42 + 1;
                                                                                int i45 = i43 + 1;
                                                                                byte b5 = bArr[i43];
                                                                                iA02 = i45 + 1;
                                                                                byte b6 = bArr[i45];
                                                                                if (b5 <= -65) {
                                                                                    if (b3 != -32) {
                                                                                        if (b3 == -19) {
                                                                                            if (b5 >= -96) {
                                                                                                break;
                                                                                            } else {
                                                                                                b3 = -19;
                                                                                                if (b6 > -65) {
                                                                                                }
                                                                                            }
                                                                                        } else if (b6 > -65) {
                                                                                        }
                                                                                    } else if (b5 < -96) {
                                                                                        break;
                                                                                    } else {
                                                                                        b3 = -32;
                                                                                        if (b6 > -65) {
                                                                                            break;
                                                                                        } else {
                                                                                            i7 = ((b3 & 15) << 12) | ((b5 & 63) << 6) | (b6 & 63);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                if (i43 >= i41 - 2) {
                                                                                    throw C52142Pcq.A00("Protocol message had invalid UTF-8.");
                                                                                }
                                                                                int i46 = i43 + 1;
                                                                                byte b7 = bArr[i43];
                                                                                int i47 = i46 + 1;
                                                                                byte b8 = bArr[i46];
                                                                                iA02 = i47 + 1;
                                                                                byte b9 = bArr[i47];
                                                                                if (b7 > -65 || AbstractC50864Ofz.A03(b3, b7) != 0 || b8 > -65 || b9 > -65) {
                                                                                    break;
                                                                                } else {
                                                                                    AbstractC50865Og0.A1G(((b3 & 7) << 18) | ((b7 & 63) << 12) | ((b8 & 63) << 6), b9 & 63, cArr, i42);
                                                                                    i42 += 2;
                                                                                }
                                                                            }
                                                                            cArr[i42] = (char) i7;
                                                                            i42 = i6;
                                                                        }
                                                                    }
                                                                    objA0v = AbstractC76803hP.A0J(cArr, 0, i42);
                                                                    c53485QJo.A03 = objA0v;
                                                                    iA02 = i41;
                                                                }
                                                            }
                                                            while (iA02 < i41) {
                                                            }
                                                            objA0v = AbstractC76803hP.A0J(cArr, 0, i42);
                                                            c53485QJo.A03 = objA0v;
                                                            iA02 = i41;
                                                        } else {
                                                            c53485QJo.A03 = "";
                                                        }
                                                        unsafe2.putObject(obj, j3, objA0v);
                                                        i8 = i13;
                                                    } else {
                                                        int i48 = c53485QJo.A00;
                                                        if (i48 < 0) {
                                                            throw C52142Pcq.A00("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        i11 |= i36;
                                                        if (i48 != 0) {
                                                            objA0v = AbstractC50863Ofy.A0v(AbstractC53327QCj.A00, bArr, iA02, i48);
                                                            c53485QJo.A03 = objA0v;
                                                            iA02 += i48;
                                                        }
                                                        unsafe2.putObject(obj, j3, objA0v);
                                                        i8 = i13;
                                                    }
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk2222222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk2222222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 9:
                                                if (i17 == 2) {
                                                    i11 |= i36;
                                                    objA0B = A0B(obj, i4);
                                                    iA02 = A00(c53485QJo, A09(i4), objA0B, bArr, iA04, i2);
                                                    unsafe2.putObject(obj, this.A06[r30] & 1048575, objA0B);
                                                    A0D(obj, i4);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk22222222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk22222222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 10:
                                                if (i17 == 2) {
                                                    i11 |= i36;
                                                    iA02 = A03(c53485QJo, bArr, iA04);
                                                    objA0v = c53485QJo.A03;
                                                    unsafe2.putObject(obj, j3, objA0v);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk222222222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk222222222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 15:
                                                if (i17 == 0) {
                                                    i11 |= i36;
                                                    iA02 = A04(c53485QJo, bArr, iA04);
                                                    int i49 = c53485QJo.A00;
                                                    iA07 = (i49 >>> 1) ^ (-(i49 & 1));
                                                    unsafe2.putInt(obj, j3, iA07);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk2222222222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk2222222222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            case 16:
                                                if (i17 == 0) {
                                                    i11 |= i36;
                                                    iA02 = A05(c53485QJo, bArr, iA04);
                                                    long j8 = c53485QJo.A02;
                                                    j = (j8 >>> 1) ^ (-(1 & j8));
                                                    unsafe = unsafe2;
                                                    obj2 = obj;
                                                    j2 = j3;
                                                    jA0I = j;
                                                    unsafe.putLong(obj2, j2, jA0I);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk22222222222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk22222222222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                            default:
                                                if (i17 == 3) {
                                                    i11 |= i36;
                                                    objA0B = A0B(obj, i4);
                                                    iA02 = A01(c53485QJo, A09(i4), objA0B, bArr, iA04, i2, (i13 << 3) | 4);
                                                    unsafe2.putObject(obj, this.A06[r30] & 1048575, objA0B);
                                                    A0D(obj, i4);
                                                    i8 = i13;
                                                } else {
                                                    if (i10 != i3) {
                                                    }
                                                    PMK pmk222222222222222 = (PMK) obj;
                                                    c53993QkpA00 = pmk222222222222222.zzc;
                                                    if (c53993QkpA00 == C53993Qkp.A04) {
                                                    }
                                                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                                                    i8 = i13;
                                                    i9 = i4;
                                                }
                                                break;
                                        }
                                    }
                                }
                            } else if (i13 < i16) {
                                length = i15 - 1;
                            } else {
                                i14 = i15 + 1;
                            }
                        }
                    }
                    i4 = 0;
                    if (i10 != i3) {
                    }
                    PMK pmk2222222222222222 = (PMK) obj;
                    c53993QkpA00 = pmk2222222222222222.zzc;
                    if (c53993QkpA00 == C53993Qkp.A04) {
                    }
                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                    i8 = i13;
                    i9 = i4;
                } else {
                    if (i13 >= this.A00 && i13 <= this.A01) {
                        int i50 = 0;
                        iArr = this.A06;
                        int length4 = (iArr.length / 3) - 1;
                        while (i50 <= length4) {
                            int i51 = (length4 + i50) >>> 1;
                            i4 = i51 * 3;
                            int i52 = iArr[i4];
                            if (i13 == i52) {
                                i9 = i4;
                                if (i4 == -1) {
                                }
                            } else if (i13 < i52) {
                                length4 = i51 - 1;
                            } else {
                                i50 = i51 + 1;
                            }
                        }
                    }
                    i4 = 0;
                    if (i10 != i3) {
                    }
                    PMK pmk22222222222222222 = (PMK) obj;
                    c53993QkpA00 = pmk22222222222222222.zzc;
                    if (c53993QkpA00 == C53993Qkp.A04) {
                    }
                    iA02 = A02(c53485QJo, c53993QkpA00, bArr, i10, iA04, i2);
                    i8 = i13;
                    i9 = i4;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0109  */
    @Override // p000X.InterfaceC55961RtH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int DNT(Object obj) {
        int i;
        double dA00;
        int iFloatToIntBits;
        long jA01;
        boolean zA0D;
        int i2 = 0;
        int iA02 = 0;
        while (true) {
            int[] iArr = this.A06;
            if (i2 >= iArr.length) {
                return C18N.A07(((PMK) obj).zzc, iA02 * 53);
            }
            int i3 = iArr[i2 + 1];
            int i4 = 1048575 & i3;
            int i5 = (i3 >>> 20) & 255;
            int i6 = iArr[i2];
            long j = i4;
            int iHashCode = 37;
            switch (i5) {
                case 0:
                    i = iA02 * 53;
                    dA00 = C54092Qoa.A00.A00(obj, j);
                    jA01 = Double.doubleToLongBits(dA00);
                    Charset charset = AbstractC53327QCj.A00;
                    iA02 = AnonymousClass002.A02(jA01, i);
                    break;
                case 1:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C54092Qoa.A00.A01(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i = iA02 * 53;
                    jA01 = C54092Qoa.A01(obj, j);
                    Charset charset2 = AbstractC53327QCj.A00;
                    iA02 = AnonymousClass002.A02(jA01, i);
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54092Qoa.A00(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 7:
                    iHashCode = iA02 * 53;
                    zA0D = C54092Qoa.A01 ? C54092Qoa.A0D(obj, j) : C54092Qoa.A0E(obj, j);
                    Charset charset3 = AbstractC53327QCj.A00;
                    iFloatToIntBits = 1237;
                    if (zA0D) {
                        iFloatToIntBits = 1231;
                    }
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 8:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = ((String) C54092Qoa.A02(obj, j)).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 9:
                case 17:
                    iFloatToIntBits = iA02 * 53;
                    Object objA02 = C54092Qoa.A02(obj, j);
                    if (objA02 != null) {
                        iHashCode = objA02.hashCode();
                    }
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 10:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                case 34:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                case 36:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                case 44:
                case 45:
                case 46:
                case 47:
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                case 49:
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54092Qoa.A02(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 51:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    } else {
                        i = iA02 * 53;
                        dA00 = AbstractC50863Ofy.A01(C54092Qoa.A02(obj, j));
                        jA01 = Double.doubleToLongBits(dA00);
                        Charset charset22 = AbstractC53327QCj.A00;
                        iA02 = AnonymousClass002.A02(jA01, i);
                        break;
                    }
                case 52:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    } else {
                        iHashCode = iA02 * 53;
                        iFloatToIntBits = Float.floatToIntBits(C18N.A00(C54092Qoa.A02(obj, j)));
                        iA02 = iFloatToIntBits + iHashCode;
                        break;
                    }
                case 53:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA01 = AnonymousClass001.A07(C54092Qoa.A02(obj, j));
                    Charset charset222 = AbstractC53327QCj.A00;
                    iA02 = AnonymousClass002.A02(jA01, i);
                    break;
                case 54:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA01 = AnonymousClass001.A07(C54092Qoa.A02(obj, j));
                    Charset charset2222 = AbstractC53327QCj.A00;
                    iA02 = AnonymousClass002.A02(jA01, i);
                    break;
                case 55:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = AnonymousClass001.A01(C54092Qoa.A02(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA01 = AnonymousClass001.A07(C54092Qoa.A02(obj, j));
                    Charset charset22222 = AbstractC53327QCj.A00;
                    iA02 = AnonymousClass002.A02(jA01, i);
                    break;
                case 57:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = AnonymousClass001.A01(C54092Qoa.A02(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 58:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    } else {
                        iHashCode = iA02 * 53;
                        zA0D = AnonymousClass001.A1U(C54092Qoa.A02(obj, j));
                        Charset charset32 = AbstractC53327QCj.A00;
                        iFloatToIntBits = 1237;
                        if (zA0D) {
                        }
                        iA02 = iFloatToIntBits + iHashCode;
                        break;
                    }
                    break;
                case 59:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = ((String) C54092Qoa.A02(obj, j)).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 60:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54092Qoa.A02(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 61:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54092Qoa.A02(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 62:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = AnonymousClass001.A01(C54092Qoa.A02(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = AnonymousClass001.A01(C54092Qoa.A02(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 64:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = AnonymousClass001.A01(C54092Qoa.A02(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 65:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA01 = AnonymousClass001.A07(C54092Qoa.A02(obj, j));
                    Charset charset222222 = AbstractC53327QCj.A00;
                    iA02 = AnonymousClass002.A02(jA01, i);
                    break;
                case 66:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = AnonymousClass001.A01(C54092Qoa.A02(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 67:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA01 = AnonymousClass001.A07(C54092Qoa.A02(obj, j));
                    Charset charset2222222 = AbstractC53327QCj.A00;
                    iA02 = AnonymousClass002.A02(jA01, i);
                    break;
                case 68:
                    if (!A0G(obj, i6, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54092Qoa.A02(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
            }
            i2 += 3;
        }
    }

    @Override // p000X.InterfaceC55961RtH
    public final PMK DO0() {
        return new PMJ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0040, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0040 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55961RtH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void DOB(Object obj) {
        boolean zA0E;
        if (A0F(obj)) {
            if (obj instanceof PMK) {
                PMK pmk = (PMK) obj;
                pmk.zzd = (pmk.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
                pmk.zza = 0;
                pmk.zzd = Integer.MAX_VALUE;
            }
            int[] iArr = this.A06;
            for (int i = 0; i < iArr.length; i += 3) {
                int i2 = this.A06[i + 1];
                int i3 = (i2 >>> 20) & 255;
                long j = 1048575 & i2;
                if (i3 == 9) {
                    zA0E = A0E(i, obj);
                    if (zA0E) {
                        A09(i).DOB(A09.getObject(obj, j));
                    }
                } else if (i3 == 60 || i3 == 68) {
                    zA0E = A0G(obj, iArr[i], i);
                    if (zA0E) {
                    }
                } else {
                    switch (i3) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        case 34:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        case 36:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        case 49:
                            C55214Rce c55214Rce = (C55214Rce) ((Ry7) C54092Qoa.A02(obj, j));
                            if (c55214Rce.A01) {
                                c55214Rce.A01 = false;
                                break;
                            } else {
                                continue;
                            }
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            if (A09.getObject(obj, j) != null) {
                                throw AnonymousClass001.A0R("zzc");
                            }
                            continue;
                    }
                    if (zA0E) {
                    }
                }
            }
            C53993Qkp c53993Qkp = ((PMK) obj).zzc;
            if (c53993Qkp.A01) {
                c53993Qkp.A01 = false;
            }
        }
    }

    @Override // p000X.InterfaceC55961RtH
    public final void DOJ(Object obj, Object obj2) {
        int i;
        Object object;
        InterfaceC55961RtH interfaceC55961RtHA09;
        Object object2;
        if (!A0F(obj)) {
            throw AnonymousClass001.A0L("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
        if (obj2 == null) {
            throw null;
        }
        while (true) {
            int[] iArr = this.A06;
            if (i >= iArr.length) {
                AbstractC53643QUn.A00(obj, obj2);
                return;
            }
            int i2 = iArr[i + 1];
            int i3 = 1048575 & i2;
            int i4 = (i2 >>> 20) & 255;
            int i5 = iArr[i];
            long j = i3;
            switch (i4) {
                case 0:
                    if (A0E(i, obj2)) {
                        QRO qro = C54092Qoa.A00;
                        qro.A02(obj, j, qro.A00(obj2, j));
                        A0D(obj, i);
                    }
                case 1:
                    if (A0E(i, obj2)) {
                        QRO qro2 = C54092Qoa.A00;
                        qro2.A03(obj, j, qro2.A01(obj2, j));
                        A0D(obj, i);
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0E(i, obj2)) {
                        C54092Qoa.A08(obj, j, C54092Qoa.A01(obj2, j));
                        A0D(obj, i);
                    }
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (A0E(i, obj2)) {
                        C54092Qoa.A07(obj, j, C54092Qoa.A00(obj2, j));
                        A0D(obj, i);
                    }
                case 7:
                    if (A0E(i, obj2)) {
                        if (C54092Qoa.A01) {
                            C54092Qoa.A0A(obj, j, C54092Qoa.A0D(obj2, j));
                        } else {
                            C54092Qoa.A0B(obj, j, C54092Qoa.A0E(obj2, j));
                        }
                        A0D(obj, i);
                    }
                case 8:
                case 10:
                    if (A0E(i, obj2)) {
                        C54092Qoa.A09(obj, j, C54092Qoa.A02(obj2, j));
                        A0D(obj, i);
                    }
                case 9:
                case 17:
                    if (A0E(i, obj2)) {
                        int i6 = this.A06[i + 1] & 1048575;
                        Unsafe unsafe = A09;
                        long j2 = i6;
                        object = unsafe.getObject(obj2, j2);
                        if (object == null) {
                            throw AbstractC50867Og2.A0T(obj2, this.A06, i);
                        }
                        interfaceC55961RtHA09 = A09(i);
                        if (A0E(i, obj)) {
                            object2 = unsafe.getObject(obj, j2);
                            if (!A0F(object2)) {
                                PMK pmkDO0 = interfaceC55961RtHA09.DO0();
                                interfaceC55961RtHA09.DOJ(pmkDO0, object2);
                                unsafe.putObject(obj, j2, pmkDO0);
                                object2 = pmkDO0;
                            }
                            interfaceC55961RtHA09.DOJ(object2, object);
                        } else {
                            if (A0F(object)) {
                                PMK pmkDO02 = interfaceC55961RtHA09.DO0();
                                interfaceC55961RtHA09.DOJ(pmkDO02, object);
                                unsafe.putObject(obj, j2, pmkDO02);
                            } else {
                                unsafe.putObject(obj, j2, object);
                            }
                            A0D(obj, i);
                        }
                    } else {
                        continue;
                    }
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                case 34:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                case 36:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                case 44:
                case 45:
                case 46:
                case 47:
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                case 49:
                    Ry7 ry7DO1 = (Ry7) C54092Qoa.A02(obj, j);
                    List list = (List) C54092Qoa.A02(obj2, j);
                    int size = ry7DO1.size();
                    int size2 = list.size();
                    if (size > 0) {
                        if (size2 > 0) {
                            if (!((C55214Rce) ry7DO1).A01) {
                                ry7DO1 = ry7DO1.DO1(size2 + size);
                            }
                            ry7DO1.addAll(list);
                        }
                        list = ry7DO1;
                    }
                    C54092Qoa.A09(obj, j, list);
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    QTT qtt = AbstractC53643QUn.A00;
                    C54092Qoa.A02(obj, j);
                    C54092Qoa.A02(obj2, j);
                    throw AnonymousClass001.A0R("isEmpty");
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                case 57:
                case 58:
                case 59:
                    i = A0G(obj2, i5, i) ? 0 : i + 3;
                    C54092Qoa.A09(obj, j, C54092Qoa.A02(obj2, j));
                    C54092Qoa.A07(obj, this.A06[i + 2] & 1048575, i5);
                case 60:
                case 68:
                    i5 = iArr[i];
                    if (A0G(obj2, i5, i)) {
                        int i7 = this.A06[i + 1] & 1048575;
                        Unsafe unsafe2 = A09;
                        long j3 = i7;
                        object = unsafe2.getObject(obj2, j3);
                        if (object == null) {
                            throw AbstractC50867Og2.A0T(obj2, iArr, i);
                        }
                        interfaceC55961RtHA09 = A09(i);
                        if (A0G(obj, i5, i)) {
                            object2 = unsafe2.getObject(obj, j3);
                            if (!A0F(object2)) {
                                PMK pmkDO03 = interfaceC55961RtHA09.DO0();
                                interfaceC55961RtHA09.DOJ(pmkDO03, object2);
                                unsafe2.putObject(obj, j3, pmkDO03);
                                object2 = pmkDO03;
                            }
                            interfaceC55961RtHA09.DOJ(object2, object);
                        } else {
                            if (A0F(object)) {
                                PMK pmkDO04 = interfaceC55961RtHA09.DO0();
                                interfaceC55961RtHA09.DOJ(pmkDO04, object);
                                unsafe2.putObject(obj, j3, pmkDO04);
                            } else {
                                unsafe2.putObject(obj, j3, object);
                            }
                            C54092Qoa.A07(obj, this.A06[i + 2] & 1048575, i5);
                        }
                    } else {
                        continue;
                    }
                case 61:
                case 62:
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!A0G(obj2, i5, i)) {
                    }
                    C54092Qoa.A09(obj, j, C54092Qoa.A02(obj2, j));
                    C54092Qoa.A07(obj, this.A06[i + 2] & 1048575, i5);
                default:
            }
        }
    }

    @Override // p000X.InterfaceC55961RtH
    public final void DOM(C53485QJo c53485QJo, Object obj, byte[] bArr, int i, int i2) throws C52142Pcq {
        A0H(c53485QJo, obj, bArr, i, i2, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0018 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0018 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55961RtH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean DOT(Object obj, Object obj2) {
        int i;
        long jDoubleToLongBits;
        long jDoubleToLongBits2;
        int i2;
        int iFloatToIntBits;
        boolean z;
        boolean zA0E;
        while (true) {
            int[] iArr = this.A06;
            if (i >= iArr.length) {
                return ((PMK) obj).zzc.equals(((PMK) obj2).zzc);
            }
            int i3 = iArr[i + 1];
            long j = i3 & 1048575;
            switch ((i3 >>> 20) & 255) {
                case 0:
                    if (A0E(i, obj) != A0E(i, obj2)) {
                        break;
                    } else {
                        QRO qro = C54092Qoa.A00;
                        jDoubleToLongBits = Double.doubleToLongBits(qro.A00(obj, j));
                        jDoubleToLongBits2 = Double.doubleToLongBits(qro.A00(obj2, j));
                        if (jDoubleToLongBits == jDoubleToLongBits2) {
                            break;
                        }
                    }
                case 1:
                    if (A0E(i, obj) != A0E(i, obj2)) {
                        break;
                    } else {
                        QRO qro2 = C54092Qoa.A00;
                        int iFloatToIntBits2 = Float.floatToIntBits(qro2.A01(obj, j));
                        iFloatToIntBits = Float.floatToIntBits(qro2.A01(obj2, j));
                        i2 = iFloatToIntBits2;
                        if (i2 != iFloatToIntBits) {
                            break;
                        }
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0E(i, obj) != A0E(i, obj2)) {
                        break;
                    } else {
                        jDoubleToLongBits = C54092Qoa.A01(obj, j);
                        jDoubleToLongBits2 = C54092Qoa.A01(obj2, j);
                        if (jDoubleToLongBits == jDoubleToLongBits2) {
                        }
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (A0E(i, obj) != A0E(i, obj2)) {
                        break;
                    } else {
                        int iA00 = C54092Qoa.A00(obj, j);
                        iFloatToIntBits = C54092Qoa.A00(obj2, j);
                        i2 = iA00;
                        if (i2 != iFloatToIntBits) {
                        }
                    }
                    break;
                case 7:
                    if (A0E(i, obj) != A0E(i, obj2)) {
                        break;
                    } else {
                        boolean z2 = C54092Qoa.A01;
                        int iA0D = z2 ? C54092Qoa.A0D(obj, j) : C54092Qoa.A0E(obj, j);
                        if (z2) {
                            iFloatToIntBits = C54092Qoa.A0D(obj2, j);
                            i2 = iA0D;
                        } else {
                            iFloatToIntBits = C54092Qoa.A0E(obj2, j);
                            i2 = iA0D;
                        }
                        if (i2 != iFloatToIntBits) {
                        }
                    }
                    break;
                case 8:
                case 9:
                case 10:
                case 17:
                    boolean zA0E2 = A0E(i, obj);
                    zA0E = A0E(i, obj2);
                    z = zA0E2;
                    if (z != zA0E) {
                        break;
                    }
                    Object objA02 = C54092Qoa.A02(obj, j);
                    Object objA022 = C54092Qoa.A02(obj2, j);
                    QTT qtt = AbstractC53643QUn.A00;
                    i = (objA02 == objA022 || (objA02 != null && objA02.equals(objA022))) ? i + 3 : 0;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                case 34:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                case 36:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                case 44:
                case 45:
                case 46:
                case 47:
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                case 49:
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    Object objA023 = C54092Qoa.A02(obj, j);
                    Object objA0222 = C54092Qoa.A02(obj2, j);
                    QTT qtt2 = AbstractC53643QUn.A00;
                    if (objA023 == objA0222) {
                        break;
                    } else {
                        continue;
                    }
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j2 = iArr[i + 2] & 1048575;
                    int iA002 = C54092Qoa.A00(obj, j2);
                    zA0E = C54092Qoa.A00(obj2, j2);
                    z = iA002;
                    if (z != zA0E) {
                    }
                    Object objA0232 = C54092Qoa.A02(obj, j);
                    Object objA02222 = C54092Qoa.A02(obj2, j);
                    QTT qtt22 = AbstractC53643QUn.A00;
                    if (objA0232 == objA02222) {
                    }
                    break;
                default:
            }
        }
    }
}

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
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* renamed from: X.RDv */
/* loaded from: classes10.dex */
public final class C54613RDv implements InterfaceC55988Rtp {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final QZA A04;
    public final AbstractC53983QkM A05;
    public final QTX A06;
    public final InterfaceC56188Rxm A07;
    public final C53272Q9y A08;
    public final C53784Qb8 A09;
    public final int[] A0A;
    public final int[] A0B;
    public final Object[] A0C;
    public static final int[] A0E = new int[0];
    public static final Unsafe A0D = C54095Qou.A09();

    public C54613RDv(QZA qza, AbstractC53983QkM abstractC53983QkM, QTX qtx, InterfaceC56188Rxm interfaceC56188Rxm, C53272Q9y c53272Q9y, C53784Qb8 c53784Qb8, int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, int i3, int i4) {
        this.A0A = iArr;
        this.A0C = objArr;
        this.A00 = i;
        this.A01 = i2;
        this.A0B = iArr2;
        this.A02 = i3;
        this.A03 = i4;
        this.A08 = c53272Q9y;
        this.A05 = abstractC53983QkM;
        this.A09 = c53784Qb8;
        this.A04 = qza;
        this.A07 = interfaceC56188Rxm;
        this.A06 = qtx;
    }

    public static double A00(Object obj, long j) {
        return AbstractC50863Ofy.A01(C54095Qou.A06(obj, j));
    }

    public static float A01(Object obj, long j) {
        return C18N.A00(C54095Qou.A06(obj, j));
    }

    public static int A02(int i) {
        return (i >>> 20) & 255;
    }

    private final int A03(int i) {
        return this.A0A[i + 2];
    }

    private final int A04(int i) {
        return this.A0A[i + 1];
    }

    private final int A05(int i, int i2) {
        int[] iArr = this.A0A;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public static int A06(C53687QWv c53687QWv, InterfaceC56207RyB interfaceC56207RyB, InterfaceC55988Rtp interfaceC55988Rtp, byte[] bArr, int i, int i2, int i3) throws Pd6 {
        int iA0B;
        do {
            iA0B = A0B(c53687QWv, interfaceC55988Rtp, bArr, i2, i3);
            interfaceC56207RyB.add(c53687QWv.A02);
            if (iA0B >= i3) {
                break;
            }
            i2 = A0F(c53687QWv, bArr, iA0B);
        } while (i == c53687QWv.A00);
        return iA0B;
    }

    public static int A07(C53687QWv c53687QWv, InterfaceC56207RyB interfaceC56207RyB, byte[] bArr, int i) throws Pd6 {
        C51901PMi c51901PMi = (C51901PMi) interfaceC56207RyB;
        int iA0F = A0F(c53687QWv, bArr, i);
        int i2 = c53687QWv.A00 + iA0F;
        while (iA0F < i2) {
            iA0F = A0F(c53687QWv, bArr, iA0F);
            c51901PMi.A05(c53687QWv.A00);
        }
        if (iA0F == i2) {
            return iA0F;
        }
        throw Pd6.A05();
    }

    public static int A08(C53687QWv c53687QWv, InterfaceC56207RyB interfaceC56207RyB, byte[] bArr, int i, int i2, int i3) {
        int iA0F;
        C51901PMi c51901PMi = (C51901PMi) interfaceC56207RyB;
        do {
            iA0F = A0F(c53687QWv, bArr, i2);
            c51901PMi.A05(c53687QWv.A00);
            if (iA0F >= i3) {
                break;
            }
            i2 = A0F(c53687QWv, bArr, iA0F);
        } while (i == c53687QWv.A00);
        return iA0F;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0010 A[PHI: r4 r5
      0x0010: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:15:0x0006, B:17:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x0010: PHI (r5v1 int) = (r5v0 int), (r5v3 int) binds: [B:15:0x0006, B:17:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A09(C53687QWv c53687QWv, InterfaceC55988Rtp interfaceC55988Rtp, Object obj, byte[] bArr, int i, int i2) throws Pd6 {
        int iA0H = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iA0H = A0H(c53687QWv, bArr, i3, iA0H);
            i3 = c53687QWv.A00;
            if (i3 >= 0) {
                if (i3 <= i2 - iA0H) {
                    int i4 = i3 + iA0H;
                    interfaceC55988Rtp.DOU(c53687QWv, obj, bArr, iA0H, i4);
                    c53687QWv.A02 = obj;
                    return i4;
                }
            }
        }
        throw Pd6.A05();
    }

    public static int A0A(C53687QWv c53687QWv, InterfaceC55988Rtp interfaceC55988Rtp, Object obj, byte[] bArr, int i, int i2, int i3) throws Pd6 {
        int iA0n = ((C54613RDv) interfaceC55988Rtp).A0n(c53687QWv, obj, bArr, i, i2, i3);
        c53687QWv.A02 = obj;
        return iA0n;
    }

    public static int A0B(C53687QWv c53687QWv, InterfaceC55988Rtp interfaceC55988Rtp, byte[] bArr, int i, int i2) throws Pd6 {
        PNC pncDO7 = interfaceC55988Rtp.DO7();
        int iA09 = A09(c53687QWv, interfaceC55988Rtp, pncDO7, bArr, i, i2);
        interfaceC55988Rtp.DOI(pncDO7);
        c53687QWv.A02 = pncDO7;
        return iA09;
    }

    public static int A0C(C53687QWv c53687QWv, InterfaceC55988Rtp interfaceC55988Rtp, byte[] bArr, int i, int i2, int i3) {
        PNC pncDO7 = interfaceC55988Rtp.DO7();
        int iA0A = A0A(c53687QWv, interfaceC55988Rtp, pncDO7, bArr, i, i2, i3);
        interfaceC55988Rtp.DOI(pncDO7);
        c53687QWv.A02 = pncDO7;
        return iA0A;
    }

    public static int A0D(C53687QWv c53687QWv, C54067Qna c54067Qna, byte[] bArr, int i, int i2, int i3) throws Pd6 {
        int iA0F = i2;
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int iA0G = A0G(c53687QWv, bArr, i2);
                c54067Qna.A08(i, Long.valueOf(c53687QWv.A01));
                return iA0G;
            }
            if (i4 == 1) {
                c54067Qna.A08(i, Long.valueOf(A0L(bArr, i2)));
                return i2 + 8;
            }
            if (i4 == 2) {
                int iA0F2 = A0F(c53687QWv, bArr, i2);
                int i5 = c53687QWv.A00;
                if (i5 < 0) {
                    throw Pd6.A03();
                }
                if (i5 > bArr.length - iA0F2) {
                    throw Pd6.A05();
                }
                c54067Qna.A08(i, i5 == 0 ? RKT.A00 : RKT.A01(bArr, iA0F2, i5));
                return iA0F2 + i5;
            }
            if (i4 == 3) {
                int i6 = (i & (-8)) | 4;
                C54067Qna c54067QnaA01 = C54067Qna.A01();
                int i7 = 0;
                while (iA0F < i3) {
                    iA0F = A0F(c53687QWv, bArr, iA0F);
                    i7 = c53687QWv.A00;
                    if (i7 == i6) {
                        break;
                    }
                    iA0F = A0D(c53687QWv, c54067QnaA01, bArr, i7, iA0F, i3);
                }
                if (iA0F > i3 || i7 != i6) {
                    throw Pd6.A04();
                }
                c54067Qna.A08(i, c54067QnaA01);
                return iA0F;
            }
            if (i4 == 5) {
                c54067Qna.A08(i, Integer.valueOf(A0J(bArr, i2)));
                return i2 + 4;
            }
        }
        throw Pd6.A01();
    }

    public static int A0E(C53687QWv c53687QWv, byte[] bArr, int i) throws Pd6 {
        int iA0F = A0F(c53687QWv, bArr, i);
        int i2 = c53687QWv.A00;
        if (i2 < 0) {
            throw Pd6.A03();
        }
        if (i2 > bArr.length - iA0F) {
            throw Pd6.A05();
        }
        if (i2 == 0) {
            c53687QWv.A02 = RKT.A00;
            return iA0F;
        }
        c53687QWv.A02 = RKT.A01(bArr, iA0F, i2);
        return iA0F + i2;
    }

    public static int A0F(C53687QWv c53687QWv, byte[] bArr, int i) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return A0H(c53687QWv, bArr, b, i2);
        }
        c53687QWv.A00 = b;
        return i2;
    }

    public static int A0G(C53687QWv c53687QWv, byte[] bArr, int i) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            c53687QWv.A01 = j;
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
        c53687QWv.A01 = j2;
        return i3;
    }

    public static int A0H(C53687QWv c53687QWv, byte[] bArr, int i, int i2) {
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
                c53687QWv.A00 = i5;
                return i7;
            }
            i4 = i11 << 14;
            c53687QWv.A00 = i9 | i4;
            return i10;
        }
        i3 = i6 << 7;
        i5 = i8 | i3;
        c53687QWv.A00 = i5;
        return i7;
    }

    public static int A0I(Object obj, long j) {
        return AnonymousClass001.A01(C54095Qou.A06(obj, j));
    }

    public static int A0J(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static long A0K(Object obj, long j) {
        return AnonymousClass001.A07(C54095Qou.A06(obj, j));
    }

    public static long A0L(byte[] bArr, int i) {
        return AbstractC50867Og2.A0I(bArr, i);
    }

    private final InterfaceC55747Rnr A0M(int i) {
        int i2 = i / 3;
        return (InterfaceC55747Rnr) this.A0C[i2 + i2 + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C54613RDv A0N(QZA qza, AbstractC53983QkM abstractC53983QkM, QTX qtx, InterfaceC55882Rrd interfaceC55882Rrd, C53272Q9y c53272Q9y, C53784Qb8 c53784Qb8) {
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
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i11;
        Field fieldA0S;
        char cCharAt9;
        Object obj;
        Field fieldA0S2;
        Object obj2;
        Field fieldA0S3;
        char cCharAt10;
        char cCharAt11;
        char cCharAt12;
        int i12;
        char cCharAt13;
        if (!(interfaceC55882Rrd instanceof C54606RDo)) {
            throw null;
        }
        C54606RDo c54606RDo = (C54606RDo) interfaceC55882Rrd;
        String strA00 = c54606RDo.A00();
        int length = strA00.length();
        if (strA00.charAt(0) >= '\ud800') {
            int i13 = 1;
            while (true) {
                i = i13 + 1;
                if (strA00.charAt(i13) < '\ud800') {
                    break;
                }
                i13 = i;
            }
        } else {
            i = 1;
        }
        int i14 = i + 1;
        int iCharAt7 = strA00.charAt(i);
        if (iCharAt7 >= 55296) {
            int iA06 = iCharAt7 & 8191;
            int i15 = 13;
            while (true) {
                i12 = i14 + 1;
                cCharAt13 = strA00.charAt(i14);
                if (cCharAt13 < '\ud800') {
                    break;
                }
                iA06 = AbstractC50863Ofy.A06(cCharAt13, i15, iA06);
                i15 += 13;
                i14 = i12;
            }
            iCharAt7 = iA06 | (cCharAt13 << i15);
            i14 = i12;
        }
        if (iCharAt7 == 0) {
            iArr = A0E;
            iCharAt = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i2 = 0;
            iCharAt6 = 0;
        } else {
            int i16 = i14 + 1;
            iCharAt = strA00.charAt(i14);
            if (iCharAt >= 55296) {
                int iA062 = iCharAt & 8191;
                int i17 = 13;
                while (true) {
                    i10 = i16 + 1;
                    cCharAt8 = strA00.charAt(i16);
                    if (cCharAt8 < '\ud800') {
                        break;
                    }
                    iA062 = AbstractC50863Ofy.A06(cCharAt8, i17, iA062);
                    i17 += 13;
                    i16 = i10;
                }
                iCharAt = iA062 | (cCharAt8 << i17);
                i16 = i10;
            }
            int i18 = i16 + 1;
            int iCharAt8 = strA00.charAt(i16);
            if (iCharAt8 >= 55296) {
                int iA063 = iCharAt8 & 8191;
                int i19 = 13;
                while (true) {
                    i9 = i18 + 1;
                    cCharAt7 = strA00.charAt(i18);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    iA063 = AbstractC50863Ofy.A06(cCharAt7, i19, iA063);
                    i19 += 13;
                    i18 = i9;
                }
                iCharAt8 = iA063 | (cCharAt7 << i19);
                i18 = i9;
            }
            int i20 = i18 + 1;
            iCharAt2 = strA00.charAt(i18);
            if (iCharAt2 >= 55296) {
                int iA064 = iCharAt2 & 8191;
                int i21 = 13;
                while (true) {
                    i8 = i20 + 1;
                    cCharAt6 = strA00.charAt(i20);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    iA064 = AbstractC50863Ofy.A06(cCharAt6, i21, iA064);
                    i21 += 13;
                    i20 = i8;
                }
                iCharAt2 = iA064 | (cCharAt6 << i21);
                i20 = i8;
            }
            int i22 = i20 + 1;
            iCharAt3 = strA00.charAt(i20);
            if (iCharAt3 >= 55296) {
                int iA065 = iCharAt3 & 8191;
                int i23 = 13;
                while (true) {
                    i7 = i22 + 1;
                    cCharAt5 = strA00.charAt(i22);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    iA065 = AbstractC50863Ofy.A06(cCharAt5, i23, iA065);
                    i23 += 13;
                    i22 = i7;
                }
                iCharAt3 = iA065 | (cCharAt5 << i23);
                i22 = i7;
            }
            int i24 = i22 + 1;
            iCharAt4 = strA00.charAt(i22);
            if (iCharAt4 >= 55296) {
                int iA066 = iCharAt4 & 8191;
                int i25 = 13;
                while (true) {
                    i6 = i24 + 1;
                    cCharAt4 = strA00.charAt(i24);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    iA066 = AbstractC50863Ofy.A06(cCharAt4, i25, iA066);
                    i25 += 13;
                    i24 = i6;
                }
                iCharAt4 = iA066 | (cCharAt4 << i25);
                i24 = i6;
            }
            int i26 = i24 + 1;
            iCharAt5 = strA00.charAt(i24);
            if (iCharAt5 >= 55296) {
                int iA067 = iCharAt5 & 8191;
                int i27 = 13;
                while (true) {
                    i5 = i26 + 1;
                    cCharAt3 = strA00.charAt(i26);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    iA067 = AbstractC50863Ofy.A06(cCharAt3, i27, iA067);
                    i27 += 13;
                    i26 = i5;
                }
                iCharAt5 = iA067 | (cCharAt3 << i27);
                i26 = i5;
            }
            int i28 = i26 + 1;
            int iCharAt9 = strA00.charAt(i26);
            if (iCharAt9 >= 55296) {
                int iA068 = iCharAt9 & 8191;
                int i29 = 13;
                while (true) {
                    i4 = i28 + 1;
                    cCharAt2 = strA00.charAt(i28);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    iA068 = AbstractC50863Ofy.A06(cCharAt2, i29, iA068);
                    i29 += 13;
                    i28 = i4;
                }
                iCharAt9 = iA068 | (cCharAt2 << i29);
                i28 = i4;
            }
            i14 = i28 + 1;
            iCharAt6 = strA00.charAt(i28);
            if (iCharAt6 >= 55296) {
                int iA069 = iCharAt6 & 8191;
                int i30 = 13;
                while (true) {
                    i3 = i14 + 1;
                    cCharAt = strA00.charAt(i14);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    iA069 = AbstractC50863Ofy.A06(cCharAt, i30, iA069);
                    i30 += 13;
                    i14 = i3;
                }
                iCharAt6 = iA069 | (cCharAt << i30);
                i14 = i3;
            }
            i2 = iCharAt + iCharAt + iCharAt8;
            iArr = new int[iCharAt6 + iCharAt5 + iCharAt9];
        }
        Unsafe unsafe = A0D;
        Object[] objArrA01 = c54606RDo.A01();
        InterfaceC56188Rxm interfaceC56188RxmDNU = c54606RDo.DNU();
        Class<?> cls = interfaceC56188RxmDNU.getClass();
        int i31 = iCharAt6 + iCharAt5;
        int[] iArr2 = new int[iCharAt4 * 3];
        Object[] objArr = new Object[iCharAt4 + iCharAt4];
        int i32 = iCharAt6;
        int i33 = i31;
        int i34 = 0;
        int i35 = 0;
        while (i14 < length) {
            int i36 = i14 + 1;
            int iCharAt10 = strA00.charAt(i14);
            int i37 = i36;
            if (iCharAt10 >= 55296) {
                int iA0610 = iCharAt10 & 8191;
                int i38 = 13;
                while (true) {
                    i36++;
                    cCharAt12 = strA00.charAt(i37);
                    if (cCharAt12 < '\ud800') {
                        break;
                    }
                    iA0610 = AbstractC50863Ofy.A06(cCharAt12, i38, iA0610);
                    i38 += 13;
                    i37 = i36;
                }
                iCharAt10 = iA0610 | (cCharAt12 << i38);
            }
            int i39 = i36 + 1;
            int iCharAt11 = strA00.charAt(i36);
            if (iCharAt11 >= 55296) {
                int iA0611 = iCharAt11 & 8191;
                int i40 = i39;
                int i41 = 13;
                while (true) {
                    i39++;
                    cCharAt11 = strA00.charAt(i40);
                    if (cCharAt11 < '\ud800') {
                        break;
                    }
                    iA0611 = AbstractC50863Ofy.A06(cCharAt11, i41, iA0611);
                    i41 += 13;
                    i40 = i39;
                }
                iCharAt11 = iA0611 | (cCharAt11 << i41);
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i35] = i34;
                i35++;
            }
            int i42 = iCharAt11 & 255;
            int i43 = iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            if (i42 >= 51) {
                i14 = i39 + 1;
                int iCharAt12 = strA00.charAt(i39);
                if (iCharAt12 >= 55296) {
                    int iA0612 = iCharAt12 & 8191;
                    int i44 = 13;
                    while (true) {
                        int i45 = i14;
                        i14++;
                        cCharAt10 = strA00.charAt(i45);
                        if (cCharAt10 < '\ud800') {
                            break;
                        }
                        iA0612 = AbstractC50863Ofy.A06(cCharAt10, i44, iA0612);
                        i44 += 13;
                    }
                    iCharAt12 = iA0612 | (cCharAt10 << i44);
                }
                int i46 = i42 - 51;
                if (i46 == 9 || i46 == 17) {
                    int i47 = i34 / 3;
                    objArr[i47 + i47 + 1] = objArrA01[i2];
                    i2++;
                    int i48 = iCharAt12 + iCharAt12;
                    obj = objArrA01[i48];
                    if (obj instanceof Field) {
                        fieldA0S2 = A0S(cls, (String) obj);
                        objArrA01[i48] = fieldA0S2;
                    } else {
                        fieldA0S2 = (Field) obj;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0S2);
                    int i49 = i48 + 1;
                    obj2 = objArrA01[i49];
                    if (obj2 instanceof Field) {
                        fieldA0S3 = A0S(cls, (String) obj2);
                        objArrA01[i49] = fieldA0S3;
                    } else {
                        fieldA0S3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0S3);
                    i11 = 0;
                } else {
                    if (i46 == 12) {
                        if (c54606RDo.DNt() != 1 && i43 == 0) {
                            i43 = 0;
                        }
                    }
                    int i482 = iCharAt12 + iCharAt12;
                    obj = objArrA01[i482];
                    if (obj instanceof Field) {
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0S2);
                    int i492 = i482 + 1;
                    obj2 = objArrA01[i492];
                    if (obj2 instanceof Field) {
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0S3);
                    i11 = 0;
                }
            } else {
                int i50 = i2 + 1;
                Field fieldA0S4 = A0S(cls, (String) objArrA01[i2]);
                if (i42 == 9 || i42 == 17) {
                    int i51 = i34 / 3;
                    objArr[i51 + i51 + 1] = fieldA0S4.getType();
                } else if (i42 == 27 || i42 == 49) {
                    int i52 = i34 / 3;
                    objArr[i52 + i52 + 1] = objArrA01[i50];
                    i50++;
                } else {
                    if (i42 == 12 || i42 == 30 || i42 == 44) {
                        if (c54606RDo.DNt() == 1 || i43 != 0) {
                        }
                    } else if (i42 == 50) {
                        int i53 = i50 + 1;
                        int i54 = i32 + 1;
                        iArr[i32] = i34;
                        int i55 = i34 / 3;
                        int i56 = i55 + i55;
                        objArr[i56] = objArrA01[i50];
                        if (i43 != 0) {
                            i50 = i53 + 1;
                            objArr[i56 + 1] = objArrA01[i53];
                            i32 = i54;
                        } else {
                            i50 = i53;
                            i32 = i54;
                        }
                    }
                    i43 = 0;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0S4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) == 0 || i42 > 17) {
                    i14 = i39;
                    i11 = 0;
                    if (i42 >= 18 && i42 <= 49) {
                        iArr[i33] = iObjectFieldOffset;
                        i33++;
                    }
                } else {
                    int i57 = i39 + 1;
                    int iCharAt13 = strA00.charAt(i39);
                    if (iCharAt13 >= 55296) {
                        int iA0613 = iCharAt13 & 8191;
                        int i58 = 13;
                        while (true) {
                            i14 = i57 + 1;
                            cCharAt9 = strA00.charAt(i57);
                            if (cCharAt9 < '\ud800') {
                                break;
                            }
                            iA0613 = AbstractC50863Ofy.A06(cCharAt9, i58, iA0613);
                            i58 += 13;
                            i57 = i14;
                        }
                        iCharAt13 = iA0613 | (cCharAt9 << i58);
                    } else {
                        i14 = i57;
                    }
                    int i59 = iCharAt + iCharAt + (iCharAt13 / 32);
                    Object obj3 = objArrA01[i59];
                    if (obj3 instanceof Field) {
                        fieldA0S = (Field) obj3;
                    } else {
                        fieldA0S = A0S(cls, (String) obj3);
                        objArrA01[i59] = fieldA0S;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0S);
                    i11 = iCharAt13 % 32;
                }
                i2 = i50;
            }
            int i60 = i34 + 1;
            iArr2[i34] = iCharAt10;
            int i61 = i60 + 1;
            int i62 = (iCharAt11 & 512) != 0 ? Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION : 0;
            int i63 = (iCharAt11 & 256) != 0 ? 268435456 : 0;
            int i64 = 0;
            if (i43 != 0) {
                i64 = Integer.MIN_VALUE;
            }
            iArr2[i60] = iObjectFieldOffset | i63 | i62 | i64 | (i42 << 20);
            i34 = i61 + 1;
            iArr2[i61] = (i11 << 20) | iObjectFieldOffset2;
        }
        return new C54613RDv(qza, abstractC53983QkM, qtx, interfaceC56188RxmDNU, c53272Q9y, c53784Qb8, iArr2, iArr, objArr, iCharAt2, iCharAt3, iCharAt6, i31);
    }

    private final InterfaceC55988Rtp A0O(int i) {
        Object[] objArr = this.A0C;
        int i2 = i / 3;
        int i3 = i2 + i2;
        InterfaceC55988Rtp interfaceC55988Rtp = (InterfaceC55988Rtp) objArr[i3];
        if (interfaceC55988Rtp != null) {
            return interfaceC55988Rtp;
        }
        InterfaceC55988Rtp interfaceC55988RtpA01 = C53889Qi4.A00().A01((Class) objArr[i3 + 1]);
        objArr[i3] = interfaceC55988RtpA01;
        return interfaceC55988RtpA01;
    }

    public static C54067Qna A0P(Object obj) {
        PNC pnc = (PNC) obj;
        C54067Qna c54067Qna = pnc.zzc;
        if (c54067Qna != C54067Qna.A00()) {
            return c54067Qna;
        }
        C54067Qna c54067QnaA01 = C54067Qna.A01();
        pnc.zzc = c54067QnaA01;
        return c54067QnaA01;
    }

    private final Object A0Q(int i, int i2, Object obj) {
        InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(i2);
        if (!A0k(obj, i, i2)) {
            return interfaceC55988RtpA0O.DO7();
        }
        Object object = A0D.getObject(obj, AbstractC50863Ofy.A0H(A04(i2)));
        if (A0j(object)) {
            return object;
        }
        PNC pncDO7 = interfaceC55988RtpA0O.DO7();
        if (object == null) {
            return pncDO7;
        }
        interfaceC55988RtpA0O.DOL(pncDO7, object);
        return pncDO7;
    }

    private final Object A0R(Object obj, int i) {
        InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(i);
        int iA04 = A04(i) & 1048575;
        if (!A0g(i, obj)) {
            return interfaceC55988RtpA0O.DO7();
        }
        Object object = A0D.getObject(obj, iA04);
        if (A0j(object)) {
            return object;
        }
        PNC pncDO7 = interfaceC55988RtpA0O.DO7();
        if (object == null) {
            return pncDO7;
        }
        interfaceC55988RtpA0O.DOL(pncDO7, object);
        return pncDO7;
    }

    public static Field A0S(Class cls, String str) {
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

    private final void A0T(int i, int i2, Object obj) {
        C54095Qou.A0H(obj, AbstractC50863Ofy.A0H(A03(i2)), i);
    }

    private final void A0U(int i, int i2, Object obj, Object obj2) {
        A0D.putObject(obj, AbstractC50863Ofy.A0H(A04(i2)), obj2);
        A0T(i, i2, obj);
    }

    private final void A0V(int i, Object obj, Object obj2) {
        if (A0g(i, obj2)) {
            int iA04 = A04(i) & 1048575;
            Unsafe unsafe = A0D;
            long j = iA04;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw AbstractC50867Og2.A0T(obj2, this.A0A, i);
            }
            InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(i);
            if (!A0g(i, obj)) {
                if (A0j(object)) {
                    PNC pncDO7 = interfaceC55988RtpA0O.DO7();
                    interfaceC55988RtpA0O.DOL(pncDO7, object);
                    unsafe.putObject(obj, j, pncDO7);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                A0Z(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!A0j(object2)) {
                PNC pncDO72 = interfaceC55988RtpA0O.DO7();
                interfaceC55988RtpA0O.DOL(pncDO72, object2);
                unsafe.putObject(obj, j, pncDO72);
                object2 = pncDO72;
            }
            interfaceC55988RtpA0O.DOL(object2, object);
        }
    }

    private final void A0W(int i, Object obj, Object obj2) {
        int[] iArr = this.A0A;
        int i2 = iArr[i];
        if (A0k(obj2, i2, i)) {
            int iA04 = A04(i) & 1048575;
            Unsafe unsafe = A0D;
            long j = iA04;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw AbstractC50867Og2.A0T(obj2, iArr, i);
            }
            InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(i);
            if (!A0k(obj, i2, i)) {
                if (A0j(object)) {
                    PNC pncDO7 = interfaceC55988RtpA0O.DO7();
                    interfaceC55988RtpA0O.DOL(pncDO7, object);
                    unsafe.putObject(obj, j, pncDO7);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                A0T(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!A0j(object2)) {
                PNC pncDO72 = interfaceC55988RtpA0O.DO7();
                interfaceC55988RtpA0O.DOL(pncDO72, object2);
                unsafe.putObject(obj, j, pncDO72);
                object2 = pncDO72;
            }
            interfaceC55988RtpA0O.DOL(object2, object);
        }
    }

    public static final void A0X(InterfaceC56031Rud interfaceC56031Rud, Object obj, int i) {
        if (obj instanceof String) {
            interfaceC56031Rud.DNL(i, (String) obj);
        } else {
            interfaceC56031Rud.DO5((RKT) obj, i);
        }
    }

    public static void A0Y(Object obj) {
        if (!A0j(obj)) {
            throw AnonymousClass001.A0L("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void A0Z(Object obj, int i) {
        int iA03 = A03(i);
        long j = 1048575 & iA03;
        if (j != 1048575) {
            C54095Qou.A0H(obj, j, (1 << (iA03 >>> 20)) | C54095Qou.A03(obj, j));
        }
    }

    private final void A0a(Object obj, int i, Object obj2) {
        A0D.putObject(obj, AbstractC50863Ofy.A0H(A04(i)), obj2);
        A0Z(obj, i);
    }

    public static /* bridge */ /* synthetic */ void A0b(char[] cArr, byte b, byte b2, byte b3, byte b4, int i) throws Pd6 {
        if (A0e(b2) || AbstractC50864Ofz.A03(b, b2) != 0 || A0e(b3) || A0e(b4)) {
            throw Pd6.A02();
        }
        AbstractC50865Og0.A1G(((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6), b4 & 63, cArr, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* bridge */ /* synthetic */ void A0c(char[] cArr, byte b, byte b2, byte b3, int i) throws Pd6 {
        if (!A0e(b2)) {
            if (b == -32) {
                if (b2 >= -96) {
                    b = -32;
                    if (!A0e(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                }
            } else if (b != -19) {
                if (!A0e(b3)) {
                }
            } else if (b2 < -96) {
                b = -19;
                if (!A0e(b3)) {
                }
            }
        }
        throw Pd6.A02();
    }

    public static /* bridge */ /* synthetic */ void A0d(char[] cArr, byte b, byte b2, int i) throws Pd6 {
        if (b < -62 || A0e(b2)) {
            throw Pd6.A02();
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    public static boolean A0e(byte b) {
        return b > -65;
    }

    public static /* bridge */ /* synthetic */ boolean A0f(byte b) {
        return b >= 0;
    }

    private final boolean A0g(int i, Object obj) {
        int iA03 = A03(i);
        long j = iA03 & 1048575;
        if (j == 1048575) {
            int iA04 = A04(i);
            long j2 = 1048575 & iA04;
            switch (A02(iA04)) {
                case 0:
                    if (Double.doubleToRawLongBits(C54095Qou.A00(obj, j2)) != 0) {
                        return true;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C54095Qou.A01(obj, j2)) != 0) {
                        return true;
                    }
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (C54095Qou.A04(obj, j2) != 0) {
                        return true;
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (C54095Qou.A03(obj, j2) != 0) {
                        return true;
                    }
                    break;
                case 7:
                    return C54095Qou.A0R(obj, j2);
                case 8:
                    Object objA06 = C54095Qou.A06(obj, j2);
                    if (objA06 instanceof String) {
                        if (!((String) objA06).isEmpty()) {
                            return true;
                        }
                    } else {
                        if (!(objA06 instanceof RKT)) {
                            throw AbstractC50863Ofy.A0f();
                        }
                        if (!RKT.A00.equals(objA06)) {
                            return true;
                        }
                    }
                    break;
                case 9:
                case 17:
                    if (C54095Qou.A06(obj, j2) != null) {
                        return true;
                    }
                    break;
                case 10:
                    if (!RKT.A00.equals(C54095Qou.A06(obj, j2))) {
                        return true;
                    }
                    break;
                default:
                    throw AbstractC50863Ofy.A0f();
            }
        } else {
            if ((C54095Qou.A03(obj, j) & (1 << (iA03 >>> 20))) != 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean A0h(int i, Object obj, Object obj2) {
        return A0g(i, obj) == A0g(i, obj2);
    }

    public static boolean A0i(InterfaceC55988Rtp interfaceC55988Rtp, Object obj, int i) {
        return interfaceC55988Rtp.DOe(C54095Qou.A06(obj, AbstractC50863Ofy.A0H(i)));
    }

    public static boolean A0j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof PNC) {
            return ((PNC) obj).A0R();
        }
        return true;
    }

    private final boolean A0k(Object obj, int i, int i2) {
        return C54095Qou.A03(obj, AbstractC50863Ofy.A0H(A03(i2))) == i;
    }

    private final boolean A0l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? A0g(i, obj) : (i3 & i4) != 0;
    }

    public static boolean A0m(Object obj, long j) {
        return AnonymousClass001.A1U(C54095Qou.A06(obj, j));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:943:0x07b6, code lost:
    
        throw p000X.Pd6.A03();
     */
    /* JADX WARN: Code restructure failed: missing block: B:945:0x07bb, code lost:
    
        throw p000X.Pd6.A02();
     */
    /* JADX WARN: Code restructure failed: missing block: B:947:0x07c0, code lost:
    
        throw p000X.Pd6.A03();
     */
    /* JADX WARN: Code restructure failed: missing block: B:959:0x07da, code lost:
    
        throw p000X.Pd6.A05();
     */
    /* JADX WARN: Removed duplicated region for block: B:1006:0x05cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:551:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x01d2 A[PHI: r8
      0x01d2: PHI (r8v29 int) = (r8v28 int), (r8v31 int) binds: [B:623:0x01c6, B:590:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:851:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:921:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:924:0x0759 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:979:0x07d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:988:0x05e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:991:0x07d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:995:0x074b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A0n(C53687QWv c53687QWv, Object obj, byte[] bArr, int i, int i2, int i3) throws Pd6 {
        int i4;
        int i5;
        int i6;
        int i7;
        Object objValueOf;
        Object objValueOf2;
        Object objA0Q;
        Object objValueOf3;
        int iA00;
        int iA0J;
        int i8;
        int iA0D = i;
        A0Y(obj);
        Unsafe unsafe = A0D;
        int i9 = 0;
        int i10 = -1;
        int iA05 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (true) {
            if (iA0D < i2) {
                int iA0H = iA0D + 1;
                i11 = bArr[iA0D];
                if (i11 < 0) {
                    iA0H = A0H(c53687QWv, bArr, i11, iA0H);
                    i11 = c53687QWv.A00;
                }
                int i14 = i11 >>> 3;
                if (i14 > i10) {
                    int i15 = iA05 / 3;
                    if (i14 < this.A00 || i14 > this.A01) {
                        i4 = i13;
                        i5 = i11;
                        if (i5 == i3 || i3 == 0) {
                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                            iA05 = i9;
                            i10 = i14;
                            i13 = i4;
                            i9 = 0;
                        } else {
                            iA0D = iA0H;
                            i13 = i4;
                        }
                    } else {
                        iA05 = A05(i14, i15);
                        if (iA05 == -1) {
                            int i16 = i11 & 7;
                            int[] iArr = this.A0A;
                            int i17 = iArr[iA05 + 1];
                            int iA02 = A02(i17);
                            long j = i17 & 1048575;
                            String strA0v = "";
                            if (iA02 <= 17) {
                                int i18 = iArr[iA05 + 2];
                                int i19 = 1 << (i18 >>> 20);
                                i4 = i18 & 1048575;
                                int i20 = i13;
                                if (i4 != i20) {
                                    if (i20 != 1048575) {
                                        unsafe.putInt(obj, i20, i12);
                                    }
                                    i12 = i4 == 1048575 ? 0 : unsafe.getInt(obj, i4);
                                } else {
                                    i4 = i20;
                                }
                                switch (iA02) {
                                    case 0:
                                        if (i16 == 1) {
                                            iA0D = iA0H + 8;
                                            i12 |= i19;
                                            C54095Qou.A0F(obj, j, Double.longBitsToDouble(A0L(bArr, iA0H)));
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i16 == 5) {
                                            iA0D = iA0H + 4;
                                            i12 |= i19;
                                            C54095Qou.A0G(obj, j, Float.intBitsToFloat(A0J(bArr, iA0H)));
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 2:
                                    case 3:
                                        if (i16 == 0) {
                                            i12 |= i19;
                                            iA0D = A0G(c53687QWv, bArr, iA0H);
                                            unsafe.putLong(obj, j, c53687QWv.A01);
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 4:
                                    case 11:
                                        if (i16 == 0) {
                                            i12 |= i19;
                                            iA0D = A0F(c53687QWv, bArr, iA0H);
                                            iA0J = c53687QWv.A00;
                                            unsafe.putInt(obj, j, iA0J);
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 5:
                                    case 14:
                                        if (i16 == 1) {
                                            iA0D = iA0H + 8;
                                            unsafe.putLong(obj, j, A0L(bArr, iA0H));
                                            i12 = i19 | i12;
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 6:
                                    case 13:
                                        if (i16 == 5) {
                                            iA0D = iA0H + 4;
                                            i12 |= i19;
                                            iA0J = A0J(bArr, iA0H);
                                            unsafe.putInt(obj, j, iA0J);
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 7:
                                        if (i16 == 0) {
                                            i12 |= i19;
                                            iA0D = A0G(c53687QWv, bArr, iA0H);
                                            C54095Qou.A0K(obj, j, AnonymousClass001.A1N((c53687QWv.A01 > 0L ? 1 : (c53687QWv.A01 == 0L ? 0 : -1))));
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 8:
                                        if (i16 == 2) {
                                            int i21 = i17 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                                            iA0D = A0F(c53687QWv, bArr, iA0H);
                                            if (i21 != 0) {
                                                int i22 = c53687QWv.A00;
                                                if (i22 >= 0) {
                                                    i12 |= i19;
                                                    if (i22 != 0) {
                                                        QZB qzb = AbstractC54026QmW.A00;
                                                        int length = bArr.length;
                                                        if ((((length - iA0D) - i22) | iA0D | i22) < 0) {
                                                            throw AbstractC50866Og1.A0g("buffer length=%d, index=%d, size=%d", AbstractC44815L6u.A1Z(Integer.valueOf(length), iA0D, i22));
                                                        }
                                                        int i23 = iA0D + i22;
                                                        char[] cArr = new char[i22];
                                                        int i24 = 0;
                                                        while (iA0D < i23) {
                                                            byte b = bArr[iA0D];
                                                            if (A0f(b)) {
                                                                iA0D++;
                                                                cArr[i24] = (char) b;
                                                                i24++;
                                                            } else {
                                                                while (iA0D < i23) {
                                                                    int i25 = iA0D + 1;
                                                                    byte b2 = bArr[iA0D];
                                                                    if (A0f(b2)) {
                                                                        int i26 = i24 + 1;
                                                                        cArr[i24] = (char) b2;
                                                                        iA0D = i25;
                                                                        while (true) {
                                                                            i24 = i26;
                                                                            if (iA0D < i23) {
                                                                                byte b3 = bArr[iA0D];
                                                                                if (A0f(b3)) {
                                                                                    iA0D++;
                                                                                    i26++;
                                                                                    cArr[i24] = (char) b3;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (b2 >= -32) {
                                                                        if (b2 >= -16) {
                                                                            if (i25 >= i23 - 2) {
                                                                                break;
                                                                            } else {
                                                                                int i27 = i25 + 1;
                                                                                byte b4 = bArr[i25];
                                                                                int i28 = i27 + 1;
                                                                                byte b5 = bArr[i27];
                                                                                iA0D = i28 + 1;
                                                                                A0b(cArr, b2, b4, b5, bArr[i28], i24);
                                                                                i24 += 2;
                                                                            }
                                                                        } else if (i25 >= i23 - 1) {
                                                                            break;
                                                                        } else {
                                                                            i8 = i24 + 1;
                                                                            int i29 = i25 + 1;
                                                                            iA0D = i29 + 1;
                                                                            A0c(cArr, b2, bArr[i25], bArr[i29], i24);
                                                                            i24 = i8;
                                                                        }
                                                                    } else if (i25 >= i23) {
                                                                        break;
                                                                    } else {
                                                                        i8 = i24 + 1;
                                                                        iA0D = i25 + 1;
                                                                        A0d(cArr, b2, bArr[i25], i24);
                                                                        i24 = i8;
                                                                    }
                                                                }
                                                                strA0v = AbstractC76803hP.A0J(cArr, i9, i24);
                                                                c53687QWv.A02 = strA0v;
                                                                iA0D = i23;
                                                            }
                                                        }
                                                        while (iA0D < i23) {
                                                        }
                                                        strA0v = AbstractC76803hP.A0J(cArr, i9, i24);
                                                        c53687QWv.A02 = strA0v;
                                                        iA0D = i23;
                                                    } else {
                                                        c53687QWv.A02 = "";
                                                    }
                                                    unsafe.putObject(obj, j, strA0v);
                                                    i13 = i4;
                                                    i10 = i14;
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                int i30 = c53687QWv.A00;
                                                if (i30 < 0) {
                                                    break;
                                                } else {
                                                    i12 |= i19;
                                                    if (i30 != 0) {
                                                        strA0v = AbstractC50863Ofy.A0v(Qlj.A03, bArr, iA0D, i30);
                                                        c53687QWv.A02 = strA0v;
                                                        iA0D += i30;
                                                    }
                                                    unsafe.putObject(obj, j, strA0v);
                                                    i13 = i4;
                                                    i10 = i14;
                                                }
                                            }
                                        } else {
                                            i9 = iA05;
                                            i5 = i11;
                                            if (i5 == i3) {
                                            }
                                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                            iA05 = i9;
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        break;
                                    case 9:
                                        if (i16 == 2) {
                                            i12 |= i19;
                                            Object objA0R = A0R(obj, iA05);
                                            iA0D = A09(c53687QWv, A0O(iA05), objA0R, bArr, iA0H, i2);
                                            A0a(obj, iA05, objA0R);
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        }
                                        i9 = iA05;
                                        i5 = i11;
                                        if (i5 == i3) {
                                        }
                                        iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                        iA05 = i9;
                                        i10 = i14;
                                        i13 = i4;
                                        break;
                                    case 10:
                                        if (i16 == 2) {
                                            i12 |= i19;
                                            iA0D = A0E(c53687QWv, bArr, iA0H);
                                            unsafe.putObject(obj, j, c53687QWv.A02);
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        }
                                        i9 = iA05;
                                        i5 = i11;
                                        if (i5 == i3) {
                                        }
                                        iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                        iA05 = i9;
                                        i10 = i14;
                                        i13 = i4;
                                        break;
                                    case 12:
                                        if (i16 == 0) {
                                            iA0D = A0F(c53687QWv, bArr, iA0H);
                                            iA00 = c53687QWv.A00;
                                            InterfaceC55747Rnr interfaceC55747RnrA0M = A0M(iA05);
                                            if ((i17 & Integer.MIN_VALUE) == 0 || interfaceC55747RnrA0M == null || interfaceC55747RnrA0M.DNc(iA00)) {
                                                i12 |= i19;
                                                unsafe.putInt(obj, j, iA00);
                                                i13 = i4;
                                                i10 = i14;
                                                break;
                                            } else {
                                                A0P(obj).A08(i11, C18N.A0l(iA00));
                                                i13 = i4;
                                                i10 = i14;
                                            }
                                        }
                                        i9 = iA05;
                                        i5 = i11;
                                        if (i5 == i3) {
                                        }
                                        iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                        iA05 = i9;
                                        i10 = i14;
                                        i13 = i4;
                                        break;
                                    case 15:
                                        if (i16 == 0) {
                                            i12 |= i19;
                                            iA0D = A0F(c53687QWv, bArr, iA0H);
                                            iA00 = C53978QkG.A00(c53687QWv.A00);
                                            unsafe.putInt(obj, j, iA00);
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        }
                                        i9 = iA05;
                                        i5 = i11;
                                        if (i5 == i3) {
                                        }
                                        iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                        iA05 = i9;
                                        i10 = i14;
                                        i13 = i4;
                                        break;
                                    case 16:
                                        if (i16 == 0) {
                                            i12 |= i19;
                                            iA0D = A0G(c53687QWv, bArr, iA0H);
                                            unsafe.putLong(obj, j, C53978QkG.A01(c53687QWv.A01));
                                            i13 = i4;
                                            i10 = i14;
                                            break;
                                        }
                                        i9 = iA05;
                                        i5 = i11;
                                        if (i5 == i3) {
                                        }
                                        iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                        iA05 = i9;
                                        i10 = i14;
                                        i13 = i4;
                                        break;
                                    default:
                                        if (i16 == 3) {
                                            i12 |= i19;
                                            Object objA0R2 = A0R(obj, iA05);
                                            iA0D = A0A(c53687QWv, A0O(iA05), objA0R2, bArr, iA0H, i2, (i14 << 3) | 4);
                                            A0a(obj, iA05, objA0R2);
                                            i10 = i14;
                                            i13 = i4;
                                            break;
                                        }
                                        i9 = iA05;
                                        i5 = i11;
                                        if (i5 == i3) {
                                        }
                                        iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                        iA05 = i9;
                                        i10 = i14;
                                        i13 = i4;
                                        break;
                                }
                            } else {
                                i4 = i13;
                                if (iA02 != 27) {
                                    if (iA02 <= 49) {
                                        long j2 = i17;
                                        InterfaceC56207RyB interfaceC56207RyBDO2 = (InterfaceC56207RyB) unsafe.getObject(obj, j);
                                        if (!interfaceC56207RyBDO2.DNw()) {
                                            int size = interfaceC56207RyBDO2.size();
                                            interfaceC56207RyBDO2 = interfaceC56207RyBDO2.DO2(size != 0 ? size + size : 10);
                                            unsafe.putObject(obj, j, interfaceC56207RyBDO2);
                                        }
                                        switch (iA02) {
                                            case 18:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                                i9 = iA05;
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i6 = c53687QWv.A00 + iA0D;
                                                    if (iA0D < i6) {
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    if (iA0D != i6) {
                                                        break;
                                                    }
                                                    if (iA0D == iA0H) {
                                                        iA0H = iA0D;
                                                        i5 = i11;
                                                        if (i5 == i3) {
                                                        }
                                                        iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                                        iA05 = i9;
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 1) {
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 19:
                                            case 36:
                                                i9 = iA05;
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i6 = c53687QWv.A00 + iA0D;
                                                    if (iA0D < i6) {
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    if (iA0D != i6) {
                                                    }
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 5) {
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 20:
                                            case 21:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                i9 = iA05;
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i6 = c53687QWv.A00 + iA0D;
                                                    if (iA0D < i6) {
                                                        A0G(c53687QWv, bArr, iA0D);
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    if (iA0D != i6) {
                                                    }
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 0) {
                                                        A0G(c53687QWv, bArr, iA0H);
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 22:
                                            case 29:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                                if (i16 == 2) {
                                                    iA0D = A07(c53687QWv, interfaceC56207RyBDO2, bArr, iA0H);
                                                    i9 = iA05;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 0) {
                                                        i9 = iA05;
                                                        iA0D = A08(c53687QWv, interfaceC56207RyBDO2, bArr, i11, iA0H, i2);
                                                        if (iA0D == iA0H) {
                                                        }
                                                        i10 = i14;
                                                        i13 = i4;
                                                    }
                                                    i9 = iA05;
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 23:
                                            case 32:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                            case 46:
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i7 = c53687QWv.A00 + iA0D;
                                                    if (iA0D < i7) {
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    if (iA0D != i7) {
                                                        break;
                                                    }
                                                    i9 = iA05;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 1) {
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    i9 = iA05;
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 24:
                                            case 31:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                            case 45:
                                                if (i16 == 2) {
                                                    C51901PMi c51901PMi = (C51901PMi) interfaceC56207RyBDO2;
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i7 = c53687QWv.A00 + iA0D;
                                                    while (iA0D < i7) {
                                                        c51901PMi.A05(A0J(bArr, iA0D));
                                                        iA0D += 4;
                                                    }
                                                    if (iA0D != i7) {
                                                    }
                                                    i9 = iA05;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 5) {
                                                        iA0D = iA0H + 4;
                                                        C51901PMi c51901PMi2 = (C51901PMi) interfaceC56207RyBDO2;
                                                        c51901PMi2.A05(A0J(bArr, iA0H));
                                                        while (iA0D < i2) {
                                                            int iA0F = A0F(c53687QWv, bArr, iA0D);
                                                            if (i11 == c53687QWv.A00) {
                                                                c51901PMi2.A05(A0J(bArr, iA0F));
                                                                iA0D = iA0F + 4;
                                                            } else {
                                                                i9 = iA05;
                                                                if (iA0D == iA0H) {
                                                                }
                                                                i10 = i14;
                                                                i13 = i4;
                                                            }
                                                        }
                                                        i9 = iA05;
                                                        if (iA0D == iA0H) {
                                                        }
                                                        i10 = i14;
                                                        i13 = i4;
                                                    }
                                                    i9 = iA05;
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 25:
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i7 = c53687QWv.A00 + iA0D;
                                                    if (iA0D < i7) {
                                                        A0G(c53687QWv, bArr, iA0D);
                                                        throw AbstractC50865Og0.A0m();
                                                    }
                                                    if (iA0D != i7) {
                                                    }
                                                    i9 = iA05;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 0) {
                                                        A0G(c53687QWv, bArr, iA0H);
                                                        throw AbstractC50865Og0.A0m();
                                                    }
                                                    i9 = iA05;
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 26:
                                                if (i16 == 2) {
                                                    long j3 = j2 & 536870912;
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    if (j3 != 0) {
                                                        while (true) {
                                                            int i31 = c53687QWv.A00;
                                                            if (i31 < 0) {
                                                                break;
                                                            } else {
                                                                if (i31 != 0) {
                                                                    int i32 = iA0D + i31;
                                                                    if (!AbstractC54026QmW.A04(bArr, iA0D, i32)) {
                                                                        break;
                                                                    } else {
                                                                        AbstractC50864Ofz.A1V(Qlj.A03, interfaceC56207RyBDO2, bArr, iA0D, i31);
                                                                        iA0D = i32;
                                                                    }
                                                                } else {
                                                                    interfaceC56207RyBDO2.add("");
                                                                }
                                                                if (iA0D >= i2) {
                                                                    break;
                                                                } else {
                                                                    int iA0F2 = A0F(c53687QWv, bArr, iA0D);
                                                                    if (i11 != c53687QWv.A00) {
                                                                        break;
                                                                    } else {
                                                                        iA0D = A0F(c53687QWv, bArr, iA0F2);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        while (true) {
                                                            int i33 = c53687QWv.A00;
                                                            if (i33 < 0) {
                                                                break;
                                                            } else {
                                                                if (i33 == 0) {
                                                                    interfaceC56207RyBDO2.add("");
                                                                } else {
                                                                    AbstractC50864Ofz.A1V(Qlj.A03, interfaceC56207RyBDO2, bArr, iA0D, i33);
                                                                    iA0D += i33;
                                                                }
                                                                if (iA0D >= i2) {
                                                                    break;
                                                                } else {
                                                                    int iA0F3 = A0F(c53687QWv, bArr, iA0D);
                                                                    if (i11 != c53687QWv.A00) {
                                                                        break;
                                                                    } else {
                                                                        iA0D = A0F(c53687QWv, bArr, iA0F3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                }
                                                i9 = iA05;
                                                iA0D = iA0H;
                                                if (iA0D == iA0H) {
                                                }
                                                i10 = i14;
                                                i13 = i4;
                                                break;
                                            case 27:
                                            default:
                                                i9 = iA05;
                                                if (i16 == 3) {
                                                    int i34 = (i11 & (-8)) | 4;
                                                    InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(iA05);
                                                    int iA0F4 = iA0H;
                                                    do {
                                                        iA0D = A0C(c53687QWv, interfaceC55988RtpA0O, bArr, iA0F4, i2, i34);
                                                        interfaceC56207RyBDO2.add(c53687QWv.A02);
                                                        if (iA0D < i2) {
                                                            iA0F4 = A0F(c53687QWv, bArr, iA0D);
                                                        }
                                                    } while (i11 == c53687QWv.A00);
                                                } else {
                                                    iA0D = iA0H;
                                                }
                                                if (iA0D == iA0H) {
                                                }
                                                i10 = i14;
                                                i13 = i4;
                                                break;
                                            case 28:
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    int i35 = c53687QWv.A00;
                                                    if (i35 >= 0) {
                                                        int length2 = bArr.length;
                                                        while (i35 <= length2 - iA0D) {
                                                            if (i35 == 0) {
                                                                interfaceC56207RyBDO2.add(RKT.A00);
                                                            } else {
                                                                interfaceC56207RyBDO2.add(RKT.A01(bArr, iA0D, i35));
                                                                iA0D += i35;
                                                            }
                                                            if (iA0D < i2) {
                                                                int iA0F5 = A0F(c53687QWv, bArr, iA0D);
                                                                if (i11 == c53687QWv.A00) {
                                                                    iA0D = A0F(c53687QWv, bArr, iA0F5);
                                                                    i35 = c53687QWv.A00;
                                                                    if (i35 < 0) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            i9 = iA05;
                                                            if (iA0D == iA0H) {
                                                            }
                                                            i10 = i14;
                                                            i13 = i4;
                                                            break;
                                                        }
                                                        throw Pd6.A05();
                                                    }
                                                    break;
                                                }
                                                i9 = iA05;
                                                iA0D = iA0H;
                                                if (iA0D == iA0H) {
                                                }
                                                i10 = i14;
                                                i13 = i4;
                                                break;
                                            case 30:
                                            case 44:
                                                if (i16 != 2) {
                                                    if (i16 == 0) {
                                                        iA0D = A08(c53687QWv, interfaceC56207RyBDO2, bArr, i11, iA0H, i2);
                                                    }
                                                    i9 = iA05;
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    iA0D = A07(c53687QWv, interfaceC56207RyBDO2, bArr, iA0H);
                                                }
                                                InterfaceC55747Rnr interfaceC55747RnrA0M2 = A0M(iA05);
                                                C53784Qb8 c53784Qb8 = this.A09;
                                                C53784Qb8 c53784Qb82 = AbstractC54097Qow.A01;
                                                if (interfaceC55747RnrA0M2 != null) {
                                                    if (interfaceC56207RyBDO2 instanceof RandomAccess) {
                                                        int size2 = interfaceC56207RyBDO2.size();
                                                        Object objA0E = null;
                                                        int i36 = 0;
                                                        for (int i37 = 0; i37 < size2; i37++) {
                                                            Number number = (Number) interfaceC56207RyBDO2.get(i37);
                                                            int iIntValue = number.intValue();
                                                            if (interfaceC55747RnrA0M2.DNc(iIntValue)) {
                                                                if (i37 != i36) {
                                                                    interfaceC56207RyBDO2.set(i36, number);
                                                                }
                                                                i36++;
                                                            } else {
                                                                objA0E = AbstractC54097Qow.A0E(c53784Qb8, obj, objA0E, i14, iIntValue);
                                                            }
                                                        }
                                                        if (i36 != size2) {
                                                            interfaceC56207RyBDO2.subList(i36, size2).clear();
                                                        }
                                                    } else {
                                                        Iterator it = interfaceC56207RyBDO2.iterator();
                                                        Object objA0E2 = null;
                                                        while (it.hasNext()) {
                                                            int iA08 = C18P.A08(it);
                                                            if (!interfaceC55747RnrA0M2.DNc(iA08)) {
                                                                objA0E2 = AbstractC54097Qow.A0E(c53784Qb8, obj, objA0E2, i14, iA08);
                                                                it.remove();
                                                            }
                                                        }
                                                    }
                                                }
                                                i9 = iA05;
                                                if (iA0D == iA0H) {
                                                }
                                                i10 = i14;
                                                i13 = i4;
                                                break;
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                            case 47:
                                                if (i16 == 2) {
                                                    C51901PMi c51901PMi3 = (C51901PMi) interfaceC56207RyBDO2;
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i7 = c53687QWv.A00 + iA0D;
                                                    while (iA0D < i7) {
                                                        iA0D = A0F(c53687QWv, bArr, iA0D);
                                                        c51901PMi3.A05(C53978QkG.A00(c53687QWv.A00));
                                                    }
                                                    if (iA0D != i7) {
                                                    }
                                                    i9 = iA05;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 0) {
                                                        C51901PMi c51901PMi4 = (C51901PMi) interfaceC56207RyBDO2;
                                                        iA0D = A0F(c53687QWv, bArr, iA0H);
                                                        while (true) {
                                                            c51901PMi4.A05(C53978QkG.A00(c53687QWv.A00));
                                                            if (iA0D < i2) {
                                                                int iA0F6 = A0F(c53687QWv, bArr, iA0D);
                                                                if (i11 == c53687QWv.A00) {
                                                                    iA0D = A0F(c53687QWv, bArr, iA0F6);
                                                                }
                                                            }
                                                        }
                                                        i9 = iA05;
                                                        if (iA0D == iA0H) {
                                                        }
                                                        i10 = i14;
                                                        i13 = i4;
                                                    }
                                                    i9 = iA05;
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                            case 34:
                                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    i7 = c53687QWv.A00 + iA0D;
                                                    if (iA0D < i7) {
                                                        A0G(c53687QWv, bArr, iA0D);
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    if (iA0D != i7) {
                                                    }
                                                    i9 = iA05;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                    break;
                                                } else {
                                                    if (i16 == 0) {
                                                        A0G(c53687QWv, bArr, iA0H);
                                                        throw AnonymousClass001.A0R("zzf");
                                                    }
                                                    i9 = iA05;
                                                    iA0D = iA0H;
                                                    if (iA0D == iA0H) {
                                                    }
                                                    i10 = i14;
                                                    i13 = i4;
                                                }
                                                break;
                                        }
                                    } else if (iA02 != 50) {
                                        long j4 = iArr[iA05 + 2] & 1048575;
                                        switch (iA02) {
                                            case 51:
                                                if (i16 == 1) {
                                                    iA0D = iA0H + 8;
                                                    objValueOf = Double.valueOf(Double.longBitsToDouble(A0L(bArr, iA0H)));
                                                    unsafe.putObject(obj, j, objValueOf);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                        iA0H = iA0D;
                                                        break;
                                                    } else {
                                                        i10 = i14;
                                                        break;
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                            case 52:
                                                if (i16 == 5) {
                                                    iA0D = iA0H + 4;
                                                    objValueOf = Float.valueOf(Float.intBitsToFloat(A0J(bArr, iA0H)));
                                                    unsafe.putObject(obj, j, objValueOf);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                if (i16 == 0) {
                                                    iA0D = A0G(c53687QWv, bArr, iA0H);
                                                    objValueOf2 = Long.valueOf(c53687QWv.A01);
                                                    unsafe.putObject(obj, j, objValueOf2);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                if (i16 == 0) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    objValueOf = Integer.valueOf(c53687QWv.A00);
                                                    unsafe.putObject(obj, j, objValueOf);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                            case 65:
                                                if (i16 == 1) {
                                                    iA0D = iA0H + 8;
                                                    objValueOf = Long.valueOf(A0L(bArr, iA0H));
                                                    unsafe.putObject(obj, j, objValueOf);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                if (i16 == 5) {
                                                    iA0D = iA0H + 4;
                                                    objValueOf = Integer.valueOf(A0J(bArr, iA0H));
                                                    unsafe.putObject(obj, j, objValueOf);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 58:
                                                if (i16 == 0) {
                                                    iA0D = A0G(c53687QWv, bArr, iA0H);
                                                    objValueOf2 = Boolean.valueOf(AnonymousClass001.A1N((c53687QWv.A01 > 0L ? 1 : (c53687QWv.A01 == 0L ? 0 : -1))));
                                                    unsafe.putObject(obj, j, objValueOf2);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 59:
                                                if (i16 == 2) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    int i38 = c53687QWv.A00;
                                                    if (i38 != 0) {
                                                        int i39 = iA0D + i38;
                                                        if ((i17 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0 && !AbstractC54026QmW.A04(bArr, iA0D, i39)) {
                                                            break;
                                                        } else {
                                                            unsafe.putObject(obj, j, AbstractC50863Ofy.A0v(Qlj.A03, bArr, iA0D, i38));
                                                            iA0D = i39;
                                                        }
                                                    } else {
                                                        unsafe.putObject(obj, j, "");
                                                    }
                                                    unsafe.putInt(obj, j4, i14);
                                                } else {
                                                    iA0D = iA0H;
                                                }
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 60:
                                                if (i16 == 2) {
                                                    objA0Q = A0Q(i14, iA05, obj);
                                                    iA0D = A09(c53687QWv, A0O(iA05), objA0Q, bArr, iA0H, i2);
                                                    A0U(i14, iA05, obj, objA0Q);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 61:
                                                if (i16 == 2) {
                                                    iA0D = A0E(c53687QWv, bArr, iA0H);
                                                    objValueOf3 = c53687QWv.A02;
                                                    unsafe.putObject(obj, j, objValueOf3);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                                if (i16 == 0) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    int i40 = c53687QWv.A00;
                                                    InterfaceC55747Rnr interfaceC55747RnrA0M3 = A0M(iA05);
                                                    if (interfaceC55747RnrA0M3 == null || interfaceC55747RnrA0M3.DNc(i40)) {
                                                        unsafe.putObject(obj, j, Integer.valueOf(i40));
                                                        unsafe.putInt(obj, j4, i14);
                                                    } else {
                                                        A0P(obj).A08(i11, C18N.A0l(i40));
                                                    }
                                                }
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 66:
                                                if (i16 == 0) {
                                                    iA0D = A0F(c53687QWv, bArr, iA0H);
                                                    objValueOf3 = Integer.valueOf(C53978QkG.A00(c53687QWv.A00));
                                                    unsafe.putObject(obj, j, objValueOf3);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 67:
                                                if (i16 == 0) {
                                                    iA0D = A0G(c53687QWv, bArr, iA0H);
                                                    objValueOf3 = Long.valueOf(C53978QkG.A01(c53687QWv.A01));
                                                    unsafe.putObject(obj, j, objValueOf3);
                                                    unsafe.putInt(obj, j4, i14);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                            case 68:
                                                if (i16 == 3) {
                                                    objA0Q = A0Q(i14, iA05, obj);
                                                    iA0D = A0A(c53687QWv, A0O(iA05), objA0Q, bArr, iA0H, i2, (i11 & (-8)) | 4);
                                                    A0U(i14, iA05, obj, objA0Q);
                                                    if (iA0D != iA0H) {
                                                    }
                                                }
                                                iA0D = iA0H;
                                                if (iA0D != iA0H) {
                                                }
                                                break;
                                        }
                                    } else if (i16 == 2) {
                                        unsafe.getObject(obj, j);
                                        throw AbstractC50865Og0.A0m();
                                    }
                                } else if (i16 == 2) {
                                    InterfaceC56207RyB interfaceC56207RyBDO22 = (InterfaceC56207RyB) unsafe.getObject(obj, j);
                                    if (!interfaceC56207RyBDO22.DNw()) {
                                        int size3 = interfaceC56207RyBDO22.size();
                                        interfaceC56207RyBDO22 = interfaceC56207RyBDO22.DO2(size3 != 0 ? size3 + size3 : 10);
                                        unsafe.putObject(obj, j, interfaceC56207RyBDO22);
                                    }
                                    iA0D = A06(c53687QWv, interfaceC56207RyBDO22, A0O(iA05), bArr, i11, iA0H, i2);
                                    i10 = i14;
                                }
                                i9 = iA05;
                                i5 = i11;
                                if (i5 == i3) {
                                }
                                iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                                iA05 = i9;
                                i10 = i14;
                                i13 = i4;
                            }
                            i9 = 0;
                        } else {
                            i4 = i13;
                            i5 = i11;
                            if (i5 == i3) {
                            }
                            iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                            iA05 = i9;
                            i10 = i14;
                            i13 = i4;
                            i9 = 0;
                        }
                    }
                } else if (i14 < this.A00 || i14 > this.A01) {
                    i4 = i13;
                    i5 = i11;
                    if (i5 == i3) {
                    }
                    iA0D = A0D(c53687QWv, A0P(obj), bArr, i5, iA0H, i2);
                    iA05 = i9;
                    i10 = i14;
                    i13 = i4;
                    i9 = 0;
                } else {
                    iA05 = A05(i14, i9);
                    if (iA05 == -1) {
                    }
                }
            }
        }
        int i41 = i13;
        if (i41 != 1048575) {
            unsafe.putInt(obj, i41, i12);
        }
        for (int i42 = this.A02; i42 < this.A03; i42++) {
            int i43 = this.A0B[i42];
            if (C54095Qou.A06(obj, A04(i43) & 1048575) != null && A0M(i43) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (iA0D == i2) {
                return iA0D;
            }
        } else if (iA0D <= i2 && i11 == i3) {
            return iA0D;
        }
        throw Pd6.A04();
    }

    /* JADX WARN: Removed duplicated region for block: B:483:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x04e8  */
    @Override // p000X.InterfaceC55988Rtp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int DNT(Object obj) {
        int i;
        int iA09;
        int iA092;
        int i2;
        long jA0K;
        int iA093;
        int i3;
        Object object;
        int iA00;
        int i4;
        int iA0I;
        int i5;
        int iA0I2;
        int i6;
        long jA0K2;
        int size;
        int i7;
        int iA094;
        int iA04;
        int iA042;
        int iA002;
        int iA03;
        int iA095;
        int iA003;
        Unsafe unsafe = A0D;
        int i8 = 0;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.A0A;
            if (i11 >= iArr.length) {
                C53784Qb8 c53784Qb8 = this.A09;
                return i12 + c53784Qb8.A00(c53784Qb8.A02(obj));
            }
            int iA043 = A04(i11);
            int iA02 = A02(iA043);
            int i13 = iArr[i11];
            int i14 = iArr[i11 + 2];
            int i15 = i14 & 1048575;
            if (iA02 <= 17) {
                if (i15 != i9) {
                    i10 = i15 == 1048575 ? 0 : unsafe.getInt(obj, i15);
                    i9 = i15;
                }
                i = 1 << (i14 >>> 20);
            } else {
                i = 0;
            }
            Pg2[] pg2Arr = Pg2.A00;
            long j = iA043 & 1048575;
            switch (iA02) {
                case 0:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA09 = QTW.A09(i13);
                        iA00 = iA09 + 8;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 1:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA092 = QTW.A09(i13);
                        iA00 = iA092 + 4;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 2:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i2 = i13 << 3;
                        jA0K = unsafe.getLong(obj, j);
                        iA094 = C51904PMl.A00(i2);
                        iA002 = C51904PMl.A01(jA0K);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 3:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i2 = i13 << 3;
                        jA0K = unsafe.getLong(obj, j);
                        iA094 = C51904PMl.A00(i2);
                        iA002 = C51904PMl.A01(jA0K);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 4:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i2 = i13 << 3;
                        jA0K = unsafe.getInt(obj, j);
                        iA094 = C51904PMl.A00(i2);
                        iA002 = C51904PMl.A01(jA0K);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 5:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA09 = QTW.A09(i13);
                        iA00 = iA09 + 8;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 6:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA092 = QTW.A09(i13);
                        iA00 = iA092 + 4;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 7:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA093 = QTW.A09(i13);
                        iA00 = iA093 + 1;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 8:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i3 = i13 << 3;
                        object = unsafe.getObject(obj, j);
                        if (!(object instanceof RKT)) {
                            iA094 = C51904PMl.A00(i3);
                            iA002 = C51904PMl.A04((String) object);
                            iA00 = iA094 + iA002;
                            i12 += iA00;
                            i11 += 3;
                            i8 = 0;
                        }
                        int iA004 = C51904PMl.A00(i3);
                        int iA05 = ((RKT) object).A05();
                        iA00 = iA004 + C51904PMl.A00(iA05) + iA05;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 9:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA00 = AbstractC54097Qow.A00(A0O(i11), unsafe.getObject(obj, j), i13);
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 10:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i3 = i13 << 3;
                        object = unsafe.getObject(obj, j);
                        int iA0042 = C51904PMl.A00(i3);
                        int iA052 = ((RKT) object).A05();
                        iA00 = iA0042 + C51904PMl.A00(iA052) + iA052;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 11:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i4 = i13 << 3;
                        iA0I = unsafe.getInt(obj, j);
                        iA094 = C51904PMl.A00(i4);
                        iA002 = C51904PMl.A00(iA0I);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 12:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i2 = i13 << 3;
                        jA0K = unsafe.getInt(obj, j);
                        iA094 = C51904PMl.A00(i2);
                        iA002 = C51904PMl.A01(jA0K);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 13:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA092 = QTW.A09(i13);
                        iA00 = iA092 + 4;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 14:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA09 = QTW.A09(i13);
                        iA00 = iA09 + 8;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 15:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i5 = i13 << 3;
                        iA0I2 = unsafe.getInt(obj, j);
                        iA094 = C51904PMl.A00(i5);
                        iA002 = C51904PMl.A00((iA0I2 >> 31) ^ (iA0I2 + iA0I2));
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 16:
                    if (A0l(obj, i11, i9, i10, i)) {
                        i6 = i13 << 3;
                        jA0K2 = unsafe.getLong(obj, j);
                        iA094 = C51904PMl.A00(i6);
                        iA002 = C51904PMl.A01((jA0K2 >> 63) ^ (jA0K2 + jA0K2));
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 17:
                    if (A0l(obj, i11, i9, i10, i)) {
                        iA00 = C51904PMl.A03((InterfaceC56188Rxm) unsafe.getObject(obj, j), A0O(i11), i13);
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 18:
                    iA00 = AbstractC54097Qow.A0B((List) unsafe.getObject(obj, j), i13);
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 19:
                    iA00 = AbstractC54097Qow.A0A((List) unsafe.getObject(obj, j), i13);
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb82 = AbstractC54097Qow.A01;
                    iA00 = list.size() != 0 ? AbstractC54097Qow.A05(list) + (list.size() * C51904PMl.A00(i13 << 3)) : 0;
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb83 = AbstractC54097Qow.A01;
                    size = list2.size();
                    if (size != 0) {
                        i7 = i13 << 3;
                        iA094 = AbstractC54097Qow.A09(list2);
                        iA002 = size * C51904PMl.A00(i7);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb84 = AbstractC54097Qow.A01;
                    size = list3.size();
                    if (size != 0) {
                        i7 = i13 << 3;
                        iA094 = AbstractC54097Qow.A04(list3);
                        iA002 = size * C51904PMl.A00(i7);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 23:
                    iA00 = AbstractC54097Qow.A0B((List) unsafe.getObject(obj, j), i13);
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 24:
                    iA00 = AbstractC54097Qow.A0A((List) unsafe.getObject(obj, j), i13);
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb85 = AbstractC54097Qow.A01;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        iA00 = size2 * (QTW.A09(i13) + 1);
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb86 = AbstractC54097Qow.A01;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iA00 = QTW.A09(i13) * size3;
                        if (list5 instanceof InterfaceC56202Ry3) {
                            InterfaceC56202Ry3 interfaceC56202Ry3 = (InterfaceC56202Ry3) list5;
                            while (i8 < size3) {
                                Object objDOG = interfaceC56202Ry3.DOG(i8);
                                if (objDOG instanceof RKT) {
                                    int iA053 = ((RKT) objDOG).A05();
                                    iA042 = C51904PMl.A00(iA053) + iA053;
                                } else {
                                    iA042 = C51904PMl.A04((String) objDOG);
                                }
                                iA00 += iA042;
                                i8++;
                            }
                        } else {
                            while (i8 < size3) {
                                Object obj2 = list5.get(i8);
                                if (obj2 instanceof RKT) {
                                    int iA054 = ((RKT) obj2).A05();
                                    iA04 = C51904PMl.A00(iA054) + iA054;
                                } else {
                                    iA04 = C51904PMl.A04((String) obj2);
                                }
                                iA00 += iA04;
                                i8++;
                            }
                        }
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(i11);
                    C53784Qb8 c53784Qb87 = AbstractC54097Qow.A01;
                    int size4 = list6.size();
                    if (size4 != 0) {
                        iA00 = QTW.A09(i13) * size4;
                        while (i8 < size4) {
                            iA00 += C51904PMl.A02((InterfaceC56188Rxm) list6.get(i8), interfaceC55988RtpA0O);
                            i8++;
                        }
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb88 = AbstractC54097Qow.A01;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        iA00 = size5 * QTW.A09(i13);
                        while (i8 < list7.size()) {
                            int iA055 = ((RKT) list7.get(i8)).A05();
                            iA00 += C51904PMl.A00(iA055) + iA055;
                            i8++;
                        }
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb89 = AbstractC54097Qow.A01;
                    size = list8.size();
                    if (size != 0) {
                        i7 = i13 << 3;
                        iA094 = AbstractC54097Qow.A08(list8);
                        iA002 = size * C51904PMl.A00(i7);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb810 = AbstractC54097Qow.A01;
                    size = list9.size();
                    if (size != 0) {
                        i7 = i13 << 3;
                        iA094 = AbstractC54097Qow.A01(list9);
                        iA002 = size * C51904PMl.A00(i7);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 31:
                    iA00 = AbstractC54097Qow.A0A((List) unsafe.getObject(obj, j), i13);
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 32:
                    iA00 = AbstractC54097Qow.A0B((List) unsafe.getObject(obj, j), i13);
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    List list10 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb811 = AbstractC54097Qow.A01;
                    size = list10.size();
                    if (size != 0) {
                        i7 = i13 << 3;
                        iA094 = AbstractC54097Qow.A06(list10);
                        iA002 = size * C51904PMl.A00(i7);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb812 = AbstractC54097Qow.A01;
                    size = list11.size();
                    if (size != 0) {
                        i7 = i13 << 3;
                        iA094 = AbstractC54097Qow.A07(list11);
                        iA002 = size * C51904PMl.A00(i7);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    iA03 = AbstractC54097Qow.A03((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 36:
                    iA03 = AbstractC54097Qow.A02((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    iA03 = AbstractC54097Qow.A05((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    iA03 = AbstractC54097Qow.A09((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    iA03 = AbstractC54097Qow.A04((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    iA03 = AbstractC54097Qow.A03((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    iA03 = AbstractC54097Qow.A02((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    List list12 = (List) unsafe.getObject(obj, j);
                    C53784Qb8 c53784Qb813 = AbstractC54097Qow.A01;
                    iA03 = list12.size();
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    iA03 = AbstractC54097Qow.A08((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 44:
                    iA03 = AbstractC54097Qow.A01((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 45:
                    iA03 = AbstractC54097Qow.A02((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 46:
                    iA03 = AbstractC54097Qow.A03((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 47:
                    iA03 = AbstractC54097Qow.A06((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    iA03 = AbstractC54097Qow.A07((List) unsafe.getObject(obj, j));
                    if (iA03 > 0) {
                        iA095 = QTW.A09(i13);
                        iA003 = C51904PMl.A00(iA03);
                        iA00 = iA095 + iA003 + iA03;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    InterfaceC55988Rtp interfaceC55988RtpA0O2 = A0O(i11);
                    C53784Qb8 c53784Qb814 = AbstractC54097Qow.A01;
                    int size6 = list13.size();
                    iA00 = 0;
                    if (size6 != 0) {
                        while (i8 < size6) {
                            iA00 += C51904PMl.A03((InterfaceC56188Rxm) list13.get(i8), interfaceC55988RtpA0O2, i13);
                            i8++;
                        }
                    }
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    unsafe.getObject(obj, j);
                    throw AnonymousClass001.A0R("isEmpty");
                case 51:
                    if (A0k(obj, i13, i11)) {
                        iA09 = QTW.A09(i13);
                        iA00 = iA09 + 8;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 52:
                    if (A0k(obj, i13, i11)) {
                        iA092 = QTW.A09(i13);
                        iA00 = iA092 + 4;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 53:
                    if (!A0k(obj, i13, i11)) {
                        i11 += 3;
                        i8 = 0;
                    }
                    i2 = i13 << 3;
                    jA0K = A0K(obj, j);
                    iA094 = C51904PMl.A00(i2);
                    iA002 = C51904PMl.A01(jA0K);
                    iA00 = iA094 + iA002;
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 54:
                    if (!A0k(obj, i13, i11)) {
                        i11 += 3;
                        i8 = 0;
                    }
                    i2 = i13 << 3;
                    jA0K = A0K(obj, j);
                    iA094 = C51904PMl.A00(i2);
                    iA002 = C51904PMl.A01(jA0K);
                    iA00 = iA094 + iA002;
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 55:
                    if (!A0k(obj, i13, i11)) {
                        i11 += 3;
                        i8 = 0;
                    }
                    i2 = i13 << 3;
                    jA0K = A0I(obj, j);
                    iA094 = C51904PMl.A00(i2);
                    iA002 = C51904PMl.A01(jA0K);
                    iA00 = iA094 + iA002;
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0k(obj, i13, i11)) {
                        iA09 = QTW.A09(i13);
                        iA00 = iA09 + 8;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 57:
                    if (A0k(obj, i13, i11)) {
                        iA092 = QTW.A09(i13);
                        iA00 = iA092 + 4;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 58:
                    if (A0k(obj, i13, i11)) {
                        iA093 = QTW.A09(i13);
                        iA00 = iA093 + 1;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 59:
                    if (A0k(obj, i13, i11)) {
                        i3 = i13 << 3;
                        object = unsafe.getObject(obj, j);
                        if (!(object instanceof RKT)) {
                        }
                        int iA00422 = C51904PMl.A00(i3);
                        int iA0522 = ((RKT) object).A05();
                        iA00 = iA00422 + C51904PMl.A00(iA0522) + iA0522;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                    break;
                case 60:
                    if (A0k(obj, i13, i11)) {
                        iA00 = AbstractC54097Qow.A00(A0O(i11), unsafe.getObject(obj, j), i13);
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 61:
                    if (A0k(obj, i13, i11)) {
                        i3 = i13 << 3;
                        object = unsafe.getObject(obj, j);
                        int iA004222 = C51904PMl.A00(i3);
                        int iA05222 = ((RKT) object).A05();
                        iA00 = iA004222 + C51904PMl.A00(iA05222) + iA05222;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 62:
                    if (A0k(obj, i13, i11)) {
                        i4 = i13 << 3;
                        iA0I = A0I(obj, j);
                        iA094 = C51904PMl.A00(i4);
                        iA002 = C51904PMl.A00(iA0I);
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (!A0k(obj, i13, i11)) {
                        i11 += 3;
                        i8 = 0;
                    }
                    i2 = i13 << 3;
                    jA0K = A0I(obj, j);
                    iA094 = C51904PMl.A00(i2);
                    iA002 = C51904PMl.A01(jA0K);
                    iA00 = iA094 + iA002;
                    i12 += iA00;
                    i11 += 3;
                    i8 = 0;
                case 64:
                    if (A0k(obj, i13, i11)) {
                        iA092 = QTW.A09(i13);
                        iA00 = iA092 + 4;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 65:
                    if (A0k(obj, i13, i11)) {
                        iA09 = QTW.A09(i13);
                        iA00 = iA09 + 8;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 66:
                    if (A0k(obj, i13, i11)) {
                        i5 = i13 << 3;
                        iA0I2 = A0I(obj, j);
                        iA094 = C51904PMl.A00(i5);
                        iA002 = C51904PMl.A00((iA0I2 >> 31) ^ (iA0I2 + iA0I2));
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 67:
                    if (A0k(obj, i13, i11)) {
                        i6 = i13 << 3;
                        jA0K2 = A0K(obj, j);
                        iA094 = C51904PMl.A00(i6);
                        iA002 = C51904PMl.A01((jA0K2 >> 63) ^ (jA0K2 + jA0K2));
                        iA00 = iA094 + iA002;
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                case 68:
                    if (A0k(obj, i13, i11)) {
                        iA00 = C51904PMl.A03((InterfaceC56188Rxm) unsafe.getObject(obj, j), A0O(i11), i13);
                        i12 += iA00;
                        i11 += 3;
                        i8 = 0;
                    } else {
                        i11 += 3;
                        i8 = 0;
                    }
                default:
                    i11 += 3;
                    i8 = 0;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC55988Rtp
    public final int DNh(Object obj) {
        int i;
        double dA00;
        int iFloatToIntBits;
        long jA04;
        int i2 = 0;
        int iA02 = 0;
        while (true) {
            int[] iArr = this.A0A;
            if (i2 >= iArr.length) {
                return C18N.A07(this.A09.A02(obj), iA02 * 53);
            }
            int iA04 = A04(i2);
            int i3 = 1048575 & iA04;
            int iA022 = A02(iA04);
            int i4 = iArr[i2];
            long j = i3;
            int iHashCode = 37;
            switch (iA022) {
                case 0:
                    i = iA02 * 53;
                    dA00 = C54095Qou.A00(obj, j);
                    jA04 = Double.doubleToLongBits(dA00);
                    Charset charset = Qlj.A02;
                    iA02 = AnonymousClass002.A02(jA04, i);
                    break;
                case 1:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C54095Qou.A01(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i = iA02 * 53;
                    jA04 = C54095Qou.A04(obj, j);
                    Charset charset2 = Qlj.A02;
                    iA02 = AnonymousClass002.A02(jA04, i);
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54095Qou.A03(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 7:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = Qlj.A00(C54095Qou.A0R(obj, j));
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 8:
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = ((String) C54095Qou.A06(obj, j)).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 9:
                case 17:
                    iFloatToIntBits = iA02 * 53;
                    Object objA06 = C54095Qou.A06(obj, j);
                    if (objA06 != null) {
                        iHashCode = objA06.hashCode();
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
                    iFloatToIntBits = C54095Qou.A06(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 51:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    } else {
                        i = iA02 * 53;
                        dA00 = A00(obj, j);
                        jA04 = Double.doubleToLongBits(dA00);
                        Charset charset22 = Qlj.A02;
                        iA02 = AnonymousClass002.A02(jA04, i);
                        break;
                    }
                case 52:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    } else {
                        iHashCode = iA02 * 53;
                        iFloatToIntBits = Float.floatToIntBits(A01(obj, j));
                        iA02 = iFloatToIntBits + iHashCode;
                        break;
                    }
                case 53:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA04 = A0K(obj, j);
                    Charset charset222 = Qlj.A02;
                    iA02 = AnonymousClass002.A02(jA04, i);
                    break;
                case 54:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA04 = A0K(obj, j);
                    Charset charset2222 = Qlj.A02;
                    iA02 = AnonymousClass002.A02(jA04, i);
                    break;
                case 55:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = A0I(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA04 = A0K(obj, j);
                    Charset charset22222 = Qlj.A02;
                    iA02 = AnonymousClass002.A02(jA04, i);
                    break;
                case 57:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = A0I(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 58:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    } else {
                        iHashCode = iA02 * 53;
                        iFloatToIntBits = Qlj.A00(A0m(obj, j));
                        iA02 = iFloatToIntBits + iHashCode;
                        break;
                    }
                case 59:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = ((String) C54095Qou.A06(obj, j)).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 60:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54095Qou.A06(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 61:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54095Qou.A06(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 62:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = A0I(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = A0I(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 64:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = A0I(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 65:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA04 = A0K(obj, j);
                    Charset charset222222 = Qlj.A02;
                    iA02 = AnonymousClass002.A02(jA04, i);
                    break;
                case 66:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = A0I(obj, j);
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
                case 67:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    i = iA02 * 53;
                    jA04 = A0K(obj, j);
                    Charset charset2222222 = Qlj.A02;
                    iA02 = AnonymousClass002.A02(jA04, i);
                    break;
                case 68:
                    if (!A0k(obj, i4, i2)) {
                        break;
                    }
                    iHashCode = iA02 * 53;
                    iFloatToIntBits = C54095Qou.A06(obj, j).hashCode();
                    iA02 = iFloatToIntBits + iHashCode;
                    break;
            }
            i2 += 3;
        }
    }

    @Override // p000X.InterfaceC55988Rtp
    public final PNC DO7() {
        return ((PNC) this.A07).A0L();
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0037, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0037 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55988Rtp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void DOI(Object obj) {
        boolean zA0g;
        if (A0j(obj)) {
            if (obj instanceof PNC) {
                PNC pnc = (PNC) obj;
                pnc.A0P();
                pnc.zza = 0;
                pnc.A0O();
            }
            int[] iArr = this.A0A;
            for (int i = 0; i < iArr.length; i += 3) {
                int iA04 = A04(i);
                int i2 = 1048575 & iA04;
                int iA02 = A02(iA04);
                long j = i2;
                if (iA02 == 9) {
                    zA0g = A0g(i, obj);
                    if (zA0g) {
                        A0O(i).DOI(A0D.getObject(obj, j));
                    }
                } else if (iA02 == 60 || iA02 == 68) {
                    zA0g = A0k(obj, iArr[i], i);
                    if (zA0g) {
                    }
                } else {
                    switch (iA02) {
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
                            this.A05.A02(obj, j);
                            continue;
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            if (A0D.getObject(obj, j) != null) {
                                throw AnonymousClass001.A0R("zzc");
                            }
                            continue;
                    }
                    if (zA0g) {
                    }
                }
            }
            this.A09.A06(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0031  */
    @Override // p000X.InterfaceC55988Rtp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void DOL(Object obj, Object obj2) {
        A0Y(obj);
        if (obj2 == null) {
            throw null;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.A0A;
            if (i >= iArr.length) {
                AbstractC54097Qow.A0F(this.A09, obj, obj2);
                return;
            }
            int iA04 = A04(i);
            int i2 = 1048575 & iA04;
            int iA02 = A02(iA04);
            int i3 = iArr[i];
            long j = i2;
            switch (iA02) {
                case 0:
                    if (A0g(i, obj2)) {
                        C54095Qou.A0F(obj, j, C54095Qou.A00(obj2, j));
                        A0Z(obj, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 1:
                    if (A0g(i, obj2)) {
                        C54095Qou.A0G(obj, j, C54095Qou.A01(obj2, j));
                        A0Z(obj, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0g(i, obj2)) {
                        C54095Qou.A0I(obj, j, C54095Qou.A04(obj2, j));
                        A0Z(obj, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (A0g(i, obj2)) {
                        C54095Qou.A0H(obj, j, C54095Qou.A03(obj2, j));
                        A0Z(obj, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 7:
                    if (A0g(i, obj2)) {
                        C54095Qou.A0K(obj, j, C54095Qou.A0R(obj2, j));
                        A0Z(obj, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 8:
                case 10:
                    if (A0g(i, obj2)) {
                        C54095Qou.A0J(obj, j, C54095Qou.A06(obj2, j));
                        A0Z(obj, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 9:
                case 17:
                    A0V(i, obj, obj2);
                    i += 3;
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
                    this.A05.A03(obj, j, obj2);
                    i += 3;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    C53784Qb8 c53784Qb8 = AbstractC54097Qow.A01;
                    C54095Qou.A06(obj, j);
                    C54095Qou.A06(obj2, j);
                    QTX.A00();
                    throw C0RU.createAndThrow();
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                case 57:
                case 58:
                case 59:
                    if (A0k(obj2, i3, i)) {
                        C54095Qou.A0J(obj, j, C54095Qou.A06(obj2, j));
                        A0T(i3, i, obj);
                    }
                    i += 3;
                case 60:
                case 68:
                    A0W(i, obj, obj2);
                    i += 3;
                case 61:
                case 62:
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (A0k(obj2, i3, i)) {
                    }
                    i += 3;
                    break;
                default:
                    i += 3;
            }
        }
    }

    @Override // p000X.InterfaceC55988Rtp
    public final void DOU(C53687QWv c53687QWv, Object obj, byte[] bArr, int i, int i2) throws Pd6 {
        A0n(c53687QWv, obj, bArr, i, i2, 0);
    }

    @Override // p000X.InterfaceC55988Rtp
    public final void DOX(InterfaceC56031Rud interfaceC56031Rud, Object obj) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int[] iArr = this.A0A;
        Unsafe unsafe = A0D;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < iArr.length; i4 += 3) {
            int iA04 = A04(i4);
            int iA02 = A02(iA04);
            int i5 = iArr[i4];
            if (iA02 <= 17) {
                int i6 = iArr[i4 + 2];
                int i7 = i6 & 1048575;
                if (i7 != i2) {
                    i3 = i7 == 1048575 ? 0 : unsafe.getInt(obj, i7);
                    i2 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                i = 0;
            }
            long jA0H = AbstractC50863Ofy.A0H(iA04);
            switch (iA02) {
                case 0:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOH(i5, C54095Qou.A00(obj, jA0H));
                    }
                case 1:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOl(i5, C54095Qou.A01(obj, jA0H));
                    }
                case 2:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOr(i5, unsafe.getLong(obj, jA0H));
                    }
                case 3:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DNP(i5, unsafe.getLong(obj, jA0H));
                    }
                case 4:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOp(i5, unsafe.getInt(obj, jA0H));
                    }
                case 5:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOj(i5, unsafe.getLong(obj, jA0H));
                    }
                case 6:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOd(i5, unsafe.getInt(obj, jA0H));
                    }
                case 7:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DNm(i5, C54095Qou.A0R(obj, jA0H));
                    }
                case 8:
                    if (A0l(obj, i4, i2, i3, i)) {
                        A0X(interfaceC56031Rud, unsafe.getObject(obj, jA0H), i5);
                    }
                case 9:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOt(A0O(i4), unsafe.getObject(obj, jA0H), i5);
                    }
                case 10:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DO5((RKT) unsafe.getObject(obj, jA0H), i5);
                    }
                case 11:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DNN(i5, unsafe.getInt(obj, jA0H));
                    }
                case 12:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOW(i5, unsafe.getInt(obj, jA0H));
                    }
                case 13:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOv(i5, unsafe.getInt(obj, jA0H));
                    }
                case 14:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOy(i5, unsafe.getLong(obj, jA0H));
                    }
                case 15:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DNE(i5, unsafe.getInt(obj, jA0H));
                    }
                case 16:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DNG(i5, unsafe.getLong(obj, jA0H));
                    }
                case 17:
                    if (A0l(obj, i4, i2, i3, i)) {
                        interfaceC56031Rud.DOo(A0O(i4), unsafe.getObject(obj, jA0H), i5);
                    }
                case 18:
                    z = false;
                    AbstractC54097Qow.A0N(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z);
                case 19:
                    z2 = false;
                    AbstractC54097Qow.A0R(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z2);
                case 20:
                    z3 = false;
                    AbstractC54097Qow.A0T(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z3);
                case 21:
                    z4 = false;
                    AbstractC54097Qow.A0L(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z4);
                case 22:
                    z5 = false;
                    AbstractC54097Qow.A0S(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z5);
                case 23:
                    z6 = false;
                    AbstractC54097Qow.A0Q(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z6);
                case 24:
                    z7 = false;
                    AbstractC54097Qow.A0P(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z7);
                case 25:
                    AbstractC54097Qow.A0M(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], false);
                case 26:
                    int i8 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, jA0H);
                    C53784Qb8 c53784Qb8 = AbstractC54097Qow.A01;
                    if (list != null && !list.isEmpty()) {
                        interfaceC56031Rud.DNM(list, i8);
                    }
                    break;
                case 27:
                    int i9 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, jA0H);
                    InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(i4);
                    C53784Qb8 c53784Qb82 = AbstractC54097Qow.A01;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i10 = 0; i10 < list2.size(); i10++) {
                            ((C54615RDx) interfaceC56031Rud).DOt(interfaceC55988RtpA0O, list2.get(i10), i9);
                        }
                    }
                    break;
                case 28:
                    int i11 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, jA0H);
                    C53784Qb8 c53784Qb83 = AbstractC54097Qow.A01;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC56031Rud.DOD(list3, i11);
                    }
                    break;
                case 29:
                    z8 = false;
                    AbstractC54097Qow.A0K(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z8);
                case 30:
                    z9 = false;
                    AbstractC54097Qow.A0O(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z9);
                case 31:
                    z10 = false;
                    AbstractC54097Qow.A0G(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z10);
                case 32:
                    z11 = false;
                    AbstractC54097Qow.A0H(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z11);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    z12 = false;
                    AbstractC54097Qow.A0I(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z12);
                case 34:
                    AbstractC54097Qow.A0J(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], false);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    z = true;
                    AbstractC54097Qow.A0N(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z);
                case 36:
                    z2 = true;
                    AbstractC54097Qow.A0R(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z2);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    z3 = true;
                    AbstractC54097Qow.A0T(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z3);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    z4 = true;
                    AbstractC54097Qow.A0L(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z4);
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    z5 = true;
                    AbstractC54097Qow.A0S(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z5);
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    z6 = true;
                    AbstractC54097Qow.A0Q(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z6);
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    z7 = true;
                    AbstractC54097Qow.A0P(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z7);
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    AbstractC54097Qow.A0M(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], true);
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    z8 = true;
                    AbstractC54097Qow.A0K(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z8);
                case 44:
                    z9 = true;
                    AbstractC54097Qow.A0O(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z9);
                case 45:
                    z10 = true;
                    AbstractC54097Qow.A0G(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z10);
                case 46:
                    z11 = true;
                    AbstractC54097Qow.A0H(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z11);
                case 47:
                    z12 = true;
                    AbstractC54097Qow.A0I(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], z12);
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    AbstractC54097Qow.A0J(interfaceC56031Rud, (List) unsafe.getObject(obj, jA0H), iArr[i4], true);
                case 49:
                    int i12 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, jA0H);
                    InterfaceC55988Rtp interfaceC55988RtpA0O2 = A0O(i4);
                    C53784Qb8 c53784Qb84 = AbstractC54097Qow.A01;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i13 = 0; i13 < list4.size(); i13++) {
                            ((C54615RDx) interfaceC56031Rud).DOo(interfaceC55988RtpA0O2, list4.get(i13), i12);
                        }
                    }
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    if (unsafe.getObject(obj, jA0H) != null) {
                        throw null;
                    }
                case 51:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOH(i5, A00(obj, jA0H));
                    }
                case 52:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOl(i5, A01(obj, jA0H));
                    }
                case 53:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOr(i5, A0K(obj, jA0H));
                    }
                case 54:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DNP(i5, A0K(obj, jA0H));
                    }
                case 55:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOp(i5, A0I(obj, jA0H));
                    }
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOj(i5, A0K(obj, jA0H));
                    }
                case 57:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOd(i5, A0I(obj, jA0H));
                    }
                case 58:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DNm(i5, A0m(obj, jA0H));
                    }
                case 59:
                    if (A0k(obj, i5, i4)) {
                        A0X(interfaceC56031Rud, unsafe.getObject(obj, jA0H), i5);
                    }
                case 60:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOt(A0O(i4), unsafe.getObject(obj, jA0H), i5);
                    }
                case 61:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DO5((RKT) unsafe.getObject(obj, jA0H), i5);
                    }
                case 62:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DNN(i5, A0I(obj, jA0H));
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOW(i5, A0I(obj, jA0H));
                    }
                case 64:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOv(i5, A0I(obj, jA0H));
                    }
                case 65:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOy(i5, A0K(obj, jA0H));
                    }
                case 66:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DNE(i5, A0I(obj, jA0H));
                    }
                case 67:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DNG(i5, A0K(obj, jA0H));
                    }
                case 68:
                    if (A0k(obj, i5, i4)) {
                        interfaceC56031Rud.DOo(A0O(i4), unsafe.getObject(obj, jA0H), i5);
                    }
                default:
            }
        }
        C53784Qb8 c53784Qb85 = this.A09;
        c53784Qb85.A05(interfaceC56031Rud, c53784Qb85.A02(obj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00c1, code lost:
    
        return false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0018 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55988Rtp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean DOa(Object obj, Object obj2) {
        long jDoubleToLongBits;
        long jDoubleToLongBits2;
        int i;
        int iFloatToIntBits;
        int i2 = 0;
        while (true) {
            if (i2 < this.A0A.length) {
                int iA04 = A04(i2);
                long j = iA04 & 1048575;
                switch (A02(iA04)) {
                    case 0:
                        if (!A0h(i2, obj, obj2)) {
                            break;
                        } else {
                            jDoubleToLongBits = Double.doubleToLongBits(C54095Qou.A00(obj, j));
                            jDoubleToLongBits2 = Double.doubleToLongBits(C54095Qou.A00(obj2, j));
                            if (jDoubleToLongBits == jDoubleToLongBits2) {
                                break;
                            } else {
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!A0h(i2, obj, obj2)) {
                            break;
                        } else {
                            int iFloatToIntBits2 = Float.floatToIntBits(C54095Qou.A01(obj, j));
                            iFloatToIntBits = Float.floatToIntBits(C54095Qou.A01(obj2, j));
                            i = iFloatToIntBits2;
                            if (i != iFloatToIntBits) {
                                break;
                            } else {
                                i2 += 3;
                            }
                        }
                    case 2:
                    case 3:
                    case 5:
                    case 14:
                    case 16:
                        if (!A0h(i2, obj, obj2)) {
                            break;
                        } else {
                            jDoubleToLongBits = C54095Qou.A04(obj, j);
                            jDoubleToLongBits2 = C54095Qou.A04(obj2, j);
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
                        if (!A0h(i2, obj, obj2)) {
                            break;
                        } else {
                            int iA03 = C54095Qou.A03(obj, j);
                            iFloatToIntBits = C54095Qou.A03(obj2, j);
                            i = iA03;
                            if (i != iFloatToIntBits) {
                            }
                        }
                        break;
                    case 7:
                        if (!A0h(i2, obj, obj2)) {
                            break;
                        } else {
                            boolean zA0R = C54095Qou.A0R(obj, j);
                            iFloatToIntBits = C54095Qou.A0R(obj2, j);
                            i = zA0R;
                            if (i != iFloatToIntBits) {
                            }
                        }
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 17:
                        if (!A0h(i2, obj, obj2) || !AbstractC54097Qow.A0V(C54095Qou.A06(obj, j), C54095Qou.A06(obj2, j))) {
                            break;
                        } else {
                            i2 += 3;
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
                        long jA03 = A03(i2) & 1048575;
                        if (C54095Qou.A03(obj, jA03) != C54095Qou.A03(obj2, jA03)) {
                            break;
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
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        if (!AbstractC54097Qow.A0V(C54095Qou.A06(obj, j), C54095Qou.A06(obj2, j))) {
                            break;
                        } else {
                            i2 += 3;
                        }
                    default:
                        i2 += 3;
                }
            } else {
                C53784Qb8 c53784Qb8 = this.A09;
                if (c53784Qb8.A02(obj).equals(c53784Qb8.A02(obj2))) {
                    return true;
                }
            }
        }
    }

    @Override // p000X.InterfaceC55988Rtp
    public final boolean DOe(Object obj) {
        boolean zA0l;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.A02) {
            int[] iArr = this.A0B;
            int[] iArr2 = this.A0A;
            int i4 = iArr[i3];
            int i5 = iArr2[i4];
            int iA04 = A04(i4);
            int i6 = iArr2[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 == i) {
                i7 = i;
            } else if (i7 != 1048575) {
                i2 = A0D.getInt(obj, i7);
            }
            if ((268435456 & iA04) == 0 || A0l(obj, i4, i7, i2, i8)) {
                int iA02 = A02(iA04);
                if (iA02 == 9 || iA02 == 17) {
                    zA0l = A0l(obj, i4, i7, i2, i8);
                } else {
                    if (iA02 != 27) {
                        if (iA02 == 60 || iA02 == 68) {
                            zA0l = A0k(obj, i5, i4);
                        } else {
                            if (iA02 != 49) {
                                if (iA02 == 50) {
                                    C54095Qou.A06(obj, iA04 & 1048575);
                                    throw AnonymousClass001.A0R("isEmpty");
                                }
                            }
                            i3++;
                            i = i7;
                        }
                    }
                    List list = (List) C54095Qou.A06(obj, iA04 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC55988Rtp interfaceC55988RtpA0O = A0O(i4);
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (interfaceC55988RtpA0O.DOe(list.get(i9))) {
                            }
                        }
                    }
                    i3++;
                    i = i7;
                }
                if (!zA0l || A0i(A0O(i4), obj, iA04)) {
                    i3++;
                    i = i7;
                }
            }
            return false;
        }
        return true;
    }
}

package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.protobuf.UnsafeUtil;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;
import sun.misc.Unsafe;

/* loaded from: classes10.dex */
public final class RFJ implements InterfaceC55998Ru0 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C53618QTd A04;
    public QMG A05;
    public QTe A06;
    public InterfaceC56192Rxq A07;
    public QAL A08;
    public QZD A09;
    public boolean A0A;
    public int[] A0B;
    public int[] A0C;
    public Object[] A0D;
    public static final int[] A0F = new int[0];
    public static final Unsafe A0E = UnsafeUtil.A03();

    private int A00(final int number) {
        if (number >= this.A02 && number <= this.A01) {
            int i = 0;
            int[] iArr = this.A0B;
            int length = (iArr.length / 3) - 1;
            while (i <= length) {
                int i2 = (length + i) >>> 1;
                int i3 = i2 * 3;
                int i4 = iArr[i3];
                if (number == i4) {
                    return i3;
                }
                if (number < i4) {
                    length = i2 - 1;
                } else {
                    i = i2 + 1;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010 A[PHI: r2 r6
      0x0010: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:3:0x0006, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x0010: PHI (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:3:0x0006, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(QK2 msg, InterfaceC55998Ru0 schema, Object data, byte[] position, int limit, int registers) throws Pd3 {
        int iA08 = limit + 1;
        int i = position[limit];
        if (i < 0) {
            iA08 = A08(msg, position, i, iA08);
            i = msg.A00;
            if (i >= 0) {
                if (i <= registers - iA08) {
                    int i2 = msg.A01 + 1;
                    msg.A01 = i2;
                    if (i2 >= 100) {
                        throw Pd3.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    int i3 = iA08 + i;
                    schema.Bk3(msg, data, position, iA08, i3);
                    msg.A01--;
                    msg.A04 = data;
                    return i3;
                }
            }
        }
        throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int A02(QK2 msg, InterfaceC55998Ru0 schema, Object data, byte[] position, int limit, int endGroup, int registers) throws Pd3 {
        RFJ rfj = (RFJ) schema;
        int i = msg.A01 + 1;
        msg.A01 = i;
        if (i >= 100) {
            throw Pd3.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iA0U = rfj.A0U(msg, data, position, limit, endGroup, registers);
        msg.A01--;
        msg.A04 = data;
        return iA0U;
    }

    public static int A03(QK2 schema, InterfaceC55998Ru0 data, byte[] position, int limit, int endGroup, int registers) {
        AbstractC51992PRh abstractC51992PRhBlH = data.BlH();
        int iA02 = A02(schema, data, abstractC51992PRhBlH, position, limit, endGroup, registers);
        data.Bi4(abstractC51992PRhBlH);
        schema.A04 = abstractC51992PRhBlH;
        return iA02;
    }

    public static int A04(QK2 tag, C53935QjF data, byte[] position, int limit, int unknownFields, int registers) throws Pd3 {
        int iA06 = unknownFields;
        if ((limit >>> 3) != 0) {
            int i = limit & 7;
            if (i == 0) {
                int iA07 = A07(tag, position, unknownFields);
                data.A02(limit, Long.valueOf(tag.A02));
                return iA07;
            }
            if (i == 1) {
                data.A02(limit, Long.valueOf(AbstractC50867Og2.A0J(position, unknownFields)));
                return unknownFields + 8;
            }
            if (i == 2) {
                int iA062 = A06(tag, position, unknownFields);
                int i2 = tag.A00;
                if (i2 < 0) {
                    throw Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                if (i2 > position.length - iA062) {
                    throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                data.A02(limit, i2 == 0 ? RKS.A00 : RKS.A01(position, iA062, i2));
                return iA062 + i2;
            }
            if (i == 3) {
                C53935QjF c53935QjF = new C53935QjF();
                int i3 = (limit & (-8)) | 4;
                int i4 = tag.A01 + 1;
                tag.A01 = i4;
                if (i4 >= 100) {
                    throw Pd3.A01("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                int i5 = 0;
                while (iA06 < registers) {
                    iA06 = A06(tag, position, iA06);
                    i5 = tag.A00;
                    if (i5 == i3) {
                        break;
                    }
                    iA06 = A04(tag, c53935QjF, position, i5, iA06, registers);
                }
                tag.A01--;
                if (iA06 > registers || i5 != i3) {
                    throw Pd3.A01("Failed to parse the message.");
                }
                data.A02(limit, c53935QjF);
                return iA06;
            }
            if (i == 5) {
                data.A02(limit, Integer.valueOf(AbstractC50867Og2.A0D(position, unknownFields)));
                return unknownFields + 4;
            }
        }
        throw Pd3.A01("Protocol message contained an invalid tag (zero).");
    }

    public static int A05(QK2 data, byte[] position, int registers) throws Pd3 {
        int iA06 = A06(data, position, registers);
        int i = data.A00;
        if (i < 0) {
            throw Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i > position.length - iA06) {
            throw Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i == 0) {
            data.A04 = RKS.A00;
            return iA06;
        }
        data.A04 = RKS.A01(position, iA06, i);
        return iA06 + i;
    }

    public static int A06(QK2 data, byte[] position, int registers) {
        int i = registers + 1;
        byte b = position[registers];
        if (b < 0) {
            return A08(data, position, b, i);
        }
        data.A00 = b;
        return i;
    }

    public static int A07(QK2 data, byte[] position, int registers) {
        int i = registers + 1;
        long j = position[registers];
        if (j >= 0) {
            data.A02 = j;
            return i;
        }
        int i2 = i + 1;
        byte b = position[i];
        long j2 = (j & 127) | ((b & 127) << 7);
        int i3 = 7;
        while (b < 0) {
            b = position[i2];
            i3 += 7;
            j2 |= (b & 127) << i3;
            i2++;
        }
        data.A02 = j2;
        return i2;
    }

    public static int A08(QK2 firstByte, byte[] data, int position, int registers) {
        int i;
        int i2;
        int i3;
        int i4 = position & StringTreeSet.OFFSET_BASE_ENCODING;
        int i5 = registers + 1;
        int i6 = data[registers];
        if (i6 < 0) {
            int i7 = i4 | ((i6 & StringTreeSet.OFFSET_BASE_ENCODING) << 7);
            int i8 = i5 + 1;
            int i9 = data[i5];
            if (i9 < 0) {
                i4 = i7 | ((i9 & StringTreeSet.OFFSET_BASE_ENCODING) << 14);
                i5 = i8 + 1;
                int i10 = data[i8];
                i = i10 << 21;
                if (i10 < 0) {
                    i7 = i4 | ((i10 & StringTreeSet.OFFSET_BASE_ENCODING) << 21);
                    i8 = i5 + 1;
                    int i11 = data[i5];
                    i2 = i11 << 28;
                    if (i11 < 0) {
                        i3 = i7 | ((i11 & StringTreeSet.OFFSET_BASE_ENCODING) << 28);
                        while (true) {
                            i5 = i8 + 1;
                            if (data[i8] >= 0) {
                                break;
                            }
                            i8 = i5;
                        }
                    }
                }
                firstByte.A00 = i3;
                return i5;
            }
            i2 = i9 << 14;
            firstByte.A00 = i7 | i2;
            return i8;
        }
        i = i6 << 7;
        i3 = i4 | i;
        firstByte.A00 = i3;
        return i5;
    }

    public static int A09(C54020QmH c54020QmH) throws PTD {
        C54020QmH.A02(c54020QmH, 5);
        return C54071Qni.A01(c54020QmH.A03);
    }

    public static int A0A(List list) {
        QZD qzd = AbstractC53843Qh9.A01;
        return list.size();
    }

    public static long A0B(C54020QmH c54020QmH) throws PTD {
        C54020QmH.A02(c54020QmH, 1);
        return C54071Qni.A04(c54020QmH.A03);
    }

    public static long A0C(C54020QmH c54020QmH, int i) throws PTD {
        long j = i & 1048575;
        C54020QmH.A02(c54020QmH, 0);
        return j;
    }

    public static InterfaceC55759Ro3 A0D(RFJ rfj, int i) {
        return (InterfaceC55759Ro3) rfj.A0D[((i / 3) * 2) + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x015e, code lost:
    
        if ((r8 & androidx.core.view.inputmethod.EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RFJ A0E(C53618QTd c53618QTd, QMG qmg, QTe qTe, QAL qal, C52614PqL c52614PqL, QZD qzd) {
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int iCharAt6;
        int[] iArr;
        int iA0J;
        int i;
        char cCharAt;
        int i2;
        char cCharAt2;
        int i3;
        char cCharAt3;
        int i4;
        char cCharAt4;
        int i5;
        char cCharAt5;
        int i6;
        char cCharAt6;
        int i7;
        char cCharAt7;
        int i8;
        char cCharAt8;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i9;
        Field fieldA0I;
        char cCharAt9;
        int iA0J2;
        Field fieldA0I2;
        Field fieldA0I3;
        int i10;
        char cCharAt10;
        char cCharAt11;
        char cCharAt12;
        int i11;
        char cCharAt13;
        char cCharAt14;
        String str = c52614PqL.A02;
        int length = str.length();
        int i12 = 1;
        if (str.charAt(0) >= '\ud800') {
            do {
                cCharAt14 = str.charAt(i12);
                i12++;
            } while (cCharAt14 >= '\ud800');
        }
        int i13 = i12 + 1;
        int iCharAt7 = str.charAt(i12);
        if (iCharAt7 >= 55296) {
            int iA06 = iCharAt7 & 8191;
            int i14 = 13;
            while (true) {
                i11 = i13 + 1;
                cCharAt13 = str.charAt(i13);
                if (cCharAt13 < '\ud800') {
                    break;
                }
                iA06 = AbstractC50863Ofy.A06(cCharAt13, i14, iA06);
                i14 += 13;
                i13 = i11;
            }
            iCharAt7 = iA06 | (cCharAt13 << i14);
            i13 = i11;
        }
        if (iCharAt7 == 0) {
            iArr = A0F;
            iCharAt = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            iA0J = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt6 = 0;
        } else {
            int i15 = i13 + 1;
            iCharAt = str.charAt(i13);
            if (iCharAt >= 55296) {
                int iA062 = iCharAt & 8191;
                int i16 = 13;
                while (true) {
                    i8 = i15 + 1;
                    cCharAt8 = str.charAt(i15);
                    if (cCharAt8 < '\ud800') {
                        break;
                    }
                    iA062 = AbstractC50863Ofy.A06(cCharAt8, i16, iA062);
                    i16 += 13;
                    i15 = i8;
                }
                iCharAt = iA062 | (cCharAt8 << i16);
                i15 = i8;
            }
            int i17 = i15 + 1;
            int iCharAt8 = str.charAt(i15);
            if (iCharAt8 >= 55296) {
                int iA063 = iCharAt8 & 8191;
                int i18 = 13;
                while (true) {
                    i7 = i17 + 1;
                    cCharAt7 = str.charAt(i17);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    iA063 = AbstractC50863Ofy.A06(cCharAt7, i18, iA063);
                    i18 += 13;
                    i17 = i7;
                }
                iCharAt8 = iA063 | (cCharAt7 << i18);
                i17 = i7;
            }
            int i19 = i17 + 1;
            iCharAt2 = str.charAt(i17);
            if (iCharAt2 >= 55296) {
                int iA064 = iCharAt2 & 8191;
                int i20 = 13;
                while (true) {
                    i6 = i19 + 1;
                    cCharAt6 = str.charAt(i19);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    iA064 = AbstractC50863Ofy.A06(cCharAt6, i20, iA064);
                    i20 += 13;
                    i19 = i6;
                }
                iCharAt2 = iA064 | (cCharAt6 << i20);
                i19 = i6;
            }
            int i21 = i19 + 1;
            iCharAt3 = str.charAt(i19);
            if (iCharAt3 >= 55296) {
                int iA065 = iCharAt3 & 8191;
                int i22 = 13;
                while (true) {
                    i5 = i21 + 1;
                    cCharAt5 = str.charAt(i21);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    iA065 = AbstractC50863Ofy.A06(cCharAt5, i22, iA065);
                    i22 += 13;
                    i21 = i5;
                }
                iCharAt3 = iA065 | (cCharAt5 << i22);
                i21 = i5;
            }
            int i23 = i21 + 1;
            iCharAt4 = str.charAt(i21);
            if (iCharAt4 >= 55296) {
                int iA066 = iCharAt4 & 8191;
                int i24 = 13;
                while (true) {
                    i4 = i23 + 1;
                    cCharAt4 = str.charAt(i23);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    iA066 = AbstractC50863Ofy.A06(cCharAt4, i24, iA066);
                    i24 += 13;
                    i23 = i4;
                }
                iCharAt4 = iA066 | (cCharAt4 << i24);
                i23 = i4;
            }
            int i25 = i23 + 1;
            iCharAt5 = str.charAt(i23);
            if (iCharAt5 >= 55296) {
                int iA067 = iCharAt5 & 8191;
                int i26 = 13;
                while (true) {
                    i3 = i25 + 1;
                    cCharAt3 = str.charAt(i25);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    iA067 = AbstractC50863Ofy.A06(cCharAt3, i26, iA067);
                    i26 += 13;
                    i25 = i3;
                }
                iCharAt5 = iA067 | (cCharAt3 << i26);
                i25 = i3;
            }
            int i27 = i25 + 1;
            int iCharAt9 = str.charAt(i25);
            if (iCharAt9 >= 55296) {
                int iA068 = iCharAt9 & 8191;
                int i28 = 13;
                while (true) {
                    i2 = i27 + 1;
                    cCharAt2 = str.charAt(i27);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    iA068 = AbstractC50863Ofy.A06(cCharAt2, i28, iA068);
                    i28 += 13;
                    i27 = i2;
                }
                iCharAt9 = iA068 | (cCharAt2 << i28);
                i27 = i2;
            }
            i13 = i27 + 1;
            iCharAt6 = str.charAt(i27);
            if (iCharAt6 >= 55296) {
                int iA069 = iCharAt6 & 8191;
                int i29 = 13;
                while (true) {
                    i = i13 + 1;
                    cCharAt = str.charAt(i13);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    iA069 = AbstractC50863Ofy.A06(cCharAt, i29, iA069);
                    i29 += 13;
                    i13 = i;
                }
                iCharAt6 = iA069 | (cCharAt << i29);
                i13 = i;
            }
            iArr = new int[iCharAt6 + iCharAt5 + iCharAt9];
            iA0J = (iCharAt * 2) + iCharAt8;
        }
        Unsafe unsafe = A0E;
        Object[] objArr = c52614PqL.A03;
        InterfaceC56192Rxq interfaceC56192Rxq = c52614PqL.A01;
        Class<?> cls = interfaceC56192Rxq.getClass();
        int[] iArr2 = new int[iCharAt4 * 3];
        Object[] objArr2 = new Object[iCharAt4 * 2];
        int i30 = iCharAt6 + iCharAt5;
        int i31 = iCharAt6;
        int i32 = 0;
        int i33 = 0;
        while (i13 < length) {
            int i34 = i13 + 1;
            int iCharAt10 = str.charAt(i13);
            int i35 = i34;
            if (iCharAt10 >= 55296) {
                int iA0610 = iCharAt10 & 8191;
                int i36 = 13;
                while (true) {
                    i34++;
                    cCharAt12 = str.charAt(i35);
                    if (cCharAt12 < '\ud800') {
                        break;
                    }
                    iA0610 = AbstractC50863Ofy.A06(cCharAt12, i36, iA0610);
                    i36 += 13;
                    i35 = i34;
                }
                iCharAt10 = iA0610 | (cCharAt12 << i36);
            }
            i13 = i34 + 1;
            int iCharAt11 = str.charAt(i34);
            if (iCharAt11 >= 55296) {
                int iA0611 = iCharAt11 & 8191;
                int i37 = i13;
                int i38 = 13;
                while (true) {
                    i13++;
                    cCharAt11 = str.charAt(i37);
                    if (cCharAt11 < '\ud800') {
                        break;
                    }
                    iA0611 = AbstractC50863Ofy.A06(cCharAt11, i38, iA0611);
                    i38 += 13;
                    i37 = i13;
                }
                iCharAt11 = iA0611 | (cCharAt11 << i38);
            }
            int i39 = iCharAt11 & 255;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i32] = i33;
                i32++;
            }
            if (i39 >= 51) {
                int i40 = i13 + 1;
                int iCharAt12 = str.charAt(i13);
                if (iCharAt12 >= 55296) {
                    int iA0612 = iCharAt12 & 8191;
                    int i41 = 13;
                    while (true) {
                        i10 = i40 + 1;
                        cCharAt10 = str.charAt(i40);
                        if (cCharAt10 < '\ud800') {
                            break;
                        }
                        iA0612 = AbstractC50863Ofy.A06(cCharAt10, i41, iA0612);
                        i41 += 13;
                        i40 = i10;
                    }
                    iCharAt12 = iA0612 | (cCharAt10 << i41);
                    i40 = i10;
                }
                int i42 = i39 - 51;
                if (i42 == 9 || i42 == 17 || (i42 == 12 && (AbstractC50865Og0.A0l(c52614PqL.A00).equals(C0RG.A00) || (iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0))) {
                    iA0J = AbstractC50864Ofz.A0J(objArr, objArr2, i33, iA0J);
                }
                int i43 = iCharAt12 * 2;
                Object obj = objArr[i43];
                if (obj instanceof Field) {
                    fieldA0I2 = (Field) obj;
                } else {
                    fieldA0I2 = A0I(cls, (String) obj);
                    objArr[i43] = fieldA0I2;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0I2);
                int i44 = i43 + 1;
                Object obj2 = objArr[i44];
                if (obj2 instanceof Field) {
                    fieldA0I3 = (Field) obj2;
                } else {
                    fieldA0I3 = A0I(cls, (String) obj2);
                    objArr[i44] = fieldA0I3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0I3);
                i13 = i40;
                i9 = 0;
            } else {
                int iA0J3 = iA0J + 1;
                Field fieldA0I4 = A0I(cls, (String) objArr[iA0J]);
                if (i39 == 9 || i39 == 17) {
                    objArr2[((i33 / 3) * 2) + 1] = fieldA0I4.getType();
                } else if (i39 == 27 || i39 == 49) {
                    iA0J2 = AbstractC50864Ofz.A0J(objArr, objArr2, i33, iA0J3);
                    iA0J3 = iA0J2;
                } else if (i39 == 12 || i39 == 30 || i39 == 44) {
                    if (AbstractC50865Og0.A0l(c52614PqL.A00) != C0RG.A00) {
                    }
                    iA0J2 = AbstractC50864Ofz.A0J(objArr, objArr2, i33, iA0J3);
                    iA0J3 = iA0J2;
                } else if (i39 == 50) {
                    int i45 = i31 + 1;
                    iArr[i31] = i33;
                    iA0J2 = iA0J3 + 1;
                    objArr2[(i33 / 3) * 2] = objArr[iA0J3];
                    if ((iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                        iA0J3 = AbstractC50864Ofz.A0J(objArr, objArr2, i33, iA0J2);
                        i31 = i45;
                    } else {
                        i31 = i45;
                        iA0J3 = iA0J2;
                    }
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldA0I4);
                iObjectFieldOffset = iObjectFieldOffset3;
                if ((iCharAt11 & 4096) == 0 || i39 > 17) {
                    iObjectFieldOffset2 = 1048575;
                    i9 = 0;
                    if (i39 >= 18 && i39 <= 49) {
                        iArr[i30] = iObjectFieldOffset3;
                        i30++;
                    }
                } else {
                    int i46 = i13 + 1;
                    int iCharAt13 = str.charAt(i13);
                    if (iCharAt13 >= 55296) {
                        int iA0613 = iCharAt13 & 8191;
                        int i47 = 13;
                        while (true) {
                            i13 = i46 + 1;
                            cCharAt9 = str.charAt(i46);
                            if (cCharAt9 < '\ud800') {
                                break;
                            }
                            iA0613 = AbstractC50863Ofy.A06(cCharAt9, i47, iA0613);
                            i47 += 13;
                            i46 = i13;
                        }
                        iCharAt13 = iA0613 | (cCharAt9 << i47);
                    } else {
                        i13 = i46;
                    }
                    int i48 = (iCharAt * 2) + (iCharAt13 / 32);
                    Object obj3 = objArr[i48];
                    if (obj3 instanceof Field) {
                        fieldA0I = (Field) obj3;
                    } else {
                        fieldA0I = A0I(cls, (String) obj3);
                        objArr[i48] = fieldA0I;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0I);
                    i9 = iCharAt13 % 32;
                }
                iA0J = iA0J3;
            }
            int i49 = i33 + 1;
            iArr2[i33] = iCharAt10;
            int i50 = i49 + 1;
            int i51 = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION : 0);
            int i52 = 0;
            if ((iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                i52 = Integer.MIN_VALUE;
            }
            iArr2[i49] = iObjectFieldOffset | i51 | i52 | (i39 << 20);
            i33 = i50 + 1;
            iArr2[i50] = iObjectFieldOffset2 | (i9 << 20);
        }
        RFJ rfj = new RFJ();
        rfj.A0B = iArr2;
        rfj.A0D = objArr2;
        rfj.A02 = iCharAt2;
        rfj.A01 = iCharAt3;
        rfj.A0A = interfaceC56192Rxq instanceof AbstractC51992PRh;
        rfj.A0C = iArr;
        rfj.A00 = iCharAt6;
        rfj.A03 = i30;
        rfj.A08 = qal;
        rfj.A05 = qmg;
        rfj.A09 = qzd;
        rfj.A04 = c53618QTd;
        rfj.A07 = interfaceC56192Rxq;
        rfj.A06 = qTe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rfj;
    }

    private InterfaceC55998Ru0 A0F(int pos) {
        int i = (pos / 3) * 2;
        Object[] objArr = this.A0D;
        InterfaceC55998Ru0 interfaceC55998Ru0 = (InterfaceC55998Ru0) objArr[i];
        if (interfaceC55998Ru0 != null) {
            return interfaceC55998Ru0;
        }
        InterfaceC55998Ru0 interfaceC55998Ru0A00 = QYV.A02.A00((Class) objArr[i + 1]);
        objArr[i] = interfaceC55998Ru0A00;
        return interfaceC55998Ru0A00;
    }

    private Object A0G(int message, int fieldNumber, Object pos) {
        InterfaceC55998Ru0 interfaceC55998Ru0A0F = A0F(fieldNumber);
        if (!A0S(pos, message, fieldNumber)) {
            return interfaceC55998Ru0A0F.BlH();
        }
        Object object = A0E.getObject(pos, AbstractC50864Ofz.A0P(this.A0B, fieldNumber));
        if (A0R(object)) {
            return object;
        }
        AbstractC51992PRh abstractC51992PRhBlH = interfaceC55998Ru0A0F.BlH();
        if (object == null) {
            return abstractC51992PRhBlH;
        }
        interfaceC55998Ru0A0F.Bjz(abstractC51992PRhBlH, object);
        return abstractC51992PRhBlH;
    }

    private Object A0H(Object message, int pos) {
        InterfaceC55998Ru0 interfaceC55998Ru0A0F = A0F(pos);
        long jA0P = AbstractC50864Ofz.A0P(this.A0B, pos);
        if (!A0Q(pos, message)) {
            return interfaceC55998Ru0A0F.BlH();
        }
        Object object = A0E.getObject(message, jA0P);
        if (A0R(object)) {
            return object;
        }
        AbstractC51992PRh abstractC51992PRhBlH = interfaceC55998Ru0A0F.BlH();
        if (object == null) {
            return abstractC51992PRhBlH;
        }
        interfaceC55998Ru0A0F.Bjz(abstractC51992PRhBlH, object);
        return abstractC51992PRhBlH;
    }

    public static Field A0I(Class messageClass, String fieldName) {
        try {
            return messageClass.getDeclaredField(fieldName);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = messageClass.getDeclaredFields();
            for (Field field : declaredFields) {
                if (fieldName.equals(field.getName())) {
                    return field;
                }
            }
            throw AbstractC50865Og0.A0o(messageClass, fieldName, declaredFields);
        }
    }

    public static List A0J(RFJ rfj, Object obj, int i) {
        return rfj.A05.A01(obj, i & 1048575);
    }

    private void A0K(int message, int fieldNumber, Object pos, Object field) {
        A0E.putObject(pos, this.A0B[fieldNumber + 1] & 1048575, field);
        UnsafeUtil.A04(pos, this.A0B[fieldNumber + 2] & 1048575, message);
    }

    private void A0L(C54020QmH message, Object typeAndOffset, int reader) throws Pd3 {
        long jA0H;
        Object objA06;
        if ((536870912 & reader) != 0) {
            jA0H = AbstractC50863Ofy.A0H(reader);
            objA06 = message.A07();
        } else {
            boolean z = this.A0A;
            jA0H = AbstractC50863Ofy.A0H(reader);
            objA06 = z ? message.A06() : message.A05();
        }
        UnsafeUtil.A05(typeAndOffset, jA0H, objA06);
    }

    public static void A0M(C52745Psf c52745Psf, InterfaceC55998Ru0 interfaceC55998Ru0, Object obj, int i) {
        C51995PRk c51995PRk = c52745Psf.A00;
        int i2 = i << 3;
        c51995PRk.A04(i2 | 3);
        interfaceC55998Ru0.DMc(c51995PRk.A02, obj);
        c51995PRk.A04(i2 | 4);
    }

    public static void A0N(Object message) {
        if (!A0R(message)) {
            throw AnonymousClass002.A05(message, "Mutating immutable message: ", AnonymousClass001.A0k());
        }
    }

    private void A0O(Object obj, int i) {
        if (AbstractC53788QbG.A00(obj, AbstractC50864Ofz.A0P(this.A0B, i)) != null && this.A0D[((i / 3) * 2) + 1] != null) {
            throw AnonymousClass001.A0R("getMetadata");
        }
    }

    private void A0P(Object message, int pos) {
        int i = this.A0B[pos + 2];
        long j = 1048575 & i;
        if (j != 1048575) {
            UnsafeUtil.A04(message, j, (1 << (i >>> 20)) | UnsafeUtil.A01.A05(message, j));
        }
    }

    private boolean A0Q(int message, Object pos) {
        Object objA00;
        RKS rks;
        boolean zIsEmpty;
        int[] iArr = this.A0B;
        int i = iArr[message + 2];
        long j = i & 1048575;
        if (j == 1048575) {
            int i2 = iArr[message + 1];
            long j2 = i2 & 1048575;
            switch (AbstractC50863Ofy.A04(i2)) {
                case 0:
                    if (Double.doubleToRawLongBits(UnsafeUtil.A01.A02(pos, j2)) != 0) {
                        return true;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(UnsafeUtil.A01.A03(pos, j2)) != 0) {
                        return true;
                    }
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (UnsafeUtil.A01.A06(pos, j2) != 0) {
                        return true;
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (UnsafeUtil.A01.A05(pos, j2) != 0) {
                        return true;
                    }
                    break;
                case 7:
                    return UnsafeUtil.A01.A0J(pos, j2);
                case 8:
                    objA00 = AbstractC53788QbG.A00(pos, j2);
                    if (objA00 instanceof String) {
                        zIsEmpty = ((String) objA00).isEmpty();
                        return !zIsEmpty;
                    }
                    if (!(objA00 instanceof RKS)) {
                        throw AbstractC50863Ofy.A0f();
                    }
                    rks = RKS.A00;
                    zIsEmpty = rks.equals(objA00);
                    return !zIsEmpty;
                case 9:
                case 17:
                    if (AbstractC53788QbG.A00(pos, j2) != null) {
                        return true;
                    }
                    break;
                case 10:
                    rks = RKS.A00;
                    objA00 = AbstractC53788QbG.A00(pos, j2);
                    zIsEmpty = rks.equals(objA00);
                    return !zIsEmpty;
                default:
                    throw AbstractC50863Ofy.A0f();
            }
        } else {
            if ((UnsafeUtil.A01.A05(pos, j) & (1 << (i >>> 20))) != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0R(Object message) {
        if (message == null) {
            return false;
        }
        if (message instanceof AbstractC51992PRh) {
            return ((AbstractC51992PRh) message).A0B();
        }
        return true;
    }

    private boolean A0S(Object message, int fieldNumber, int pos) {
        return UnsafeUtil.A01.A05(message, AbstractC50864Ofz.A0Q(this.A0B, pos)) == fieldNumber;
    }

    private boolean A0T(Object message, int pos, int presenceFieldOffset, int presenceField, int presenceMask) {
        return presenceFieldOffset == 1048575 ? A0Q(pos, message) : (presenceField & presenceMask) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0656, code lost:
    
        if (r40 != 0) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0658, code lost:
    
        if (r0 != r39) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x065a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x065b, code lost:
    
        if (r0 > r39) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x065f, code lost:
    
        if (r14 != r40) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0661, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0662, code lost:
    
        r0 = new p000X.Pd3("Failed to parse the message.");
        r0.unfinishedMessage = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x066b, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0672, code lost:
    
        throw p000X.Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0680, code lost:
    
        throw p000X.Pd3.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0687, code lost:
    
        throw p000X.Pd3.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ac, code lost:
    
        r1 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b1, code lost:
    
        if (r1 == 1048575) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b3, code lost:
    
        r11.putInt(r36, r1, r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b9, code lost:
    
        r3 = r34.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00be, code lost:
    
        if (r3 >= r34.A03) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c0, code lost:
    
        A0O(r36, r34.A0C[r3]);
        r3 = r3 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0681 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A0U(QK2 qk2, Object obj, byte[] bArr, int i, int i2, int i3) throws Pd3 {
        int iA06;
        int iA00;
        C53935QjF c53935QjF;
        Object objA0G;
        Object objValueOf;
        int i4;
        long j;
        int iA05;
        String strA0v;
        Object objA0H;
        int iA04 = i;
        A0N(obj);
        Unsafe unsafe = A0E;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1048575;
        while (true) {
            if (iA04 < i2) {
                iA06 = iA04 + 1;
                i7 = bArr[iA04];
                if (i7 < 0) {
                    iA06 = A08(qk2, bArr, i7, iA06);
                    i7 = qk2.A00;
                }
                int i10 = (i7 == true ? 1 : 0) >>> 3;
                int i11 = (i7 == true ? 1 : 0) & 7;
                if (i10 > i5) {
                    int i12 = i6 / 3;
                    if (i10 >= this.A02 && i10 <= this.A01) {
                        int[] iArr = this.A0B;
                        int length = (iArr.length / 3) - 1;
                        while (i12 <= length) {
                            int i13 = (length + i12) >>> 1;
                            iA00 = i13 * 3;
                            int i14 = iArr[iA00];
                            if (i10 != i14) {
                                if (i10 < i14) {
                                    length = i13 - 1;
                                } else {
                                    i12 = i13 + 1;
                                }
                            }
                        }
                    }
                    iA00 = 0;
                    if (i7 == i3 || i3 == 0) {
                        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) obj;
                        c53935QjF = abstractC51992PRh.A01;
                        if (c53935QjF == C53935QjF.A05) {
                            c53935QjF = new C53935QjF();
                            abstractC51992PRh.A01 = c53935QjF;
                        }
                        iA04 = A04(qk2, c53935QjF, bArr, i7 == true ? 1 : 0, iA06, i2);
                        i6 = iA00;
                        i5 = i10;
                    }
                } else {
                    iA00 = A00(i10);
                }
                i6 = iA00;
                if (iA00 != -1) {
                    int[] iArr2 = this.A0B;
                    int i15 = iArr2[iA00 + 1];
                    int iA042 = AbstractC50863Ofy.A04(i15);
                    long j2 = i15 & 1048575;
                    if (iA042 <= 17) {
                        int i16 = iArr2[iA00 + 2];
                        int i17 = 1 << (i16 >>> 20);
                        int i18 = i16 & 1048575;
                        int i19 = i9;
                        if (i18 != i19) {
                            if (i19 != 1048575) {
                                unsafe.putInt(obj, i19, i8);
                            }
                            i8 = i18 == 1048575 ? 0 : unsafe.getInt(obj, i18);
                            i9 = i18;
                        }
                        switch (iA042) {
                            case 0:
                                if (i11 == 1) {
                                    UnsafeUtil.A01.A0A(obj, j2, Double.longBitsToDouble(AbstractC50867Og2.A0J(bArr, iA06)));
                                    iA04 = iA06 + 8;
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 1:
                                if (i11 == 5) {
                                    UnsafeUtil.A01.A0B(obj, j2, Float.intBitsToFloat(AbstractC50867Og2.A0D(bArr, iA06)));
                                    iA04 = iA06 + 4;
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 2:
                            case 3:
                                if (i11 == 0) {
                                    iA04 = A07(qk2, bArr, iA06);
                                    j = qk2.A02;
                                    unsafe.putLong(obj, j2, j);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 4:
                            case 11:
                                if (i11 == 0) {
                                    iA04 = A06(qk2, bArr, iA06);
                                    iA05 = qk2.A00;
                                    unsafe.putInt(obj, j2, iA05);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 5:
                            case 14:
                                if (i11 == 1) {
                                    unsafe.putLong(obj, j2, AbstractC50867Og2.A0J(bArr, iA06));
                                    iA04 = iA06 + 8;
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 6:
                            case 13:
                                if (i11 == 5) {
                                    unsafe.putInt(obj, j2, AbstractC50867Og2.A0D(bArr, iA06));
                                    iA04 = iA06 + 4;
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 7:
                                if (i11 == 0) {
                                    iA04 = A07(qk2, bArr, iA06);
                                    UnsafeUtil.A01.A0F(obj, j2, AnonymousClass001.A1N((qk2.A02 > 0L ? 1 : (qk2.A02 == 0L ? 0 : -1))));
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 8:
                                if (i11 == 2) {
                                    int i20 = i15 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                                    iA04 = A06(qk2, bArr, iA06);
                                    int i21 = qk2.A00;
                                    if (i20 == 0) {
                                        if (i21 < 0) {
                                            break;
                                        } else {
                                            if (i21 != 0) {
                                                strA0v = AbstractC50863Ofy.A0v(AbstractC53354QDk.A04, bArr, iA04, i21);
                                                qk2.A04 = strA0v;
                                                iA04 += i21;
                                            }
                                            qk2.A04 = "";
                                        }
                                    } else if (i21 < 0) {
                                        break;
                                    } else {
                                        if (i21 != 0) {
                                            strA0v = AbstractC53649QUt.A00.A02(bArr, iA04, i21);
                                            qk2.A04 = strA0v;
                                            iA04 += i21;
                                        }
                                        qk2.A04 = "";
                                    }
                                    unsafe.putObject(obj, j2, qk2.A04);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 9:
                                if (i11 == 2) {
                                    objA0H = A0H(obj, iA00);
                                    iA04 = A01(qk2, A0F(iA00), objA0H, bArr, iA06, i2);
                                    unsafe.putObject(obj, AbstractC50864Ofz.A0P(this.A0B, iA00), objA0H);
                                    A0P(obj, iA00);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 10:
                                if (i11 == 2) {
                                    iA04 = A05(qk2, bArr, iA06);
                                    unsafe.putObject(obj, j2, qk2.A04);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 12:
                                if (i11 == 0) {
                                    iA04 = A06(qk2, bArr, iA06);
                                    iA05 = qk2.A00;
                                    InterfaceC55759Ro3 interfaceC55759Ro3A0D = A0D(this, iA00);
                                    if ((i15 & Integer.MIN_VALUE) != 0 && interfaceC55759Ro3A0D != null && !interfaceC55759Ro3A0D.BYI(iA05)) {
                                        AbstractC51992PRh abstractC51992PRh2 = (AbstractC51992PRh) obj;
                                        C53935QjF c53935QjF2 = abstractC51992PRh2.A01;
                                        if (c53935QjF2 == C53935QjF.A05) {
                                            c53935QjF2 = new C53935QjF();
                                            abstractC51992PRh2.A01 = c53935QjF2;
                                        }
                                        c53935QjF2.A02(i7 == true ? 1 : 0, C18N.A0l(iA05));
                                    }
                                    unsafe.putInt(obj, j2, iA05);
                                    i8 |= i17;
                                }
                                i5 = i10;
                                break;
                            case 15:
                                if (i11 == 0) {
                                    iA04 = A06(qk2, bArr, iA06);
                                    iA05 = AbstractC50863Ofy.A05(qk2.A00);
                                    unsafe.putInt(obj, j2, iA05);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 16:
                                if (i11 == 0) {
                                    iA04 = A07(qk2, bArr, iA06);
                                    long j3 = qk2.A02;
                                    j = (-(j3 & 1)) ^ (j3 >>> 1);
                                    unsafe.putLong(obj, j2, j);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                            case 17:
                                if (i11 == 3) {
                                    objA0H = A0H(obj, iA00);
                                    iA04 = A02(qk2, A0F(iA00), objA0H, bArr, iA06, i2, (i10 << 3) | 4);
                                    unsafe.putObject(obj, AbstractC50864Ofz.A0P(this.A0B, iA00), objA0H);
                                    A0P(obj, iA00);
                                    i8 |= i17;
                                    i5 = i10;
                                }
                                break;
                        }
                    } else if (iA042 == 27) {
                        if (i11 == 2) {
                            Ry9 ry9Bko = (Ry9) unsafe.getObject(obj, j2);
                            if (!((AbstractC55219Rcj) ry9Bko).A00) {
                                ry9Bko = ry9Bko.Bko(AbstractC50864Ofz.A0E(ry9Bko));
                                unsafe.putObject(obj, j2, ry9Bko);
                            }
                            InterfaceC55998Ru0 interfaceC55998Ru0A0F = A0F(iA00);
                            do {
                                AbstractC51992PRh abstractC51992PRhBlH = interfaceC55998Ru0A0F.BlH();
                                iA04 = A01(qk2, interfaceC55998Ru0A0F, abstractC51992PRhBlH, bArr, iA06, i2);
                                interfaceC55998Ru0A0F.Bi4(abstractC51992PRhBlH);
                                qk2.A04 = abstractC51992PRhBlH;
                                ry9Bko.add(abstractC51992PRhBlH);
                                if (iA04 < i2) {
                                    iA06 = A06(qk2, bArr, iA04);
                                }
                            } while (i7 == qk2.A00);
                        }
                        i5 = i10;
                    } else {
                        if (iA042 > 49) {
                            if (iA042 != 50) {
                                long j4 = iArr2[iA00 + 2] & 1048575;
                                switch (iA042) {
                                    case 51:
                                        if (i11 == 1) {
                                            unsafe.putObject(obj, j2, Double.valueOf(Double.longBitsToDouble(AbstractC50867Og2.A0J(bArr, iA06))));
                                            iA04 = iA06 + 8;
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 52:
                                        if (i11 == 5) {
                                            unsafe.putObject(obj, j2, Float.valueOf(Float.intBitsToFloat(AbstractC50867Og2.A0D(bArr, iA06))));
                                            iA04 = iA06 + 4;
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 53:
                                    case 54:
                                        if (i11 == 0) {
                                            iA04 = A07(qk2, bArr, iA06);
                                            objValueOf = Long.valueOf(qk2.A02);
                                            unsafe.putObject(obj, j2, objValueOf);
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 55:
                                    case 62:
                                        if (i11 == 0) {
                                            iA04 = A06(qk2, bArr, iA06);
                                            objValueOf = Integer.valueOf(qk2.A00);
                                            unsafe.putObject(obj, j2, objValueOf);
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                    case 65:
                                        if (i11 == 1) {
                                            unsafe.putObject(obj, j2, Long.valueOf(AbstractC50867Og2.A0J(bArr, iA06)));
                                            iA04 = iA06 + 8;
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 57:
                                    case 64:
                                        if (i11 == 5) {
                                            unsafe.putObject(obj, j2, Integer.valueOf(AbstractC50867Og2.A0D(bArr, iA06)));
                                            iA04 = iA06 + 4;
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 58:
                                        if (i11 == 0) {
                                            iA04 = A07(qk2, bArr, iA06);
                                            objValueOf = Boolean.valueOf(AnonymousClass001.A1N((qk2.A02 > 0L ? 1 : (qk2.A02 == 0L ? 0 : -1))));
                                            unsafe.putObject(obj, j2, objValueOf);
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 59:
                                        if (i11 == 2) {
                                            iA04 = A06(qk2, bArr, iA06);
                                            int i22 = qk2.A00;
                                            if (i22 == 0) {
                                                unsafe.putObject(obj, j2, "");
                                            } else {
                                                if ((i15 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0) {
                                                    if (AbstractC53649QUt.A00.A01(bArr, iA04, iA04 + i22) != 0) {
                                                        throw Pd3.A01("Protocol message had invalid UTF-8.");
                                                    }
                                                }
                                                unsafe.putObject(obj, j2, AbstractC50863Ofy.A0v(AbstractC53354QDk.A04, bArr, iA04, i22));
                                                iA04 += i22;
                                            }
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 60:
                                        if (i11 == 2) {
                                            objA0G = A0G(i10, iA00, obj);
                                            iA04 = A01(qk2, A0F(iA00), objA0G, bArr, iA06, i2);
                                            A0K(i10, iA00, obj, objA0G);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 61:
                                        if (i11 == 2) {
                                            iA04 = A05(qk2, bArr, iA06);
                                            unsafe.putObject(obj, j2, qk2.A04);
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                        if (i11 != 0) {
                                            iA04 = iA06;
                                            break;
                                        } else {
                                            iA04 = A06(qk2, bArr, iA06);
                                            int i23 = qk2.A00;
                                            InterfaceC55759Ro3 interfaceC55759Ro3A0D2 = A0D(this, iA00);
                                            if (interfaceC55759Ro3A0D2 != null && !interfaceC55759Ro3A0D2.BYI(i23)) {
                                                AbstractC51992PRh abstractC51992PRh3 = (AbstractC51992PRh) obj;
                                                C53935QjF c53935QjF3 = abstractC51992PRh3.A01;
                                                if (c53935QjF3 == C53935QjF.A05) {
                                                    c53935QjF3 = new C53935QjF();
                                                    abstractC51992PRh3.A01 = c53935QjF3;
                                                }
                                                c53935QjF3.A02(i7 == true ? 1 : 0, C18N.A0l(i23));
                                                break;
                                            } else {
                                                unsafe.putObject(obj, j2, Integer.valueOf(i23));
                                                unsafe.putInt(obj, j4, i10);
                                                break;
                                            }
                                        }
                                        break;
                                    case 66:
                                        if (i11 == 0) {
                                            iA04 = A06(qk2, bArr, iA06);
                                            objValueOf = Integer.valueOf(AbstractC50863Ofy.A05(qk2.A00));
                                            unsafe.putObject(obj, j2, objValueOf);
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 67:
                                        if (i11 == 0) {
                                            iA04 = A07(qk2, bArr, iA06);
                                            objValueOf = Long.valueOf(AbstractC50865Og0.A0H(qk2.A02));
                                            unsafe.putObject(obj, j2, objValueOf);
                                            unsafe.putInt(obj, j4, i10);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 68:
                                        if (i11 == 3) {
                                            objA0G = A0G(i10, iA00, obj);
                                            iA04 = A02(qk2, A0F(iA00), objA0G, bArr, iA06, i2, ((i7 == true ? 1 : 0) & (-8)) | 4);
                                            A0K(i10, iA00, obj, objA0G);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                }
                            } else if (i11 == 2) {
                                Object object = unsafe.getObject(obj, j2);
                                if (!((OLB) object).isMutable) {
                                    OLB olbA01 = OLB.A00.A01();
                                    QTe.A00(olbA01, object);
                                    unsafe.putObject(obj, j2, olbA01);
                                }
                                throw AnonymousClass001.A0R("getMetadata");
                            }
                        } else {
                            long j5 = i15;
                            iA04 = iA06;
                            Ry9 ry9Bko2 = (Ry9) unsafe.getObject(obj, j2);
                            if (!((AbstractC55219Rcj) ry9Bko2).A00) {
                                ry9Bko2 = ry9Bko2.Bko(AbstractC50864Ofz.A0E(ry9Bko2));
                                unsafe.putObject(obj, j2, ry9Bko2);
                            }
                            switch (iA042) {
                                case 18:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            throw AnonymousClass001.A0R("addDouble");
                                        }
                                        if (iA04 != i4) {
                                            break;
                                        }
                                    } else if (i11 == 1) {
                                        throw AnonymousClass001.A0R("addDouble");
                                    }
                                    break;
                                case 19:
                                case 36:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            throw AnonymousClass001.A0R("addFloat");
                                        }
                                        if (iA04 != i4) {
                                        }
                                    } else if (i11 == 5) {
                                        throw AnonymousClass001.A0R("addFloat");
                                    }
                                    break;
                                case 20:
                                case 21:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            A07(qk2, bArr, iA04);
                                            throw AnonymousClass001.A0R("addLong");
                                        }
                                        if (iA04 != i4) {
                                        }
                                    } else if (i11 == 0) {
                                        A07(qk2, bArr, iA06);
                                        throw AnonymousClass001.A0R("addLong");
                                    }
                                    break;
                                case 22:
                                case 29:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            A06(qk2, bArr, iA04);
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                        if (iA04 != i4) {
                                        }
                                    }
                                    if (i11 == 0) {
                                        A06(qk2, bArr, iA06);
                                        throw AbstractC50863Ofy.A0i();
                                    }
                                    break;
                                case 23:
                                case 27:
                                case 32:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                case 46:
                                default:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            throw AnonymousClass001.A0R("addLong");
                                        }
                                        if (iA04 != i4) {
                                        }
                                    } else if (i11 == 1) {
                                        throw AnonymousClass001.A0R("addLong");
                                    }
                                    break;
                                case 24:
                                case 31:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                case 45:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                        if (iA04 != i4) {
                                        }
                                    } else if (i11 == 5) {
                                        throw AbstractC50863Ofy.A0i();
                                    }
                                    break;
                                case 25:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            A07(qk2, bArr, iA04);
                                            throw AnonymousClass001.A0R("addBoolean");
                                        }
                                        if (iA04 != i4) {
                                        }
                                    } else if (i11 == 0) {
                                        A07(qk2, bArr, iA06);
                                        throw AnonymousClass001.A0R("addBoolean");
                                    }
                                    break;
                                case 26:
                                    if (i11 == 2) {
                                        long j6 = j5 & 536870912;
                                        iA04 = A06(qk2, bArr, iA06);
                                        int i24 = qk2.A00;
                                        if (j6 != 0) {
                                            if (i24 < 0) {
                                                break;
                                            } else {
                                                do {
                                                    if (i24 == 0) {
                                                        ry9Bko2.add("");
                                                    } else {
                                                        if (AbstractC53649QUt.A00.A01(bArr, iA04, iA04 + i24) != 0) {
                                                            throw Pd3.A01("Protocol message had invalid UTF-8.");
                                                        }
                                                        AbstractC50864Ofz.A1V(AbstractC53354QDk.A04, ry9Bko2, bArr, iA04, i24);
                                                        iA04 += i24;
                                                    }
                                                    if (iA04 >= i2) {
                                                        break;
                                                    } else {
                                                        int iA062 = A06(qk2, bArr, iA04);
                                                        if (i7 != qk2.A00) {
                                                            break;
                                                        } else {
                                                            iA04 = A06(qk2, bArr, iA062);
                                                            i24 = qk2.A00;
                                                        }
                                                    }
                                                } while (i24 >= 0);
                                            }
                                        } else if (i24 < 0) {
                                            break;
                                        } else {
                                            do {
                                                if (i24 == 0) {
                                                    ry9Bko2.add("");
                                                } else {
                                                    AbstractC50864Ofz.A1V(AbstractC53354QDk.A04, ry9Bko2, bArr, iA04, i24);
                                                    iA04 += i24;
                                                }
                                                if (iA04 >= i2) {
                                                    break;
                                                } else {
                                                    int iA063 = A06(qk2, bArr, iA04);
                                                    if (i7 != qk2.A00) {
                                                        break;
                                                    } else {
                                                        iA04 = A06(qk2, bArr, iA063);
                                                        i24 = qk2.A00;
                                                    }
                                                }
                                            } while (i24 >= 0);
                                        }
                                    }
                                    break;
                                case 28:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        int i25 = qk2.A00;
                                        if (i25 < 0) {
                                            break;
                                        } else {
                                            int length2 = bArr.length;
                                            while (i25 <= length2 - iA04) {
                                                if (i25 == 0) {
                                                    ry9Bko2.add(RKS.A00);
                                                } else {
                                                    ry9Bko2.add(RKS.A01(bArr, iA04, i25));
                                                    iA04 += i25;
                                                }
                                                if (iA04 >= i2) {
                                                    break;
                                                } else {
                                                    int iA064 = A06(qk2, bArr, iA04);
                                                    if (i7 != qk2.A00) {
                                                        break;
                                                    } else {
                                                        iA04 = A06(qk2, bArr, iA064);
                                                        i25 = qk2.A00;
                                                        if (i25 < 0) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    break;
                                case 30:
                                case 44:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        int i26 = qk2.A00 + iA04;
                                        if (iA04 >= i26) {
                                            if (iA04 != i26) {
                                                break;
                                            } else {
                                                AbstractC53843Qh9.A00(A0D(this, iA00), this.A09, obj, null, ry9Bko2, i10);
                                                break;
                                            }
                                        } else {
                                            A06(qk2, bArr, iA04);
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                    } else if (i11 == 0) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                case 47:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            A06(qk2, bArr, iA04);
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                        if (iA04 != i4) {
                                        }
                                    } else if (i11 == 0) {
                                        A06(qk2, bArr, iA06);
                                        throw AbstractC50863Ofy.A0i();
                                    }
                                    break;
                                case 34:
                                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                    if (i11 == 2) {
                                        iA04 = A06(qk2, bArr, iA06);
                                        i4 = qk2.A00 + iA04;
                                        if (iA04 < i4) {
                                            A07(qk2, bArr, iA04);
                                            throw AnonymousClass001.A0R("addLong");
                                        }
                                        if (iA04 != i4) {
                                        }
                                    } else if (i11 == 0) {
                                        A07(qk2, bArr, iA06);
                                        throw AnonymousClass001.A0R("addLong");
                                    }
                                    break;
                                case 49:
                                    if (i11 == 3) {
                                        InterfaceC55998Ru0 interfaceC55998Ru0A0F2 = A0F(iA00);
                                        int iA065 = iA06;
                                        int i27 = ((i7 == true ? 1 : 0) & (-8)) | 4;
                                        do {
                                            iA04 = A03(qk2, interfaceC55998Ru0A0F2, bArr, iA065, i2, i27);
                                            ry9Bko2.add(qk2.A04);
                                            if (iA04 >= i2) {
                                                break;
                                            } else {
                                                iA065 = A06(qk2, bArr, iA04);
                                            }
                                        } while (i7 == qk2.A00);
                                    }
                                    break;
                            }
                        }
                        if (iA04 == iA06) {
                            iA06 = iA04;
                        } else {
                            continue;
                            i5 = i10;
                        }
                    }
                } else {
                    iA00 = 0;
                }
                if (i7 == i3) {
                }
                AbstractC51992PRh abstractC51992PRh4 = (AbstractC51992PRh) obj;
                c53935QjF = abstractC51992PRh4.A01;
                if (c53935QjF == C53935QjF.A05) {
                }
                iA04 = A04(qk2, c53935QjF, bArr, i7 == true ? 1 : 0, iA06, i2);
                i6 = iA00;
                i5 = i10;
            } else {
                iA06 = iA04;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0018 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0018 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55998Ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AS4(Object obj, Object obj2) {
        int i;
        boolean z;
        boolean zA05;
        long jA06;
        long jA062;
        boolean z2;
        boolean zA0J;
        int length = this.A0B.length;
        while (i < length) {
            int[] iArr = this.A0B;
            int i2 = iArr[i + 1];
            long jA0H = AbstractC50863Ofy.A0H(i2);
            switch (AbstractC50863Ofy.A04(i2)) {
                case 0:
                    if (A0Q(i, obj) != A0Q(i, obj2)) {
                        break;
                    } else {
                        AbstractC53788QbG abstractC53788QbG = UnsafeUtil.A01;
                        jA06 = Double.doubleToLongBits(abstractC53788QbG.A02(obj, jA0H));
                        jA062 = Double.doubleToLongBits(abstractC53788QbG.A02(obj2, jA0H));
                        if (jA06 == jA062) {
                            break;
                        }
                    }
                case 1:
                    if (A0Q(i, obj) != A0Q(i, obj2)) {
                        break;
                    } else {
                        AbstractC53788QbG abstractC53788QbG2 = UnsafeUtil.A01;
                        int iFloatToIntBits = Float.floatToIntBits(abstractC53788QbG2.A03(obj, jA0H));
                        zA0J = Float.floatToIntBits(abstractC53788QbG2.A03(obj2, jA0H));
                        z2 = iFloatToIntBits;
                        if (z2 != zA0J) {
                            break;
                        }
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0Q(i, obj) != A0Q(i, obj2)) {
                        break;
                    } else {
                        AbstractC53788QbG abstractC53788QbG3 = UnsafeUtil.A01;
                        jA06 = abstractC53788QbG3.A06(obj, jA0H);
                        jA062 = abstractC53788QbG3.A06(obj2, jA0H);
                        if (jA06 == jA062) {
                        }
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (A0Q(i, obj) != A0Q(i, obj2)) {
                        break;
                    } else {
                        AbstractC53788QbG abstractC53788QbG4 = UnsafeUtil.A01;
                        int iA05 = abstractC53788QbG4.A05(obj, jA0H);
                        zA0J = abstractC53788QbG4.A05(obj2, jA0H);
                        z2 = iA05;
                        if (z2 != zA0J) {
                        }
                    }
                    break;
                case 7:
                    if (A0Q(i, obj) != A0Q(i, obj2)) {
                        break;
                    } else {
                        AbstractC53788QbG abstractC53788QbG5 = UnsafeUtil.A01;
                        boolean zA0J2 = abstractC53788QbG5.A0J(obj, jA0H);
                        zA0J = abstractC53788QbG5.A0J(obj2, jA0H);
                        z2 = zA0J2;
                        if (z2 != zA0J) {
                        }
                    }
                    break;
                case 8:
                case 9:
                case 10:
                case 17:
                    boolean zA0Q = A0Q(i, obj);
                    zA05 = A0Q(i, obj2);
                    z = zA0Q;
                    if (z != zA05) {
                        break;
                    }
                    AbstractC53788QbG abstractC53788QbG6 = UnsafeUtil.A01;
                    Object objA07 = abstractC53788QbG6.A07(obj, jA0H);
                    Object objA072 = abstractC53788QbG6.A07(obj2, jA0H);
                    QZD qzd = AbstractC53843Qh9.A01;
                    i = (objA07 == objA072 || (objA07 != null && objA07.equals(objA072))) ? i + 3 : 0;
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
                    AbstractC53788QbG abstractC53788QbG62 = UnsafeUtil.A01;
                    Object objA073 = abstractC53788QbG62.A07(obj, jA0H);
                    Object objA0722 = abstractC53788QbG62.A07(obj2, jA0H);
                    QZD qzd2 = AbstractC53843Qh9.A01;
                    if (objA073 == objA0722) {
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
                    long jA0Q = AbstractC50864Ofz.A0Q(iArr, i);
                    AbstractC53788QbG abstractC53788QbG7 = UnsafeUtil.A01;
                    int iA052 = abstractC53788QbG7.A05(obj, jA0Q);
                    zA05 = abstractC53788QbG7.A05(obj2, jA0Q);
                    z = iA052;
                    if (z != zA05) {
                    }
                    AbstractC53788QbG abstractC53788QbG622 = UnsafeUtil.A01;
                    Object objA0732 = abstractC53788QbG622.A07(obj, jA0H);
                    Object objA07222 = abstractC53788QbG622.A07(obj2, jA0H);
                    QZD qzd22 = AbstractC53843Qh9.A01;
                    if (objA0732 == objA07222) {
                    }
                    break;
                default:
            }
        }
        return ((AbstractC51992PRh) obj).A01.equals(((AbstractC51992PRh) obj2).A01);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x064c A[PHI: r0 r9
      0x064c: PHI (r0v166 int) = (r0v13 int), (r0v24 int), (r0v168 int) binds: [B:279:0x064a, B:246:0x058e, B:53:0x0147] A[DONT_GENERATE, DONT_INLINE]
      0x064c: PHI (r9v88 int) = (r9v5 int), (r9v11 int), (r9v90 int) binds: [B:279:0x064a, B:246:0x058e, B:53:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0651 A[PHI: r9
      0x0651: PHI (r9v89 int) = (r9v5 int), (r9v11 int), (r9v90 int) binds: [B:279:0x064a, B:246:0x058e, B:53:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x003c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x003c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x003c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v46, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v50, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.CharSequence, java.lang.String] */
    @Override // p000X.InterfaceC55998Ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int BD8(Object obj) {
        int i;
        int i2;
        int iA02;
        int iA022;
        int iA01;
        int iA012;
        boolean zA0T;
        boolean zA0T2;
        Object object;
        int iA0A;
        int iA023;
        int length;
        int iA00;
        int length2;
        int iA002;
        int iA0A2;
        int length3;
        Unsafe unsafe = A0E;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.A0B;
            if (i >= iArr.length) {
                return i5 + ((AbstractC51992PRh) obj).A01.A01();
            }
            int i6 = iArr[i + 1];
            int iA04 = AbstractC50863Ofy.A04(i6);
            int i7 = iArr[i];
            int i8 = iArr[i + 2];
            int i9 = i8 & 1048575;
            if (iA04 <= 17) {
                if (i9 != i3) {
                    i4 = i9 == 1048575 ? 0 : unsafe.getInt(obj, i9);
                    i3 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j = i6 & 1048575;
            PgA[] pgAArr = PgA.A00;
            switch (iA04) {
                case 0:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 8;
                        i5 += iA02;
                    }
                case 1:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 4;
                        i5 += iA02;
                    }
                case 2:
                    if (A0T(obj, i, i3, i4, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A01(j2);
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 3:
                    if (A0T(obj, i, i3, i4, i2)) {
                        long j3 = unsafe.getLong(obj, j);
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A01(j3);
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 4:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA012 = unsafe.getInt(obj, j);
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = iA012 >= 0 ? C51995PRk.A00(iA012) : 10;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 5:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 8;
                        i5 += iA02;
                    }
                case 6:
                    zA0T = A0T(obj, i, i3, i4, i2);
                    if (!zA0T) {
                        iA02 = AbstractC54024QmR.A02(i7) + 4;
                        i5 += iA02;
                    }
                case 7:
                    zA0T2 = A0T(obj, i, i3, i4, i2);
                    if (!zA0T2) {
                        iA02 = AbstractC54024QmR.A02(i7) + 1;
                        i5 += iA02;
                    }
                case 8:
                    if (A0T(obj, i, i3, i4, i2)) {
                        object = unsafe.getObject(obj, j);
                        if (object instanceof RKS) {
                            String strA00 = (String) object;
                            int iA024 = AbstractC54024QmR.A02(i7);
                            try {
                                strA00 = AbstractC53649QUt.A00(strA00);
                                length3 = strA00;
                            } catch (C52320Pkb unused) {
                                length3 = strA00.getBytes(AbstractC53354QDk.A04).length;
                            }
                            iA02 = iA024 + C51995PRk.A00(length3) + length3;
                        } else {
                            iA02 = AbstractC54024QmR.A02(i7) + AbstractC54024QmR.A03((RKS) object);
                        }
                        i5 += iA02;
                    }
                case 9:
                    if (A0T(obj, i, i3, i4, i2)) {
                        Object object2 = unsafe.getObject(obj, j);
                        InterfaceC55998Ru0 interfaceC55998Ru0A0F = A0F(i);
                        QZD qzd = AbstractC53843Qh9.A01;
                        iA022 = AbstractC54024QmR.A02(i7);
                        int iA08 = ((RFG) ((InterfaceC56192Rxq) object2)).A08(interfaceC55998Ru0A0F);
                        iA01 = C51995PRk.A00(iA08) + iA08;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 10:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA02 = AbstractC54024QmR.A02(i7) + AbstractC54024QmR.A03((RKS) unsafe.getObject(obj, j));
                        i5 += iA02;
                    }
                case 11:
                    if (A0T(obj, i, i3, i4, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A00(i10);
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 12:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA012 = unsafe.getInt(obj, j);
                        iA022 = AbstractC54024QmR.A02(i7);
                        if (iA012 >= 0) {
                        }
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    break;
                case 13:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 4;
                        i5 += iA02;
                    }
                case 14:
                    if (A0T(obj, i, i3, i4, i2)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 8;
                        i5 += iA02;
                    }
                case 15:
                    if (A0T(obj, i, i3, i4, i2)) {
                        int i11 = unsafe.getInt(obj, j);
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A00((i11 >> 31) ^ (i11 << 1));
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 16:
                    if (A0T(obj, i, i3, i4, i2)) {
                        long j4 = unsafe.getLong(obj, j);
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A01((j4 >> 63) ^ (j4 << 1));
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 17:
                    if (A0T(obj, i, i3, i4, i2)) {
                        InterfaceC56192Rxq interfaceC56192Rxq = (InterfaceC56192Rxq) unsafe.getObject(obj, j);
                        InterfaceC55998Ru0 interfaceC55998Ru0A0F2 = A0F(i);
                        iA022 = AbstractC54024QmR.A02(i7) * 2;
                        iA01 = ((RFG) interfaceC56192Rxq).A08(interfaceC55998Ru0A0F2);
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 18:
                case 23:
                case 32:
                    int iA0A3 = A0A((List) unsafe.getObject(obj, j));
                    iA02 = iA0A3 != 0 ? iA0A3 * (AbstractC54024QmR.A02(i7) + 8) : 0;
                    i5 += iA02;
                case 19:
                case 24:
                case 31:
                    int iA0A4 = A0A((List) unsafe.getObject(obj, j));
                    iA02 = 0;
                    if (iA0A4 != 0) {
                        iA02 = iA0A4 * (AbstractC54024QmR.A02(i7) + 4);
                    }
                    i5 += iA02;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    if (A0A(list) != 0) {
                        int size = list.size();
                        iA022 = 0;
                        if (size != 0) {
                            for (int i12 = 0; i12 < size; i12++) {
                                iA022 += C51995PRk.A01(ECI.A08(list, i12));
                            }
                        }
                        iA01 = list.size() * AbstractC54024QmR.A02(i7);
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    i5 += iA02;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    iA0A = A0A(list2);
                    if (iA0A != 0) {
                        int size2 = list2.size();
                        iA022 = 0;
                        if (size2 != 0) {
                            for (int i13 = 0; i13 < size2; i13++) {
                                iA022 += C51995PRk.A01(ECI.A08(list2, i13));
                            }
                        }
                        iA023 = AbstractC54024QmR.A02(i7);
                        iA01 = iA0A * iA023;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    i5 += iA02;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    iA0A = A0A(list3);
                    if (iA0A != 0) {
                        QZD qzd2 = AbstractC53843Qh9.A01;
                        int size3 = list3.size();
                        iA022 = 0;
                        if (size3 != 0) {
                            for (int i14 = 0; i14 < size3; i14++) {
                                int iA06 = AbstractC93754aD.A06(list3, i14);
                                boolean z = C51995PRk.A05;
                                iA022 += iA06 >= 0 ? C51995PRk.A00(iA06) : 10;
                            }
                        }
                        iA023 = AbstractC54024QmR.A02(i7);
                        iA01 = iA0A * iA023;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    i5 += iA02;
                case 25:
                    int iA0A5 = A0A((List) unsafe.getObject(obj, j));
                    if (iA0A5 != 0) {
                        iA02 = iA0A5 * (AbstractC54024QmR.A02(i7) + 1);
                    }
                    i5 += iA02;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int iA0A6 = A0A(list4);
                    int i15 = 0;
                    if (iA0A6 != 0) {
                        iA02 = AbstractC54024QmR.A02(i7) * iA0A6;
                        if (list4 instanceof InterfaceC56204Ry5) {
                            InterfaceC56204Ry5 interfaceC56204Ry5 = (InterfaceC56204Ry5) list4;
                            while (i15 < iA0A6) {
                                Object objB8U = interfaceC56204Ry5.B8U(i15);
                                if (objB8U instanceof RKS) {
                                    iA002 = AbstractC54024QmR.A03((RKS) objB8U);
                                } else {
                                    String strA002 = (String) objB8U;
                                    try {
                                        strA002 = AbstractC53649QUt.A00(strA002);
                                        length2 = strA002;
                                    } catch (C52320Pkb unused2) {
                                        length2 = strA002.getBytes(AbstractC53354QDk.A04).length;
                                    }
                                    iA002 = C51995PRk.A00(length2) + length2;
                                }
                                iA02 += iA002;
                                i15++;
                            }
                        } else {
                            while (i15 < iA0A6) {
                                Object obj2 = list4.get(i15);
                                if (obj2 instanceof RKS) {
                                    iA00 = AbstractC54024QmR.A03((RKS) obj2);
                                } else {
                                    String strA003 = (String) obj2;
                                    try {
                                        strA003 = AbstractC53649QUt.A00(strA003);
                                        length = strA003;
                                    } catch (C52320Pkb unused3) {
                                        length = strA003.getBytes(AbstractC53354QDk.A04).length;
                                    }
                                    iA00 = C51995PRk.A00(length) + length;
                                }
                                iA02 += iA00;
                                i15++;
                            }
                        }
                    }
                    i5 += iA02;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(obj, j);
                    InterfaceC55998Ru0 interfaceC55998Ru0A0F3 = A0F(i);
                    int iA0A7 = A0A(list5);
                    if (iA0A7 != 0) {
                        iA02 = AbstractC54024QmR.A02(i7) * iA0A7;
                        for (int i16 = 0; i16 < iA0A7; i16++) {
                            int iA082 = ((RFG) ((InterfaceC56192Rxq) list5.get(i16))).A08(interfaceC55998Ru0A0F3);
                            iA02 += C51995PRk.A00(iA082) + iA082;
                        }
                    }
                    i5 += iA02;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int iA0A8 = A0A(list6);
                    if (iA0A8 != 0) {
                        iA02 = iA0A8 * AbstractC54024QmR.A02(i7);
                        for (int i17 = 0; i17 < list6.size(); i17++) {
                            iA02 += AbstractC54024QmR.A03((RKS) list6.get(i17));
                        }
                    }
                    i5 += iA02;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(obj, j);
                    iA0A = A0A(list7);
                    if (iA0A != 0) {
                        int size4 = list7.size();
                        iA022 = 0;
                        if (size4 != 0) {
                            for (int i18 = 0; i18 < size4; i18++) {
                                iA022 += C51995PRk.A00(AbstractC93754aD.A06(list7, i18));
                            }
                        }
                        iA023 = AbstractC54024QmR.A02(i7);
                        iA01 = iA0A * iA023;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    i5 += iA02;
                case 30:
                    List list8 = (List) unsafe.getObject(obj, j);
                    iA0A = A0A(list8);
                    if (iA0A != 0) {
                        QZD qzd3 = AbstractC53843Qh9.A01;
                        int size5 = list8.size();
                        iA022 = 0;
                        if (size5 != 0) {
                            for (int i19 = 0; i19 < size5; i19++) {
                                int iA062 = AbstractC93754aD.A06(list8, i19);
                                boolean z2 = C51995PRk.A05;
                                iA022 += iA062 >= 0 ? C51995PRk.A00(iA062) : 10;
                            }
                        }
                        iA023 = AbstractC54024QmR.A02(i7);
                        iA01 = iA0A * iA023;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    i5 += iA02;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    List list9 = (List) unsafe.getObject(obj, j);
                    iA0A = A0A(list9);
                    if (iA0A != 0) {
                        int size6 = list9.size();
                        iA022 = 0;
                        if (size6 != 0) {
                            for (int i20 = 0; i20 < size6; i20++) {
                                iA022 += C51995PRk.A00(AbstractC50865Og0.A0E(list9, i20));
                            }
                        }
                        iA023 = AbstractC54024QmR.A02(i7);
                        iA01 = iA0A * iA023;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    i5 += iA02;
                case 34:
                    List list10 = (List) unsafe.getObject(obj, j);
                    iA0A = A0A(list10);
                    if (iA0A != 0) {
                        QZD qzd4 = AbstractC53843Qh9.A01;
                        int size7 = list10.size();
                        iA022 = 0;
                        if (size7 != 0) {
                            for (int i21 = 0; i21 < size7; i21++) {
                                iA022 += C51995PRk.A01(AbstractC50865Og0.A0J(list10, i21));
                            }
                        }
                        iA023 = AbstractC54024QmR.A02(i7);
                        iA01 = iA0A * iA023;
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                    i5 += iA02;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                case 46:
                    iA0A2 = A0A((List) unsafe.getObject(obj, j)) * 8;
                    if (iA0A2 <= 0) {
                        iA02 = AbstractC54024QmR.A02(i7) + C51995PRk.A00(iA0A2) + iA0A2;
                        i5 += iA02;
                    }
                case 36:
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                case 45:
                    iA0A2 = A0A((List) unsafe.getObject(obj, j)) * 4;
                    if (iA0A2 <= 0) {
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int iA0A9 = A0A(list11);
                    if (iA0A9 != 0) {
                        iA0A2 = 0;
                        for (int i22 = 0; i22 < iA0A9; i22++) {
                            iA0A2 += C51995PRk.A01(ECI.A08(list11, i22));
                        }
                        if (iA0A2 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int iA0A10 = A0A(list12);
                    if (iA0A10 != 0) {
                        iA0A2 = 0;
                        for (int i23 = 0; i23 < iA0A10; i23++) {
                            iA0A2 += C51995PRk.A01(ECI.A08(list12, i23));
                        }
                        if (iA0A2 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    List list13 = (List) unsafe.getObject(obj, j);
                    QZD qzd5 = AbstractC53843Qh9.A01;
                    int size8 = list13.size();
                    if (size8 != 0) {
                        iA0A2 = 0;
                        for (int i24 = 0; i24 < size8; i24++) {
                            int iA063 = AbstractC93754aD.A06(list13, i24);
                            boolean z3 = C51995PRk.A05;
                            iA0A2 += iA063 >= 0 ? C51995PRk.A00(iA063) : 10;
                        }
                        if (iA0A2 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    iA0A2 = A0A((List) unsafe.getObject(obj, j));
                    if (iA0A2 <= 0) {
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    List list14 = (List) unsafe.getObject(obj, j);
                    int iA0A11 = A0A(list14);
                    if (iA0A11 != 0) {
                        iA0A2 = 0;
                        for (int i25 = 0; i25 < iA0A11; i25++) {
                            iA0A2 += C51995PRk.A00(AbstractC93754aD.A06(list14, i25));
                        }
                        if (iA0A2 <= 0) {
                        }
                    }
                    break;
                case 44:
                    List list15 = (List) unsafe.getObject(obj, j);
                    QZD qzd6 = AbstractC53843Qh9.A01;
                    int size9 = list15.size();
                    if (size9 != 0) {
                        iA0A2 = 0;
                        for (int i26 = 0; i26 < size9; i26++) {
                            int iA064 = AbstractC93754aD.A06(list15, i26);
                            boolean z4 = C51995PRk.A05;
                            iA0A2 += iA064 >= 0 ? C51995PRk.A00(iA064) : 10;
                        }
                        if (iA0A2 <= 0) {
                        }
                    }
                    break;
                case 47:
                    List list16 = (List) unsafe.getObject(obj, j);
                    int iA0A12 = A0A(list16);
                    if (iA0A12 != 0) {
                        iA0A2 = 0;
                        for (int i27 = 0; i27 < iA0A12; i27++) {
                            iA0A2 += C51995PRk.A00(AbstractC50865Og0.A0E(list16, i27));
                        }
                        if (iA0A2 <= 0) {
                        }
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    List list17 = (List) unsafe.getObject(obj, j);
                    QZD qzd7 = AbstractC53843Qh9.A01;
                    int size10 = list17.size();
                    if (size10 != 0) {
                        iA0A2 = 0;
                        for (int i28 = 0; i28 < size10; i28++) {
                            iA0A2 += C51995PRk.A01(AbstractC50865Og0.A0J(list17, i28));
                        }
                        if (iA0A2 <= 0) {
                        }
                    }
                    break;
                case 49:
                    List list18 = (List) unsafe.getObject(obj, j);
                    InterfaceC55998Ru0 interfaceC55998Ru0A0F4 = A0F(i);
                    int iA0A13 = A0A(list18);
                    if (iA0A13 != 0) {
                        iA02 = 0;
                        for (int i29 = 0; i29 < iA0A13; i29++) {
                            iA02 += (AbstractC54024QmR.A02(i7) * 2) + ((RFG) ((InterfaceC56192Rxq) list18.get(i29))).A08(interfaceC55998Ru0A0F4);
                        }
                    }
                    i5 += iA02;
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    AbstractMap abstractMap = (AbstractMap) unsafe.getObject(obj, j);
                    if (!abstractMap.isEmpty()) {
                        Iterator itA10 = AnonymousClass001.A10(abstractMap);
                        if (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            entryA13.getKey();
                            entryA13.getValue();
                            throw AnonymousClass001.A0R("computeMessageSize");
                        }
                    }
                    i5 += iA02;
                case 51:
                    if (A0S(obj, i7, i)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 8;
                        i5 += iA02;
                    }
                case 52:
                    if (A0S(obj, i7, i)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 4;
                        i5 += iA02;
                    }
                case 53:
                    i = A0S(obj, i7, i) ? 0 : i + 3;
                    long jA07 = AnonymousClass001.A07(AbstractC53788QbG.A00(obj, j));
                    iA022 = AbstractC54024QmR.A02(i7);
                    iA01 = C51995PRk.A01(jA07);
                    iA02 = iA022 + iA01;
                    i5 += iA02;
                case 54:
                    if (!A0S(obj, i7, i)) {
                    }
                    long jA072 = AnonymousClass001.A07(AbstractC53788QbG.A00(obj, j));
                    iA022 = AbstractC54024QmR.A02(i7);
                    iA01 = C51995PRk.A01(jA072);
                    iA02 = iA022 + iA01;
                    i5 += iA02;
                case 55:
                    if (!A0S(obj, i7, i)) {
                    }
                    iA012 = AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j));
                    iA022 = AbstractC54024QmR.A02(i7);
                    if (iA012 < 0) {
                    }
                    iA02 = iA022 + iA01;
                    i5 += iA02;
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0S(obj, i7, i)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 8;
                        i5 += iA02;
                    }
                case 57:
                    zA0T = A0S(obj, i7, i);
                    if (!zA0T) {
                    }
                    break;
                case 58:
                    zA0T2 = A0S(obj, i7, i);
                    if (!zA0T2) {
                    }
                    break;
                case 59:
                    if (A0S(obj, i7, i)) {
                        object = unsafe.getObject(obj, j);
                        if (object instanceof RKS) {
                        }
                        i5 += iA02;
                    }
                    break;
                case 60:
                    if (A0S(obj, i7, i)) {
                        Object object3 = unsafe.getObject(obj, j);
                        InterfaceC55998Ru0 interfaceC55998Ru0A0F5 = A0F(i);
                        QZD qzd8 = AbstractC53843Qh9.A01;
                        int iA025 = AbstractC54024QmR.A02(i7);
                        int iA083 = ((RFG) ((InterfaceC56192Rxq) object3)).A08(interfaceC55998Ru0A0F5);
                        iA02 = iA025 + C51995PRk.A00(iA083) + iA083;
                        i5 += iA02;
                    }
                case 61:
                    if (A0S(obj, i7, i)) {
                        iA02 = AbstractC54024QmR.A02(i7) + AbstractC54024QmR.A03((RKS) unsafe.getObject(obj, j));
                        i5 += iA02;
                    }
                case 62:
                    if (A0S(obj, i7, i)) {
                        int iA013 = AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j));
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A00(iA013);
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (!A0S(obj, i7, i)) {
                    }
                    iA012 = AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j));
                    iA022 = AbstractC54024QmR.A02(i7);
                    if (iA012 < 0) {
                    }
                    iA02 = iA022 + iA01;
                    i5 += iA02;
                    break;
                case 64:
                    if (A0S(obj, i7, i)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 4;
                        i5 += iA02;
                    }
                case 65:
                    if (A0S(obj, i7, i)) {
                        iA02 = AbstractC54024QmR.A02(i7) + 8;
                        i5 += iA02;
                    }
                case 66:
                    if (A0S(obj, i7, i)) {
                        int iA014 = AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j));
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A00((iA014 >> 31) ^ (iA014 << 1));
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 67:
                    if (A0S(obj, i7, i)) {
                        long jA073 = AnonymousClass001.A07(AbstractC53788QbG.A00(obj, j));
                        iA022 = AbstractC54024QmR.A02(i7);
                        iA01 = C51995PRk.A01((jA073 >> 63) ^ (jA073 << 1));
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                case 68:
                    if (A0S(obj, i7, i)) {
                        InterfaceC56192Rxq interfaceC56192Rxq2 = (InterfaceC56192Rxq) unsafe.getObject(obj, j);
                        InterfaceC55998Ru0 interfaceC55998Ru0A0F6 = A0F(i);
                        iA022 = AbstractC54024QmR.A02(i7) * 2;
                        iA01 = ((RFG) interfaceC56192Rxq2).A08(interfaceC55998Ru0A0F6);
                        iA02 = iA022 + iA01;
                        i5 += iA02;
                    }
                default:
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    @Override // p000X.InterfaceC55998Ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int BS4(Object message) {
        int i;
        double dA02;
        float fA03;
        long jA06;
        int iA05;
        boolean zA0J;
        int length = this.A0B.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int[] iArr = this.A0B;
            int i3 = iArr[i2 + 1];
            int i4 = iArr[i2];
            long jA0H = AbstractC50863Ofy.A0H(i3);
            switch (AbstractC50863Ofy.A04(i3)) {
                case 0:
                    i = iHashCode * 53;
                    dA02 = UnsafeUtil.A01.A02(message, jA0H);
                    jA06 = Double.doubleToLongBits(dA02);
                    Charset charset = AbstractC53354QDk.A04;
                    iA05 = C18O.A00(jA06);
                    iHashCode = i + iA05;
                    break;
                case 1:
                    i = iHashCode * 53;
                    fA03 = UnsafeUtil.A01.A03(message, jA0H);
                    iA05 = Float.floatToIntBits(fA03);
                    iHashCode = i + iA05;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i = iHashCode * 53;
                    jA06 = UnsafeUtil.A01.A06(message, jA0H);
                    Charset charset2 = AbstractC53354QDk.A04;
                    iA05 = C18O.A00(jA06);
                    iHashCode = i + iA05;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i = iHashCode * 53;
                    iA05 = UnsafeUtil.A01.A05(message, jA0H);
                    iHashCode = i + iA05;
                    break;
                case 7:
                    i = iHashCode * 53;
                    zA0J = UnsafeUtil.A01.A0J(message, jA0H);
                    Charset charset3 = AbstractC53354QDk.A04;
                    iA05 = 1237;
                    if (zA0J) {
                        iA05 = 1231;
                    }
                    iHashCode = i + iA05;
                    break;
                case 8:
                    i = iHashCode * 53;
                    iA05 = ((String) AbstractC53788QbG.A00(message, jA0H)).hashCode();
                    iHashCode = i + iA05;
                    break;
                case 9:
                case 17:
                    Object objA00 = AbstractC53788QbG.A00(message, jA0H);
                    iHashCode = (iHashCode * 53) + (objA00 != null ? objA00.hashCode() : 37);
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
                    i = iHashCode * 53;
                    iA05 = AbstractC53788QbG.A00(message, jA0H).hashCode();
                    iHashCode = i + iA05;
                    break;
                case 51:
                    if (A0S(message, i4, i2)) {
                        i = iHashCode * 53;
                        dA02 = AbstractC50863Ofy.A01(AbstractC53788QbG.A00(message, jA0H));
                        jA06 = Double.doubleToLongBits(dA02);
                        Charset charset22 = AbstractC53354QDk.A04;
                        iA05 = C18O.A00(jA06);
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A0S(message, i4, i2)) {
                        i = iHashCode * 53;
                        fA03 = C18N.A00(AbstractC53788QbG.A00(message, jA0H));
                        iA05 = Float.floatToIntBits(fA03);
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 53:
                case 54:
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                case 65:
                case 67:
                    if (A0S(message, i4, i2)) {
                        i = iHashCode * 53;
                        jA06 = AnonymousClass001.A07(AbstractC53788QbG.A00(message, jA0H));
                        Charset charset222 = AbstractC53354QDk.A04;
                        iA05 = C18O.A00(jA06);
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 55:
                case 57:
                case 62:
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                case 64:
                case 66:
                    if (A0S(message, i4, i2)) {
                        i = iHashCode * 53;
                        iA05 = AnonymousClass001.A01(AbstractC53788QbG.A00(message, jA0H));
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A0S(message, i4, i2)) {
                        i = iHashCode * 53;
                        zA0J = AnonymousClass001.A1U(AbstractC53788QbG.A00(message, jA0H));
                        Charset charset32 = AbstractC53354QDk.A04;
                        iA05 = 1237;
                        if (zA0J) {
                        }
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!A0S(message, i4, i2)) {
                        break;
                    }
                    i = iHashCode * 53;
                    iA05 = ((String) AbstractC53788QbG.A00(message, jA0H)).hashCode();
                    iHashCode = i + iA05;
                    break;
                case 60:
                case 61:
                case 68:
                    if (!A0S(message, i4, i2)) {
                        break;
                    }
                    i = iHashCode * 53;
                    iA05 = AbstractC53788QbG.A00(message, jA0H).hashCode();
                    iHashCode = i + iA05;
                    break;
            }
        }
        return C18N.A07(((AbstractC51992PRh) message).A01, iHashCode * 53);
    }

    @Override // p000X.InterfaceC55998Ru0
    public final boolean BYN(Object message) {
        boolean zA0T;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.A00) {
            int i4 = this.A0C[i3];
            int[] iArr = this.A0B;
            int i5 = iArr[i4];
            int i6 = iArr[i4 + 1];
            int i7 = iArr[i4 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 == i) {
                i8 = i;
            } else if (i8 != 1048575) {
                i2 = A0E.getInt(message, i8);
            }
            if ((268435456 & i6) == 0 || A0T(message, i4, i8, i2, i9)) {
                int iA04 = AbstractC50863Ofy.A04(i6);
                if (iA04 == 9 || iA04 == 17) {
                    zA0T = A0T(message, i4, i8, i2, i9);
                } else {
                    if (iA04 != 27) {
                        if (iA04 == 60 || iA04 == 68) {
                            zA0T = A0S(message, i5, i4);
                        } else {
                            if (iA04 != 49) {
                                if (iA04 == 50 && !((OLB) AbstractC53788QbG.A00(message, i6 & 1048575)).isEmpty()) {
                                    throw AnonymousClass001.A0R("getMetadata");
                                }
                            }
                            i3++;
                            i = i8;
                        }
                    }
                    List list = (List) AbstractC53788QbG.A00(message, i6 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC55998Ru0 interfaceC55998Ru0A0F = A0F(i4);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (interfaceC55998Ru0A0F.BYN(list.get(i10))) {
                            }
                        }
                    }
                    i3++;
                    i = i8;
                }
                if (zA0T && !A0F(i4).BYN(AbstractC53788QbG.A00(message, i6 & 1048575))) {
                    return false;
                }
                i3++;
                i = i8;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0041 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55998Ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bi4(Object message) {
        boolean zA0Q;
        Object objUnmodifiableList;
        if (A0R(message)) {
            if (message instanceof AbstractC51992PRh) {
                AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) message;
                abstractC51992PRh.A00 = Integer.MAX_VALUE | (abstractC51992PRh.A00 & Integer.MIN_VALUE);
                ((RFG) abstractC51992PRh).A00 = 0;
                abstractC51992PRh.A00 = Integer.MAX_VALUE;
            }
            int length = this.A0B.length;
            for (int i = 0; i < length; i += 3) {
                int[] iArr = this.A0B;
                int i2 = iArr[i + 1];
                long jA0H = AbstractC50863Ofy.A0H(i2);
                int iA04 = AbstractC50863Ofy.A04(i2);
                if (iA04 == 9) {
                    zA0Q = A0Q(i, message);
                    if (zA0Q) {
                        A0F(i).Bi4(A0E.getObject(message, jA0H));
                    }
                } else if (iA04 == 60 || iA04 == 68) {
                    zA0Q = A0S(message, iArr[i], i);
                    if (zA0Q) {
                    }
                } else {
                    switch (iA04) {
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
                            boolean z = this.A05 instanceof PTE;
                            Object objA00 = AbstractC53788QbG.A00(message, jA0H);
                            if (!z) {
                                List list = (List) objA00;
                                if (list instanceof InterfaceC56204Ry5) {
                                    objUnmodifiableList = ((InterfaceC56204Ry5) list).BLw();
                                } else if (ECK.A1b(PTF.A00, list)) {
                                    break;
                                } else {
                                    objUnmodifiableList = Collections.unmodifiableList(list);
                                }
                                UnsafeUtil.A05(message, jA0H, objUnmodifiableList);
                                break;
                            } else {
                                AbstractC55219Rcj abstractC55219Rcj = (AbstractC55219Rcj) ((Ry9) objA00);
                                if (abstractC55219Rcj.A00) {
                                    abstractC55219Rcj.A00 = false;
                                    break;
                                } else {
                                    continue;
                                }
                            }
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            Unsafe unsafe = A0E;
                            Object object = unsafe.getObject(message, jA0H);
                            if (object != null) {
                                ((OLB) object).isMutable = false;
                                unsafe.putObject(message, jA0H, object);
                                break;
                            } else {
                                continue;
                            }
                    }
                    if (zA0Q) {
                    }
                }
            }
            C53935QjF c53935QjF = ((AbstractC51992PRh) message).A01;
            if (c53935QjF.A02) {
                c53935QjF.A02 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    @Override // p000X.InterfaceC55998Ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bjz(Object message, Object other) {
        long jA0H;
        Unsafe unsafe;
        Object object;
        InterfaceC55998Ru0 interfaceC55998Ru0A0F;
        Object object2;
        A0N(message);
        if (other == null) {
            throw new NullPointerException();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.A0B;
            if (i >= iArr.length) {
                AbstractC53843Qh9.A01(message, other);
                return;
            }
            int i2 = i + 1;
            int i3 = iArr[i2];
            long jA0H2 = AbstractC50863Ofy.A0H(i3);
            int i4 = iArr[i];
            switch (AbstractC50863Ofy.A04(i3)) {
                case 0:
                    if (A0Q(i, other)) {
                        AbstractC53788QbG abstractC53788QbG = UnsafeUtil.A01;
                        abstractC53788QbG.A0A(message, jA0H2, abstractC53788QbG.A02(other, jA0H2));
                        A0P(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 1:
                    if (A0Q(i, other)) {
                        AbstractC53788QbG abstractC53788QbG2 = UnsafeUtil.A01;
                        abstractC53788QbG2.A0B(message, jA0H2, abstractC53788QbG2.A03(other, jA0H2));
                        A0P(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0Q(i, other)) {
                        AbstractC53788QbG abstractC53788QbG3 = UnsafeUtil.A01;
                        abstractC53788QbG3.A0D(message, jA0H2, abstractC53788QbG3.A06(other, jA0H2));
                        A0P(message, i);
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
                    if (A0Q(i, other)) {
                        UnsafeUtil.A04(message, jA0H2, UnsafeUtil.A01.A05(other, jA0H2));
                        A0P(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 7:
                    if (A0Q(i, other)) {
                        AbstractC53788QbG abstractC53788QbG4 = UnsafeUtil.A01;
                        abstractC53788QbG4.A0F(message, jA0H2, abstractC53788QbG4.A0J(other, jA0H2));
                        A0P(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 8:
                case 10:
                    if (A0Q(i, other)) {
                        UnsafeUtil.A05(message, jA0H2, AbstractC53788QbG.A00(other, jA0H2));
                        A0P(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 9:
                case 17:
                    if (A0Q(i, other)) {
                        jA0H = AbstractC50863Ofy.A0H(this.A0B[i2]);
                        unsafe = A0E;
                        object = unsafe.getObject(other, jA0H);
                        if (object == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Source subfield ");
                            sbA0k.append(this.A0B[i]);
                            throw C18P.A0d(other, " is present but null: ", sbA0k);
                        }
                        interfaceC55998Ru0A0F = A0F(i);
                        if (!A0Q(i, message)) {
                            if (A0R(object)) {
                                AbstractC51992PRh abstractC51992PRhBlH = interfaceC55998Ru0A0F.BlH();
                                interfaceC55998Ru0A0F.Bjz(abstractC51992PRhBlH, object);
                                unsafe.putObject(message, jA0H, abstractC51992PRhBlH);
                            } else {
                                unsafe.putObject(message, jA0H, object);
                            }
                            A0P(message, i);
                            i += 3;
                        }
                        object2 = unsafe.getObject(message, jA0H);
                        if (!A0R(object2)) {
                            AbstractC51992PRh abstractC51992PRhBlH2 = interfaceC55998Ru0A0F.BlH();
                            interfaceC55998Ru0A0F.Bjz(abstractC51992PRhBlH2, object2);
                            unsafe.putObject(message, jA0H, abstractC51992PRhBlH2);
                            object2 = abstractC51992PRhBlH2;
                        }
                        interfaceC55998Ru0A0F.Bjz(object2, object);
                        i += 3;
                    } else {
                        continue;
                        i += 3;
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
                    if (this.A05 instanceof PTE) {
                        AbstractC53788QbG abstractC53788QbG5 = UnsafeUtil.A01;
                        Ry9 ry9Bko = (Ry9) abstractC53788QbG5.A07(message, jA0H2);
                        List list = (List) abstractC53788QbG5.A07(other, jA0H2);
                        int size = ry9Bko.size();
                        int size2 = list.size();
                        if (size > 0) {
                            if (size2 > 0) {
                                if (!((AbstractC55219Rcj) ry9Bko).A00) {
                                    ry9Bko = ry9Bko.Bko(size2 + size);
                                }
                                ry9Bko.addAll(list);
                            }
                            list = ry9Bko;
                        }
                        UnsafeUtil.A05(message, jA0H2, list);
                    } else {
                        List list2 = (List) AbstractC53788QbG.A00(other, jA0H2);
                        List listA00 = PTF.A00(message, list2.size(), jA0H2);
                        int size3 = listA00.size();
                        int size4 = list2.size();
                        if (size3 > 0) {
                            if (size4 > 0) {
                                listA00.addAll(list2);
                            }
                            list2 = listA00;
                        }
                        UnsafeUtil.A05(message, jA0H2, list2);
                    }
                    i += 3;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    QZD qzd = AbstractC53843Qh9.A01;
                    AbstractC53788QbG abstractC53788QbG6 = UnsafeUtil.A01;
                    UnsafeUtil.A05(message, jA0H2, QTe.A00(abstractC53788QbG6.A07(message, jA0H2), abstractC53788QbG6.A07(other, jA0H2)));
                    i += 3;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                case 57:
                case 58:
                case 59:
                case 61:
                case 62:
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (A0S(other, i4, i)) {
                        UnsafeUtil.A05(message, jA0H2, AbstractC53788QbG.A00(other, jA0H2));
                        UnsafeUtil.A04(message, AbstractC50864Ofz.A0Q(this.A0B, i), i4);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 60:
                case 68:
                    if (A0S(other, i4, i)) {
                        jA0H = AbstractC50863Ofy.A0H(this.A0B[i2]);
                        unsafe = A0E;
                        object = unsafe.getObject(other, jA0H);
                        if (object == null) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Source subfield ");
                            sbA0k2.append(this.A0B[i]);
                            throw C18P.A0d(other, " is present but null: ", sbA0k2);
                        }
                        interfaceC55998Ru0A0F = A0F(i);
                        if (!A0S(message, i4, i)) {
                            if (A0R(object)) {
                                AbstractC51992PRh abstractC51992PRhBlH3 = interfaceC55998Ru0A0F.BlH();
                                interfaceC55998Ru0A0F.Bjz(abstractC51992PRhBlH3, object);
                                unsafe.putObject(message, jA0H, abstractC51992PRhBlH3);
                            } else {
                                unsafe.putObject(message, jA0H, object);
                            }
                            UnsafeUtil.A04(message, AbstractC50864Ofz.A0Q(this.A0B, i), i4);
                            i += 3;
                        }
                        object2 = unsafe.getObject(message, jA0H);
                        if (!A0R(object2)) {
                        }
                        interfaceC55998Ru0A0F.Bjz(object2, object);
                        i += 3;
                    } else {
                        continue;
                        i += 3;
                    }
                    break;
                default:
                    i += 3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x03f1, code lost:
    
        throw p000X.Pd3.A00();
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0036 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55998Ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bk2(C54020QmH message, C53854QhO reader, Object extensionRegistry) {
        Object objA00;
        int i;
        int iA00;
        InterfaceC56192Rxq interfaceC56192Rxq;
        int iA08;
        OLB olbA01;
        if (reader == null) {
            throw new NullPointerException();
        }
        A0N(extensionRegistry);
        QZD qzd = this.A09;
        Object objA002 = null;
        while (true) {
            objA00 = objA002;
            while (true) {
                try {
                    int iA082 = message.A01;
                    if (iA082 != 0) {
                        message.A02 = iA082;
                        message.A01 = 0;
                    } else {
                        iA082 = message.A03.A08();
                        message.A02 = iA082;
                        if (iA082 != 0) {
                        }
                        i = Integer.MAX_VALUE;
                        iA00 = A00(i);
                        if (iA00 < 0) {
                            int i2 = this.A0B[iA00 + 1];
                            switch (AbstractC50863Ofy.A04(i2)) {
                                case 0:
                                    UnsafeUtil.A01.A0A(extensionRegistry, AbstractC50863Ofy.A0H(i2), Double.longBitsToDouble(A0B(message)));
                                    A0P(extensionRegistry, iA00);
                                case 1:
                                    UnsafeUtil.A01.A0B(extensionRegistry, AbstractC50863Ofy.A0H(i2), Float.intBitsToFloat(A09(message)));
                                    A0P(extensionRegistry, iA00);
                                case 2:
                                    UnsafeUtil.A01.A0D(extensionRegistry, A0C(message, i2), C54071Qni.A05(message.A03));
                                    A0P(extensionRegistry, iA00);
                                case 3:
                                    UnsafeUtil.A01.A0D(extensionRegistry, A0C(message, i2), C54071Qni.A05(message.A03));
                                    A0P(extensionRegistry, iA00);
                                case 4:
                                    UnsafeUtil.A04(extensionRegistry, A0C(message, i2), C54071Qni.A02(message.A03));
                                    A0P(extensionRegistry, iA00);
                                case 5:
                                    UnsafeUtil.A01.A0D(extensionRegistry, AbstractC50863Ofy.A0H(i2), A0B(message));
                                    A0P(extensionRegistry, iA00);
                                case 6:
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50863Ofy.A0H(i2), A09(message));
                                    A0P(extensionRegistry, iA00);
                                case 7:
                                    UnsafeUtil.A01.A0F(extensionRegistry, A0C(message, i2), AnonymousClass001.A1N((C54071Qni.A05(message.A03) > 0L ? 1 : (C54071Qni.A05(message.A03) == 0L ? 0 : -1))));
                                    A0P(extensionRegistry, iA00);
                                case 8:
                                    A0L(message, extensionRegistry, i2);
                                    A0P(extensionRegistry, iA00);
                                case 9:
                                    InterfaceC56192Rxq interfaceC56192Rxq2 = (InterfaceC56192Rxq) A0H(extensionRegistry, iA00);
                                    InterfaceC55998Ru0 interfaceC55998Ru0A0F = A0F(iA00);
                                    C54020QmH.A02(message, 2);
                                    C54020QmH.A04(message, reader, interfaceC55998Ru0A0F, interfaceC56192Rxq2);
                                    A0E.putObject(extensionRegistry, AbstractC50864Ofz.A0P(this.A0B, iA00), interfaceC56192Rxq2);
                                    A0P(extensionRegistry, iA00);
                                case 10:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), message.A05());
                                    A0P(extensionRegistry, iA00);
                                case 11:
                                    UnsafeUtil.A04(extensionRegistry, A0C(message, i2), C54071Qni.A02(message.A03));
                                    A0P(extensionRegistry, iA00);
                                case 12:
                                    C54020QmH.A02(message, 0);
                                    int iA02 = C54071Qni.A02(message.A03);
                                    InterfaceC55759Ro3 interfaceC55759Ro3A0D = A0D(this, iA00);
                                    if (interfaceC55759Ro3A0D != null && !interfaceC55759Ro3A0D.BYI(iA02)) {
                                        objA002 = objA00;
                                        QZD qzd2 = AbstractC53843Qh9.A01;
                                        if (objA002 == null) {
                                            objA002 = qzd.A00(extensionRegistry);
                                        }
                                        ((C53935QjF) objA002).A02(i << 3, Long.valueOf(iA02));
                                        break;
                                    } else {
                                        UnsafeUtil.A04(extensionRegistry, AbstractC50863Ofy.A0H(i2), iA02);
                                        A0P(extensionRegistry, iA00);
                                    }
                                    break;
                                case 13:
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50863Ofy.A0H(i2), A09(message));
                                    A0P(extensionRegistry, iA00);
                                case 14:
                                    UnsafeUtil.A01.A0D(extensionRegistry, AbstractC50863Ofy.A0H(i2), A0B(message));
                                    A0P(extensionRegistry, iA00);
                                case 15:
                                    UnsafeUtil.A04(extensionRegistry, A0C(message, i2), AbstractC50863Ofy.A05(C54071Qni.A02(message.A03)));
                                    A0P(extensionRegistry, iA00);
                                case 16:
                                    UnsafeUtil.A01.A0D(extensionRegistry, A0C(message, i2), AbstractC50865Og0.A0H(C54071Qni.A05(message.A03)));
                                    A0P(extensionRegistry, iA00);
                                case 17:
                                    InterfaceC56192Rxq interfaceC56192Rxq3 = (InterfaceC56192Rxq) A0H(extensionRegistry, iA00);
                                    InterfaceC55998Ru0 interfaceC55998Ru0A0F2 = A0F(iA00);
                                    C54020QmH.A02(message, 3);
                                    C54020QmH.A03(message, reader, interfaceC55998Ru0A0F2, interfaceC56192Rxq3);
                                    A0E.putObject(extensionRegistry, AbstractC50864Ofz.A0P(this.A0B, iA00), interfaceC56192Rxq3);
                                    A0P(extensionRegistry, iA00);
                                case 18:
                                    message.A09(A0J(this, extensionRegistry, i2));
                                case 19:
                                    message.A0D(A0J(this, extensionRegistry, i2));
                                case 20:
                                    message.A0F(A0J(this, extensionRegistry, i2));
                                case 21:
                                    message.A0L(A0J(this, extensionRegistry, i2));
                                case 22:
                                    message.A0E(A0J(this, extensionRegistry, i2));
                                case 23:
                                    message.A0C(A0J(this, extensionRegistry, i2));
                                case 24:
                                    message.A0B(A0J(this, extensionRegistry, i2));
                                case 25:
                                    message.A08(A0J(this, extensionRegistry, i2));
                                case 26:
                                    boolean zA1N = AnonymousClass001.A1N(536870912 & i2);
                                    List listA0J = A0J(this, extensionRegistry, i2);
                                    int i3 = message.A02 & 7;
                                    if (!zA1N) {
                                        if (i3 != 2) {
                                            break;
                                        } else if (listA0J instanceof InterfaceC56204Ry5) {
                                            InterfaceC56204Ry5 interfaceC56204Ry5 = (InterfaceC56204Ry5) listA0J;
                                            do {
                                                interfaceC56204Ry5.A4y(message.A05());
                                                C54071Qni c54071Qni = message.A03;
                                                if (!c54071Qni.A0A()) {
                                                    iA08 = c54071Qni.A08();
                                                }
                                            } while (iA08 == message.A02);
                                            message.A01 = iA08;
                                        } else {
                                            do {
                                                listA0J.add(message.A06());
                                                C54071Qni c54071Qni2 = message.A03;
                                                if (!c54071Qni2.A0A()) {
                                                    iA08 = c54071Qni2.A08();
                                                }
                                            } while (iA08 == message.A02);
                                            message.A01 = iA08;
                                        }
                                    } else if (i3 != 2) {
                                        break;
                                    } else {
                                        do {
                                            listA0J.add(message.A07());
                                            C54071Qni c54071Qni3 = message.A03;
                                            if (!c54071Qni3.A0A()) {
                                                iA08 = c54071Qni3.A08();
                                            }
                                        } while (iA08 == message.A02);
                                        message.A01 = iA08;
                                    }
                                    break;
                                case 27:
                                    InterfaceC55998Ru0 interfaceC55998Ru0A0F3 = A0F(iA00);
                                    List listA01 = this.A05.A01(extensionRegistry, AbstractC50863Ofy.A0H(i2));
                                    int i4 = message.A02;
                                    if ((i4 & 7) != 2) {
                                        throw Pd3.A00();
                                    }
                                    do {
                                        AbstractC51992PRh abstractC51992PRhBlH = interfaceC55998Ru0A0F3.BlH();
                                        C54020QmH.A04(message, reader, interfaceC55998Ru0A0F3, abstractC51992PRhBlH);
                                        interfaceC55998Ru0A0F3.Bi4(abstractC51992PRhBlH);
                                        listA01.add(abstractC51992PRhBlH);
                                        C54071Qni c54071Qni4 = message.A03;
                                        if (c54071Qni4.A0A() || message.A01 != 0) {
                                            break;
                                        } else {
                                            iA08 = c54071Qni4.A08();
                                        }
                                    } while (iA08 == i4);
                                    message.A01 = iA08;
                                    break;
                                case 28:
                                    List listA0J2 = A0J(this, extensionRegistry, i2);
                                    if ((message.A02 & 7) != 2) {
                                        throw Pd3.A00();
                                    }
                                    do {
                                        listA0J2.add(message.A05());
                                        C54071Qni c54071Qni5 = message.A03;
                                        if (!c54071Qni5.A0A()) {
                                            iA08 = c54071Qni5.A08();
                                        }
                                    } while (iA08 == message.A02);
                                    message.A01 = iA08;
                                    break;
                                case 29:
                                    message.A0K(A0J(this, extensionRegistry, i2));
                                case 30:
                                    List listA0J3 = A0J(this, extensionRegistry, i2);
                                    message.A0A(listA0J3);
                                    objA00 = AbstractC53843Qh9.A00(A0D(this, iA00), qzd, extensionRegistry, objA00, listA0J3, i);
                                case 31:
                                    message.A0G(A0J(this, extensionRegistry, i2));
                                case 32:
                                    message.A0H(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                    message.A0I(A0J(this, extensionRegistry, i2));
                                case 34:
                                    message.A0J(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    message.A09(A0J(this, extensionRegistry, i2));
                                case 36:
                                    message.A0D(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                    message.A0F(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                    message.A0L(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                    message.A0E(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                    message.A0C(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                    message.A0B(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                    message.A08(A0J(this, extensionRegistry, i2));
                                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                    message.A0K(A0J(this, extensionRegistry, i2));
                                case 44:
                                    List listA0J4 = A0J(this, extensionRegistry, i2);
                                    message.A0A(listA0J4);
                                    objA00 = AbstractC53843Qh9.A00(A0D(this, iA00), qzd, extensionRegistry, objA00, listA0J4, i);
                                case 45:
                                    message.A0G(A0J(this, extensionRegistry, i2));
                                case 46:
                                    message.A0H(A0J(this, extensionRegistry, i2));
                                case 47:
                                    message.A0I(A0J(this, extensionRegistry, i2));
                                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                    message.A0J(A0J(this, extensionRegistry, i2));
                                case 49:
                                    long jA0H = AbstractC50863Ofy.A0H(i2);
                                    InterfaceC55998Ru0 interfaceC55998Ru0A0F4 = A0F(iA00);
                                    List listA012 = this.A05.A01(extensionRegistry, jA0H);
                                    int i5 = message.A02;
                                    if ((i5 & 7) != 3) {
                                        throw Pd3.A00();
                                    }
                                    do {
                                        AbstractC51992PRh abstractC51992PRhBlH2 = interfaceC55998Ru0A0F4.BlH();
                                        C54020QmH.A03(message, reader, interfaceC55998Ru0A0F4, abstractC51992PRhBlH2);
                                        interfaceC55998Ru0A0F4.Bi4(abstractC51992PRhBlH2);
                                        listA012.add(abstractC51992PRhBlH2);
                                        C54071Qni c54071Qni6 = message.A03;
                                        if (c54071Qni6.A0A() || message.A01 != 0) {
                                            break;
                                        } else {
                                            iA08 = c54071Qni6.A08();
                                        }
                                    } while (iA08 == i5);
                                    message.A01 = iA08;
                                    break;
                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                    long jA0H2 = AbstractC50863Ofy.A0H(i2);
                                    Object objA003 = AbstractC53788QbG.A00(extensionRegistry, jA0H2);
                                    if (objA003 != null) {
                                        if (!((OLB) objA003).isMutable) {
                                            olbA01 = OLB.A00.A01();
                                            QTe.A00(olbA01, objA003);
                                        }
                                        throw AnonymousClass001.A0R("getMetadata");
                                    }
                                    olbA01 = OLB.A00.A01();
                                    UnsafeUtil.A05(extensionRegistry, jA0H2, olbA01);
                                    throw AnonymousClass001.A0R("getMetadata");
                                case 51:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Double.valueOf(Double.longBitsToDouble(A0B(message))));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 52:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Float.valueOf(Float.intBitsToFloat(A09(message))));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 53:
                                    UnsafeUtil.A05(extensionRegistry, A0C(message, i2), Long.valueOf(C54071Qni.A05(message.A03)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 54:
                                    UnsafeUtil.A05(extensionRegistry, A0C(message, i2), Long.valueOf(C54071Qni.A05(message.A03)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 55:
                                    UnsafeUtil.A05(extensionRegistry, A0C(message, i2), Integer.valueOf(C54071Qni.A02(message.A03)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Long.valueOf(A0B(message)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 57:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Integer.valueOf(A09(message)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 58:
                                    UnsafeUtil.A05(extensionRegistry, A0C(message, i2), Boolean.valueOf(AnonymousClass001.A1N((C54071Qni.A05(message.A03) > 0L ? 1 : (C54071Qni.A05(message.A03) == 0L ? 0 : -1)))));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 59:
                                    A0L(message, extensionRegistry, i2);
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 60:
                                    interfaceC56192Rxq = (InterfaceC56192Rxq) A0G(i, iA00, extensionRegistry);
                                    InterfaceC55998Ru0 interfaceC55998Ru0A0F5 = A0F(iA00);
                                    C54020QmH.A02(message, 2);
                                    C54020QmH.A04(message, reader, interfaceC55998Ru0A0F5, interfaceC56192Rxq);
                                    A0K(i, iA00, extensionRegistry, interfaceC56192Rxq);
                                case 61:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), message.A05());
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 62:
                                    UnsafeUtil.A05(extensionRegistry, A0C(message, i2), Integer.valueOf(C54071Qni.A02(message.A03)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                    C54020QmH.A02(message, 0);
                                    int iA022 = C54071Qni.A02(message.A03);
                                    InterfaceC55759Ro3 interfaceC55759Ro3A0D2 = A0D(this, iA00);
                                    if (interfaceC55759Ro3A0D2 != null && !interfaceC55759Ro3A0D2.BYI(iA022)) {
                                        objA002 = objA00;
                                        QZD qzd3 = AbstractC53843Qh9.A01;
                                        if (objA002 == null) {
                                            objA002 = qzd.A00(extensionRegistry);
                                        }
                                        ((C53935QjF) objA002).A02(i << 3, Long.valueOf(iA022));
                                        break;
                                    } else {
                                        UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Integer.valueOf(iA022));
                                        UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                    }
                                    break;
                                case 64:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Integer.valueOf(A09(message)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 65:
                                    UnsafeUtil.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Long.valueOf(A0B(message)));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 66:
                                    UnsafeUtil.A05(extensionRegistry, A0C(message, i2), Integer.valueOf(AbstractC50863Ofy.A05(C54071Qni.A02(message.A03))));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 67:
                                    UnsafeUtil.A05(extensionRegistry, A0C(message, i2), Long.valueOf(AbstractC50865Og0.A0H(C54071Qni.A05(message.A03))));
                                    UnsafeUtil.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                                case 68:
                                    interfaceC56192Rxq = (InterfaceC56192Rxq) A0G(i, iA00, extensionRegistry);
                                    InterfaceC55998Ru0 interfaceC55998Ru0A0F6 = A0F(iA00);
                                    C54020QmH.A02(message, 3);
                                    C54020QmH.A03(message, reader, interfaceC55998Ru0A0F6, interfaceC56192Rxq);
                                    A0K(i, iA00, extensionRegistry, interfaceC56192Rxq);
                                default:
                                    if (objA00 == null) {
                                        try {
                                            objA00 = qzd.A00(extensionRegistry);
                                        } catch (PTD unused) {
                                            if (objA00 == null) {
                                                objA00 = qzd.A00(extensionRegistry);
                                            }
                                            if (!qzd.A01(message, objA00, 0)) {
                                                for (int i6 = this.A00; i6 < this.A03; i6++) {
                                                    A0O(extensionRegistry, this.A0C[i6]);
                                                }
                                                break;
                                            }
                                        }
                                    }
                                    if (!qzd.A01(message, objA00, 0)) {
                                        for (int i7 = this.A00; i7 < this.A03; i7++) {
                                            A0O(extensionRegistry, this.A0C[i7]);
                                        }
                                        break;
                                    }
                            }
                        } else if (i == Integer.MAX_VALUE) {
                            for (int i8 = this.A00; i8 < this.A03; i8++) {
                                A0O(extensionRegistry, this.A0C[i8]);
                            }
                        } else {
                            if (objA00 == null) {
                                objA00 = qzd.A00(extensionRegistry);
                            }
                            if (!qzd.A01(message, objA00, 0)) {
                                for (int i9 = this.A00; i9 < this.A03; i9++) {
                                    A0O(extensionRegistry, this.A0C[i9]);
                                }
                            }
                        }
                    }
                    i = iA082 >>> 3;
                    if (iA082 == message.A00) {
                        i = Integer.MAX_VALUE;
                    }
                    iA00 = A00(i);
                    if (iA00 < 0) {
                    }
                } finally {
                }
            }
        }
        if (objA00 != null) {
            ((AbstractC51992PRh) extensionRegistry).A01 = (C53935QjF) objA00;
        }
    }

    @Override // p000X.InterfaceC55998Ru0
    public void Bk3(QK2 message, Object data, byte[] position, int limit, int registers) throws Pd3 {
        A0U(message, data, position, limit, registers, 0);
    }

    @Override // p000X.InterfaceC55998Ru0
    public AbstractC51992PRh BlH() {
        return (AbstractC51992PRh) ((AbstractC51992PRh) this.A07).A0A(C0RG.A0N);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0167  */
    @Override // p000X.InterfaceC55998Ru0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DMc(C52745Psf c52745Psf, Object obj) throws C52145Pcv {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        int[] iArr = this.A0B;
        int length = iArr.length;
        Unsafe unsafe = A0E;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int[] iArr2 = this.A0B;
            int i5 = iArr2[i4 + 1];
            int i6 = iArr2[i4];
            int iA04 = AbstractC50863Ofy.A04(i5);
            if (iA04 <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i2) {
                    i3 = i8 == 1048575 ? 0 : unsafe.getInt(obj, i8);
                    i2 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = i5 & 1048575;
            switch (iA04) {
                case 0:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A06(c52745Psf.A00, i6, Double.doubleToRawLongBits(UnsafeUtil.A01.A02(obj, j)));
                    }
                case 1:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A05(c52745Psf.A00, i6, Float.floatToRawIntBits(UnsafeUtil.A01.A03(obj, j)));
                    }
                case 2:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A07(c52745Psf.A00, i6, unsafe.getLong(obj, j));
                    }
                case 3:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A07(c52745Psf.A00, i6, unsafe.getLong(obj, j));
                    }
                case 4:
                    if (A0T(obj, i4, i2, i3, i)) {
                        c52745Psf.A00.A05(i6, unsafe.getInt(obj, j));
                    }
                case 5:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A06(c52745Psf.A00, i6, unsafe.getLong(obj, j));
                    }
                case 6:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A05(c52745Psf.A00, i6, unsafe.getInt(obj, j));
                    }
                case 7:
                    if (A0T(obj, i4, i2, i3, i)) {
                        boolean zA0J = UnsafeUtil.A01.A0J(obj, j);
                        C51995PRk c51995PRk = c52745Psf.A00;
                        c51995PRk.A04(i6 << 3);
                        c51995PRk.A02(zA0J ? (byte) 1 : (byte) 0);
                    }
                case 8:
                    if (A0T(obj, i4, i2, i3, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            c52745Psf.A00.A06(i6, (String) object);
                        } else {
                            c52745Psf.A00.A09((RKS) object, i6);
                        }
                    }
                case 9:
                    if (A0T(obj, i4, i2, i3, i)) {
                        c52745Psf.A00(A0F(i4), unsafe.getObject(obj, j), i6);
                    }
                case 10:
                    if (A0T(obj, i4, i2, i3, i)) {
                        c52745Psf.A00.A09((RKS) unsafe.getObject(obj, j), i6);
                    }
                case 11:
                    if (A0T(obj, i4, i2, i3, i)) {
                        int i9 = unsafe.getInt(obj, j);
                        C51995PRk c51995PRk2 = c52745Psf.A00;
                        c51995PRk2.A04(i6 << 3);
                        c51995PRk2.A04(i9);
                    }
                case 12:
                    if (A0T(obj, i4, i2, i3, i)) {
                        c52745Psf.A00.A05(i6, unsafe.getInt(obj, j));
                    }
                case 13:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A05(c52745Psf.A00, i6, unsafe.getInt(obj, j));
                    }
                case 14:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A06(c52745Psf.A00, i6, unsafe.getLong(obj, j));
                    }
                case 15:
                    if (A0T(obj, i4, i2, i3, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        C51995PRk c51995PRk3 = c52745Psf.A00;
                        c51995PRk3.A04(i6 << 3);
                        c51995PRk3.A04((i10 >> 31) ^ (i10 << 1));
                    }
                case 16:
                    if (A0T(obj, i4, i2, i3, i)) {
                        AbstractC54024QmR.A07(c52745Psf.A00, i6, AbstractC50864Ofz.A0L(unsafe.getLong(obj, j)));
                    }
                case 17:
                    if (A0T(obj, i4, i2, i3, i)) {
                        A0M(c52745Psf, A0F(i4), unsafe.getObject(obj, j), i6);
                    }
                case 18:
                    z = false;
                    int i11 = this.A0B[i4];
                    list = (List) unsafe.getObject(obj, j);
                    QZD qzd = AbstractC53843Qh9.A01;
                    if (list == null && !list.isEmpty()) {
                        int i12 = 0;
                        if (z) {
                            C51995PRk c51995PRk4 = c52745Psf.A00;
                            AbstractC54024QmR.A04(c51995PRk4, i11);
                            int i13 = 0;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                list.get(i14);
                                i13 += 8;
                            }
                            c51995PRk4.A04(i13);
                            while (i12 < list.size()) {
                                c51995PRk4.A07(AbstractC50865Og0.A0I(list, i12));
                                i12++;
                            }
                        } else {
                            while (i12 < list.size()) {
                                AbstractC54024QmR.A06(c52745Psf.A00, i11, AbstractC50865Og0.A0I(list, i12));
                                i12++;
                            }
                        }
                    }
                    break;
                case 19:
                    z2 = false;
                    int i15 = this.A0B[i4];
                    list2 = (List) unsafe.getObject(obj, j);
                    QZD qzd2 = AbstractC53843Qh9.A01;
                    if (list2 == null && !list2.isEmpty()) {
                        int i16 = 0;
                        if (z2) {
                            C51995PRk c51995PRk5 = c52745Psf.A00;
                            AbstractC54024QmR.A04(c51995PRk5, i15);
                            int i17 = 0;
                            for (int i18 = 0; i18 < list2.size(); i18++) {
                                list2.get(i18);
                                i17 += 4;
                            }
                            c51995PRk5.A04(i17);
                            while (i16 < list2.size()) {
                                c51995PRk5.A03(Float.floatToRawIntBits(AbstractC50864Ofz.A02(list2, i16)));
                                i16++;
                            }
                        } else {
                            while (i16 < list2.size()) {
                                AbstractC54024QmR.A05(c52745Psf.A00, i15, Float.floatToRawIntBits(AbstractC50864Ofz.A02(list2, i16)));
                                i16++;
                            }
                        }
                    }
                    break;
                case 20:
                    z3 = false;
                    int i19 = this.A0B[i4];
                    list3 = (List) unsafe.getObject(obj, j);
                    QZD qzd3 = AbstractC53843Qh9.A01;
                    if (list3 == null && !list3.isEmpty()) {
                        int i20 = 0;
                        if (z3) {
                            C51995PRk c51995PRk6 = c52745Psf.A00;
                            AbstractC54024QmR.A04(c51995PRk6, i19);
                            int iA01 = 0;
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                iA01 += C51995PRk.A01(ECI.A08(list3, i21));
                            }
                            c51995PRk6.A04(iA01);
                            while (i20 < list3.size()) {
                                c51995PRk6.A08(ECI.A08(list3, i20));
                                i20++;
                            }
                        } else {
                            while (i20 < list3.size()) {
                                AbstractC54024QmR.A07(c52745Psf.A00, i19, ECI.A08(list3, i20));
                                i20++;
                            }
                        }
                    }
                    break;
                case 21:
                    z4 = false;
                    int i22 = this.A0B[i4];
                    list4 = (List) unsafe.getObject(obj, j);
                    QZD qzd4 = AbstractC53843Qh9.A01;
                    if (list4 == null && !list4.isEmpty()) {
                        int i23 = 0;
                        if (z4) {
                            C51995PRk c51995PRk7 = c52745Psf.A00;
                            AbstractC54024QmR.A04(c51995PRk7, i22);
                            int iA012 = 0;
                            for (int i24 = 0; i24 < list4.size(); i24++) {
                                iA012 += C51995PRk.A01(ECI.A08(list4, i24));
                            }
                            c51995PRk7.A04(iA012);
                            while (i23 < list4.size()) {
                                c51995PRk7.A08(ECI.A08(list4, i23));
                                i23++;
                            }
                        } else {
                            while (i23 < list4.size()) {
                                AbstractC54024QmR.A07(c52745Psf.A00, i22, ECI.A08(list4, i23));
                                i23++;
                            }
                        }
                    }
                    break;
                case 22:
                    z5 = false;
                    int i25 = this.A0B[i4];
                    list5 = (List) unsafe.getObject(obj, j);
                    QZD qzd5 = AbstractC53843Qh9.A01;
                    if (list5 == null && !list5.isEmpty()) {
                        int i26 = 0;
                        if (z5) {
                            C51995PRk c51995PRk8 = c52745Psf.A00;
                            AbstractC54024QmR.A04(c51995PRk8, i25);
                            int iA00 = 0;
                            for (int i27 = 0; i27 < list5.size(); i27++) {
                                int iA06 = AbstractC93754aD.A06(list5, i27);
                                iA00 += iA06 >= 0 ? C51995PRk.A00(iA06) : 10;
                            }
                            c51995PRk8.A04(iA00);
                            while (i26 < list5.size()) {
                                int iA062 = AbstractC93754aD.A06(list5, i26);
                                if (iA062 >= 0) {
                                    c51995PRk8.A04(iA062);
                                } else {
                                    c51995PRk8.A08(iA062);
                                }
                                i26++;
                            }
                        } else {
                            while (i26 < list5.size()) {
                                c52745Psf.A00.A05(i25, AbstractC93754aD.A06(list5, i26));
                                i26++;
                            }
                        }
                    }
                    break;
                case 23:
                    z6 = false;
                    int i28 = this.A0B[i4];
                    list6 = (List) unsafe.getObject(obj, j);
                    QZD qzd6 = AbstractC53843Qh9.A01;
                    if (list6 == null && !list6.isEmpty()) {
                        int i29 = 0;
                        if (z6) {
                            C51995PRk c51995PRk9 = c52745Psf.A00;
                            AbstractC54024QmR.A04(c51995PRk9, i28);
                            int i30 = 0;
                            for (int i31 = 0; i31 < list6.size(); i31++) {
                                list6.get(i31);
                                i30 += 8;
                            }
                            c51995PRk9.A04(i30);
                            while (i29 < list6.size()) {
                                c51995PRk9.A07(ECI.A08(list6, i29));
                                i29++;
                            }
                        } else {
                            while (i29 < list6.size()) {
                                AbstractC54024QmR.A06(c52745Psf.A00, i28, ECI.A08(list6, i29));
                                i29++;
                            }
                        }
                    }
                    break;
                case 24:
                    int i32 = this.A0B[i4];
                    List list7 = (List) unsafe.getObject(obj, j);
                    QZD qzd7 = AbstractC53843Qh9.A01;
                    if (list7 != null && !list7.isEmpty()) {
                        for (int i33 = 0; i33 < list7.size(); i33++) {
                            AbstractC54024QmR.A05(c52745Psf.A00, i32, AbstractC93754aD.A06(list7, i33));
                        }
                    }
                    break;
                case 25:
                    int i34 = this.A0B[i4];
                    List list8 = (List) unsafe.getObject(obj, j);
                    QZD qzd8 = AbstractC53843Qh9.A01;
                    if (list8 != null && !list8.isEmpty()) {
                        for (int i35 = 0; i35 < list8.size(); i35++) {
                            C51995PRk c51995PRk10 = c52745Psf.A00;
                            boolean zA1U = AnonymousClass001.A1U(list8.get(i35));
                            c51995PRk10.A04(i34 << 3);
                            c51995PRk10.A02(zA1U ? (byte) 1 : (byte) 0);
                        }
                    }
                    break;
                case 26:
                    int i36 = this.A0B[i4];
                    List list9 = (List) unsafe.getObject(obj, j);
                    QZD qzd9 = AbstractC53843Qh9.A01;
                    if (list9 != null && !list9.isEmpty()) {
                        int i37 = 0;
                        if (list9 instanceof InterfaceC56204Ry5) {
                            InterfaceC56204Ry5 interfaceC56204Ry5 = (InterfaceC56204Ry5) list9;
                            while (i37 < list9.size()) {
                                Object objB8U = interfaceC56204Ry5.B8U(i37);
                                boolean z7 = objB8U instanceof String;
                                C51995PRk c51995PRk11 = c52745Psf.A00;
                                if (z7) {
                                    c51995PRk11.A06(i36, (String) objB8U);
                                } else {
                                    c51995PRk11.A09((RKS) objB8U, i36);
                                }
                                i37++;
                            }
                        } else {
                            while (i37 < list9.size()) {
                                c52745Psf.A00.A06(i36, C18N.A0w(list9, i37));
                                i37++;
                            }
                        }
                    }
                    break;
                case 27:
                    int i38 = this.A0B[i4];
                    List list10 = (List) unsafe.getObject(obj, j);
                    InterfaceC55998Ru0 interfaceC55998Ru0A0F = A0F(i4);
                    QZD qzd10 = AbstractC53843Qh9.A01;
                    if (list10 != null && !list10.isEmpty()) {
                        for (int i39 = 0; i39 < list10.size(); i39++) {
                            c52745Psf.A00(interfaceC55998Ru0A0F, list10.get(i39), i38);
                        }
                    }
                    break;
                case 28:
                    int i40 = this.A0B[i4];
                    List list11 = (List) unsafe.getObject(obj, j);
                    QZD qzd11 = AbstractC53843Qh9.A01;
                    if (list11 != null && !list11.isEmpty()) {
                        for (int i41 = 0; i41 < list11.size(); i41++) {
                            c52745Psf.A00.A09((RKS) list11.get(i41), i40);
                        }
                    }
                    break;
                case 29:
                    int i42 = this.A0B[i4];
                    List list12 = (List) unsafe.getObject(obj, j);
                    QZD qzd12 = AbstractC53843Qh9.A01;
                    if (list12 != null && !list12.isEmpty()) {
                        for (int i43 = 0; i43 < list12.size(); i43++) {
                            C51995PRk c51995PRk12 = c52745Psf.A00;
                            int iA063 = AbstractC93754aD.A06(list12, i43);
                            c51995PRk12.A04(i42 << 3);
                            c51995PRk12.A04(iA063);
                        }
                    }
                    break;
                case 30:
                    int i44 = this.A0B[i4];
                    List list13 = (List) unsafe.getObject(obj, j);
                    QZD qzd13 = AbstractC53843Qh9.A01;
                    if (list13 != null && !list13.isEmpty()) {
                        for (int i45 = 0; i45 < list13.size(); i45++) {
                            c52745Psf.A00.A05(i44, AbstractC93754aD.A06(list13, i45));
                        }
                    }
                    break;
                case 31:
                    int i46 = this.A0B[i4];
                    List list14 = (List) unsafe.getObject(obj, j);
                    QZD qzd14 = AbstractC53843Qh9.A01;
                    if (list14 != null && !list14.isEmpty()) {
                        for (int i47 = 0; i47 < list14.size(); i47++) {
                            AbstractC54024QmR.A05(c52745Psf.A00, i46, AbstractC93754aD.A06(list14, i47));
                        }
                    }
                    break;
                case 32:
                    int i48 = this.A0B[i4];
                    List list15 = (List) unsafe.getObject(obj, j);
                    QZD qzd15 = AbstractC53843Qh9.A01;
                    if (list15 != null && !list15.isEmpty()) {
                        for (int i49 = 0; i49 < list15.size(); i49++) {
                            AbstractC54024QmR.A06(c52745Psf.A00, i48, ECI.A08(list15, i49));
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    int i50 = this.A0B[i4];
                    List list16 = (List) unsafe.getObject(obj, j);
                    QZD qzd16 = AbstractC53843Qh9.A01;
                    if (list16 != null && !list16.isEmpty()) {
                        for (int i51 = 0; i51 < list16.size(); i51++) {
                            C51995PRk c51995PRk13 = c52745Psf.A00;
                            int iA0E = AbstractC50865Og0.A0E(list16, i51);
                            c51995PRk13.A04(i50 << 3);
                            c51995PRk13.A04(iA0E);
                        }
                    }
                    break;
                case 34:
                    int i52 = this.A0B[i4];
                    List list17 = (List) unsafe.getObject(obj, j);
                    QZD qzd17 = AbstractC53843Qh9.A01;
                    if (list17 != null && !list17.isEmpty()) {
                        for (int i53 = 0; i53 < list17.size(); i53++) {
                            AbstractC54024QmR.A07(c52745Psf.A00, i52, AbstractC50865Og0.A0J(list17, i53));
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    z = true;
                    int i112 = this.A0B[i4];
                    list = (List) unsafe.getObject(obj, j);
                    QZD qzd18 = AbstractC53843Qh9.A01;
                    if (list == null) {
                        break;
                    }
                case 36:
                    z2 = true;
                    int i152 = this.A0B[i4];
                    list2 = (List) unsafe.getObject(obj, j);
                    QZD qzd22 = AbstractC53843Qh9.A01;
                    if (list2 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    z3 = true;
                    int i192 = this.A0B[i4];
                    list3 = (List) unsafe.getObject(obj, j);
                    QZD qzd32 = AbstractC53843Qh9.A01;
                    if (list3 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    z4 = true;
                    int i222 = this.A0B[i4];
                    list4 = (List) unsafe.getObject(obj, j);
                    QZD qzd42 = AbstractC53843Qh9.A01;
                    if (list4 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    z5 = true;
                    int i252 = this.A0B[i4];
                    list5 = (List) unsafe.getObject(obj, j);
                    QZD qzd52 = AbstractC53843Qh9.A01;
                    if (list5 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    z6 = true;
                    int i282 = this.A0B[i4];
                    list6 = (List) unsafe.getObject(obj, j);
                    QZD qzd62 = AbstractC53843Qh9.A01;
                    if (list6 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    int i54 = this.A0B[i4];
                    List list18 = (List) unsafe.getObject(obj, j);
                    QZD qzd19 = AbstractC53843Qh9.A01;
                    if (list18 != null && !list18.isEmpty()) {
                        C51995PRk c51995PRk14 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk14, i54);
                        int i55 = 0;
                        for (int i56 = 0; i56 < list18.size(); i56++) {
                            list18.get(i56);
                            i55 += 4;
                        }
                        c51995PRk14.A04(i55);
                        for (int i57 = 0; i57 < list18.size(); i57++) {
                            c51995PRk14.A03(AbstractC93754aD.A06(list18, i57));
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    int i58 = this.A0B[i4];
                    List list19 = (List) unsafe.getObject(obj, j);
                    QZD qzd20 = AbstractC53843Qh9.A01;
                    if (list19 != null && !list19.isEmpty()) {
                        C51995PRk c51995PRk15 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk15, i58);
                        int i59 = 0;
                        for (int i60 = 0; i60 < list19.size(); i60++) {
                            list19.get(i60);
                            i59++;
                        }
                        c51995PRk15.A04(i59);
                        for (int i61 = 0; i61 < list19.size(); i61++) {
                            c51995PRk15.A02(AnonymousClass001.A1U(list19.get(i61)) ? (byte) 1 : (byte) 0);
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    int i62 = this.A0B[i4];
                    List list20 = (List) unsafe.getObject(obj, j);
                    QZD qzd21 = AbstractC53843Qh9.A01;
                    if (list20 != null && !list20.isEmpty()) {
                        C51995PRk c51995PRk16 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk16, i62);
                        int iA002 = 0;
                        for (int i63 = 0; i63 < list20.size(); i63++) {
                            iA002 += C51995PRk.A00(AbstractC93754aD.A06(list20, i63));
                        }
                        c51995PRk16.A04(iA002);
                        for (int i64 = 0; i64 < list20.size(); i64++) {
                            c51995PRk16.A04(AbstractC93754aD.A06(list20, i64));
                        }
                    }
                    break;
                case 44:
                    int i65 = this.A0B[i4];
                    List list21 = (List) unsafe.getObject(obj, j);
                    QZD qzd23 = AbstractC53843Qh9.A01;
                    if (list21 != null && !list21.isEmpty()) {
                        C51995PRk c51995PRk17 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk17, i65);
                        int iA003 = 0;
                        for (int i66 = 0; i66 < list21.size(); i66++) {
                            int iA064 = AbstractC93754aD.A06(list21, i66);
                            iA003 += iA064 >= 0 ? C51995PRk.A00(iA064) : 10;
                        }
                        c51995PRk17.A04(iA003);
                        for (int i67 = 0; i67 < list21.size(); i67++) {
                            int iA065 = AbstractC93754aD.A06(list21, i67);
                            if (iA065 >= 0) {
                                c51995PRk17.A04(iA065);
                            } else {
                                c51995PRk17.A08(iA065);
                            }
                        }
                    }
                    break;
                case 45:
                    int i68 = this.A0B[i4];
                    List list22 = (List) unsafe.getObject(obj, j);
                    QZD qzd24 = AbstractC53843Qh9.A01;
                    if (list22 != null && !list22.isEmpty()) {
                        C51995PRk c51995PRk18 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk18, i68);
                        int i69 = 0;
                        for (int i70 = 0; i70 < list22.size(); i70++) {
                            list22.get(i70);
                            i69 += 4;
                        }
                        c51995PRk18.A04(i69);
                        for (int i71 = 0; i71 < list22.size(); i71++) {
                            c51995PRk18.A03(AbstractC93754aD.A06(list22, i71));
                        }
                    }
                    break;
                case 46:
                    int i72 = this.A0B[i4];
                    List list23 = (List) unsafe.getObject(obj, j);
                    QZD qzd25 = AbstractC53843Qh9.A01;
                    if (list23 != null && !list23.isEmpty()) {
                        C51995PRk c51995PRk19 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk19, i72);
                        int i73 = 0;
                        for (int i74 = 0; i74 < list23.size(); i74++) {
                            list23.get(i74);
                            i73 += 8;
                        }
                        c51995PRk19.A04(i73);
                        for (int i75 = 0; i75 < list23.size(); i75++) {
                            c51995PRk19.A07(ECI.A08(list23, i75));
                        }
                    }
                    break;
                case 47:
                    int i76 = this.A0B[i4];
                    List list24 = (List) unsafe.getObject(obj, j);
                    QZD qzd26 = AbstractC53843Qh9.A01;
                    if (list24 != null && !list24.isEmpty()) {
                        C51995PRk c51995PRk20 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk20, i76);
                        int iA004 = 0;
                        for (int i77 = 0; i77 < list24.size(); i77++) {
                            iA004 += C51995PRk.A00(AbstractC50865Og0.A0E(list24, i77));
                        }
                        c51995PRk20.A04(iA004);
                        for (int i78 = 0; i78 < list24.size(); i78++) {
                            c51995PRk20.A04(AbstractC50865Og0.A0E(list24, i78));
                        }
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    int i79 = this.A0B[i4];
                    List list25 = (List) unsafe.getObject(obj, j);
                    QZD qzd27 = AbstractC53843Qh9.A01;
                    if (list25 != null && !list25.isEmpty()) {
                        C51995PRk c51995PRk21 = c52745Psf.A00;
                        AbstractC54024QmR.A04(c51995PRk21, i79);
                        int iA013 = 0;
                        for (int i80 = 0; i80 < list25.size(); i80++) {
                            iA013 += C51995PRk.A01(AbstractC50865Og0.A0J(list25, i80));
                        }
                        c51995PRk21.A04(iA013);
                        for (int i81 = 0; i81 < list25.size(); i81++) {
                            c51995PRk21.A08(AbstractC50865Og0.A0J(list25, i81));
                        }
                    }
                    break;
                case 49:
                    int i82 = this.A0B[i4];
                    List list26 = (List) unsafe.getObject(obj, j);
                    InterfaceC55998Ru0 interfaceC55998Ru0A0F2 = A0F(i4);
                    QZD qzd28 = AbstractC53843Qh9.A01;
                    if (list26 != null && !list26.isEmpty()) {
                        for (int i83 = 0; i83 < list26.size(); i83++) {
                            A0M(c52745Psf, interfaceC55998Ru0A0F2, list26.get(i83), i82);
                        }
                    }
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        throw AnonymousClass001.A0R("getMetadata");
                    }
                case 51:
                    if (A0S(obj, i6, i4)) {
                        AbstractC54024QmR.A06(c52745Psf.A00, i6, Double.doubleToRawLongBits(AbstractC50863Ofy.A01(AbstractC53788QbG.A00(obj, j))));
                    }
                case 52:
                    if (A0S(obj, i6, i4)) {
                        AbstractC54024QmR.A05(c52745Psf.A00, i6, Float.floatToRawIntBits(C18N.A00(AbstractC53788QbG.A00(obj, j))));
                    }
                case 53:
                    if (A0S(obj, i6, i4)) {
                        AbstractC54024QmR.A07(c52745Psf.A00, i6, AnonymousClass001.A07(AbstractC53788QbG.A00(obj, j)));
                    }
                case 54:
                    if (A0S(obj, i6, i4)) {
                    }
                    break;
                case 55:
                    if (A0S(obj, i6, i4)) {
                        c52745Psf.A00.A05(i6, AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j)));
                    }
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0S(obj, i6, i4)) {
                        AbstractC54024QmR.A06(c52745Psf.A00, i6, AnonymousClass001.A07(AbstractC53788QbG.A00(obj, j)));
                    }
                case 57:
                    if (A0S(obj, i6, i4)) {
                        AbstractC54024QmR.A05(c52745Psf.A00, i6, AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j)));
                    }
                case 58:
                    if (A0S(obj, i6, i4)) {
                        boolean zA1U2 = AnonymousClass001.A1U(AbstractC53788QbG.A00(obj, j));
                        C51995PRk c51995PRk22 = c52745Psf.A00;
                        c51995PRk22.A04(i6 << 3);
                        c51995PRk22.A02(zA1U2 ? (byte) 1 : (byte) 0);
                    }
                case 59:
                    if (A0S(obj, i6, i4)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            c52745Psf.A00.A06(i6, (String) object2);
                        } else {
                            c52745Psf.A00.A09((RKS) object2, i6);
                        }
                    }
                case 60:
                    if (A0S(obj, i6, i4)) {
                        c52745Psf.A00(A0F(i4), unsafe.getObject(obj, j), i6);
                    }
                case 61:
                    if (A0S(obj, i6, i4)) {
                        c52745Psf.A00.A09((RKS) unsafe.getObject(obj, j), i6);
                    }
                case 62:
                    if (A0S(obj, i6, i4)) {
                        int iA014 = AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j));
                        C51995PRk c51995PRk23 = c52745Psf.A00;
                        c51995PRk23.A04(i6 << 3);
                        c51995PRk23.A04(iA014);
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (A0S(obj, i6, i4)) {
                    }
                    break;
                case 64:
                    if (A0S(obj, i6, i4)) {
                    }
                    break;
                case 65:
                    if (A0S(obj, i6, i4)) {
                    }
                    break;
                case 66:
                    if (A0S(obj, i6, i4)) {
                        int iA015 = AnonymousClass001.A01(AbstractC53788QbG.A00(obj, j));
                        C51995PRk c51995PRk24 = c52745Psf.A00;
                        c51995PRk24.A04(i6 << 3);
                        c51995PRk24.A04((iA015 >> 31) ^ (iA015 << 1));
                    }
                case 67:
                    if (A0S(obj, i6, i4)) {
                        AbstractC54024QmR.A07(c52745Psf.A00, i6, AbstractC50864Ofz.A0L(AnonymousClass001.A07(AbstractC53788QbG.A00(obj, j))));
                    }
                case 68:
                    if (A0S(obj, i6, i4)) {
                        A0M(c52745Psf, A0F(i4), unsafe.getObject(obj, j), i6);
                    }
                default:
            }
        }
        ((AbstractC51992PRh) obj).A01.A03(c52745Psf);
    }
}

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
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;
import sun.misc.Unsafe;

/* renamed from: X.REo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54632REo implements InterfaceC55997Rtz {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C53615QTa A04;
    public QMF A05;
    public C53616QTb A06;
    public InterfaceC56191Rxp A07;
    public QAG A08;
    public QZC A09;
    public boolean A0A;
    public int[] A0B;
    public int[] A0C;
    public Object[] A0D;
    public static final int[] A0F = new int[0];
    public static final Unsafe A0E = C54078Qo3.A03();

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

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010 A[PHI: r0 r4
      0x0010: PHI (r0v1 int) = (r0v0 int), (r0v5 int) binds: [B:3:0x0006, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x0010: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:3:0x0006, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(C53487QJq msg, InterfaceC55997Rtz schema, Object data, byte[] position, int limit, int registers) throws Pd2 {
        int iA08 = limit + 1;
        int i = position[limit];
        if (i < 0) {
            iA08 = A08(msg, position, i, iA08);
            i = msg.A00;
            if (i >= 0) {
                if (i <= registers - iA08) {
                    int i2 = iA08 + i;
                    schema.Bk1(msg, data, position, iA08, i2);
                    msg.A03 = data;
                    return i2;
                }
            }
        }
        throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int A02(C53487QJq msg, InterfaceC55997Rtz schema, Object data, byte[] position, int limit, int endGroup, int registers) throws Pd2 {
        int iA0R = ((C54632REo) schema).A0R(msg, data, position, limit, endGroup, registers);
        msg.A03 = data;
        return iA0R;
    }

    public static int A03(C53487QJq schema, InterfaceC55997Rtz data, byte[] position, int limit, int endGroup, int registers) {
        Object objBlJ = data.BlJ();
        int iA02 = A02(schema, data, objBlJ, position, limit, endGroup, registers);
        data.Bi4(objBlJ);
        schema.A03 = objBlJ;
        return iA02;
    }

    public static int A04(C53487QJq tag, C53934QjE data, byte[] position, int limit, int unknownFields, int registers) throws Pd2 {
        int iA06 = unknownFields;
        if ((limit >>> 3) != 0) {
            int i = limit & 7;
            if (i == 0) {
                int iA07 = A07(tag, position, unknownFields);
                data.A02(limit, Long.valueOf(tag.A01));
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
                    throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                if (i2 > position.length - iA062) {
                    throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                data.A02(limit, i2 == 0 ? RKR.A00 : RKR.A01(position, iA062, i2));
                return iA062 + i2;
            }
            if (i == 3) {
                C53934QjE c53934QjE = new C53934QjE();
                int i3 = (limit & (-8)) | 4;
                int i4 = 0;
                while (iA06 < registers) {
                    iA06 = A06(tag, position, iA06);
                    i4 = tag.A00;
                    if (i4 == i3) {
                        break;
                    }
                    iA06 = A04(tag, c53934QjE, position, i4, iA06, registers);
                }
                if (iA06 > registers || i4 != i3) {
                    throw Pd2.A01("Failed to parse the message.");
                }
                data.A02(limit, c53934QjE);
                return iA06;
            }
            if (i == 5) {
                data.A02(limit, Integer.valueOf(AbstractC50867Og2.A0D(position, unknownFields)));
                return unknownFields + 4;
            }
        }
        throw Pd2.A01("Protocol message contained an invalid tag (zero).");
    }

    public static int A05(C53487QJq data, byte[] position, int registers) throws Pd2 {
        int iA06 = A06(data, position, registers);
        int i = data.A00;
        if (i < 0) {
            throw Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i > position.length - iA06) {
            throw Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i == 0) {
            data.A03 = RKR.A00;
            return iA06;
        }
        data.A03 = RKR.A01(position, iA06, i);
        return iA06 + i;
    }

    public static int A06(C53487QJq data, byte[] position, int registers) {
        int i = registers + 1;
        byte b = position[registers];
        if (b < 0) {
            return A08(data, position, b, i);
        }
        data.A00 = b;
        return i;
    }

    public static int A07(C53487QJq data, byte[] position, int registers) {
        int i = registers + 1;
        long j = position[registers];
        if (j >= 0) {
            data.A01 = j;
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
        data.A01 = j2;
        return i2;
    }

    public static int A08(C53487QJq firstByte, byte[] data, int position, int registers) {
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

    public static int A09(List list) {
        QZC qzc = QVL.A01;
        return list.size();
    }

    public static long A0A(C54019QmG c54019QmG, int i) throws C51970PQf {
        long j = i & 1048575;
        C54019QmG.A02(c54019QmG, 0);
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0160, code lost:
    
        if ((r8 & androidx.core.view.inputmethod.EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C54632REo A0B(C53615QTa c53615QTa, QMF qmf, C53616QTb c53616QTb, QAG qag, C52613PqK c52613PqK, QZC qzc) {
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
        Field fieldA0F;
        char cCharAt9;
        int iA0J2;
        Object obj;
        Field fieldA0F2;
        Object obj2;
        Field fieldA0F3;
        int i10;
        char cCharAt10;
        char cCharAt11;
        char cCharAt12;
        int i11;
        char cCharAt13;
        char cCharAt14;
        String str = c52613PqK.A02;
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
        Object[] objArr = c52613PqK.A03;
        InterfaceC56191Rxp interfaceC56191Rxp = c52613PqK.A01;
        Class<?> cls = interfaceC56191Rxp.getClass();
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
                if (i42 == 9 || i42 == 17) {
                    iA0J = AbstractC50864Ofz.A0J(objArr, objArr2, i33, iA0J);
                    int i43 = iCharAt12 * 2;
                    obj = objArr[i43];
                    if (obj instanceof Field) {
                        fieldA0F2 = A0F(cls, (String) obj);
                        objArr[i43] = fieldA0F2;
                    } else {
                        fieldA0F2 = (Field) obj;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0F2);
                    int i44 = i43 + 1;
                    obj2 = objArr[i44];
                    if (obj2 instanceof Field) {
                        fieldA0F3 = A0F(cls, (String) obj2);
                        objArr[i44] = fieldA0F3;
                    } else {
                        fieldA0F3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0F3);
                    i13 = i40;
                    i9 = 0;
                } else {
                    if (i42 == 12) {
                        if (((c52613PqK.A00 & 1) != 0 ? C0RG.A00 : C0RG.A01).equals(C0RG.A00) || (iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                        }
                    }
                    int i432 = iCharAt12 * 2;
                    obj = objArr[i432];
                    if (obj instanceof Field) {
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA0F2);
                    int i442 = i432 + 1;
                    obj2 = objArr[i442];
                    if (obj2 instanceof Field) {
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0F3);
                    i13 = i40;
                    i9 = 0;
                }
            } else {
                int iA0J3 = iA0J + 1;
                Field fieldA0F4 = A0F(cls, (String) objArr[iA0J]);
                if (i39 == 9 || i39 == 17) {
                    objArr2[((i33 / 3) * 2) + 1] = fieldA0F4.getType();
                } else if (i39 == 27 || i39 == 49) {
                    iA0J2 = AbstractC50864Ofz.A0J(objArr, objArr2, i33, iA0J3);
                    iA0J3 = iA0J2;
                } else if (i39 == 12 || i39 == 30 || i39 == 44) {
                    if (((c52613PqK.A00 & 1) != 0 ? C0RG.A00 : C0RG.A01) != C0RG.A00) {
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
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldA0F4);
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
                        fieldA0F = (Field) obj3;
                    } else {
                        fieldA0F = A0F(cls, (String) obj3);
                        objArr[i48] = fieldA0F;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA0F);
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
        C54632REo c54632REo = new C54632REo();
        c54632REo.A0B = iArr2;
        c54632REo.A0D = objArr2;
        c54632REo.A02 = iCharAt2;
        c54632REo.A01 = iCharAt3;
        c54632REo.A0A = interfaceC56191Rxp instanceof PPK;
        c54632REo.A0C = iArr;
        c54632REo.A00 = iCharAt6;
        c54632REo.A03 = i30;
        c54632REo.A08 = qag;
        c54632REo.A05 = qmf;
        c54632REo.A09 = qzc;
        c54632REo.A04 = c53615QTa;
        c54632REo.A07 = interfaceC56191Rxp;
        c54632REo.A06 = c53616QTb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54632REo;
    }

    private InterfaceC55997Rtz A0C(int pos) {
        int i = (pos / 3) * 2;
        Object[] objArr = this.A0D;
        InterfaceC55997Rtz interfaceC55997Rtz = (InterfaceC55997Rtz) objArr[i];
        if (interfaceC55997Rtz != null) {
            return interfaceC55997Rtz;
        }
        InterfaceC55997Rtz interfaceC55997RtzA00 = QYU.A02.A00((Class) objArr[i + 1]);
        objArr[i] = interfaceC55997RtzA00;
        return interfaceC55997RtzA00;
    }

    private Object A0D(int message, int fieldNumber, Object pos) {
        InterfaceC55997Rtz interfaceC55997RtzA0C = A0C(fieldNumber);
        if (!A0P(pos, message, fieldNumber)) {
            return interfaceC55997RtzA0C.BlJ();
        }
        Object object = A0E.getObject(pos, AbstractC50864Ofz.A0P(this.A0B, fieldNumber));
        if (A0O(object)) {
            return object;
        }
        Object objBlJ = interfaceC55997RtzA0C.BlJ();
        if (object == null) {
            return objBlJ;
        }
        interfaceC55997RtzA0C.Bjz(objBlJ, object);
        return objBlJ;
    }

    private Object A0E(Object message, int pos) {
        InterfaceC55997Rtz interfaceC55997RtzA0C = A0C(pos);
        long jA0P = AbstractC50864Ofz.A0P(this.A0B, pos);
        if (!A0N(pos, message)) {
            return interfaceC55997RtzA0C.BlJ();
        }
        Object object = A0E.getObject(message, jA0P);
        if (A0O(object)) {
            return object;
        }
        Object objBlJ = interfaceC55997RtzA0C.BlJ();
        if (object == null) {
            return objBlJ;
        }
        interfaceC55997RtzA0C.Bjz(objBlJ, object);
        return objBlJ;
    }

    public static Field A0F(Class messageClass, String fieldName) {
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

    public static List A0G(C54632REo c54632REo, Object obj, int i) {
        return c54632REo.A05.A01(obj, i & 1048575);
    }

    private void A0H(int message, int fieldNumber, Object pos, Object field) {
        A0E.putObject(pos, this.A0B[fieldNumber + 1] & 1048575, field);
        C54078Qo3.A04(pos, this.A0B[fieldNumber + 2] & 1048575, message);
    }

    private void A0I(C54019QmG message, Object typeAndOffset, int reader) throws Pd2 {
        long jA0H;
        Object objA0U;
        if ((536870912 & reader) != 0) {
            jA0H = AbstractC50863Ofy.A0H(reader);
            C54019QmG.A02(message, 2);
            objA0U = message.A03.A0V();
        } else {
            boolean z = this.A0A;
            jA0H = AbstractC50863Ofy.A0H(reader);
            C54019QmG.A02(message, 2);
            QSU qsu = message.A03;
            objA0U = z ? qsu.A0U() : qsu.A0T();
        }
        C54078Qo3.A05(typeAndOffset, jA0H, objA0U);
    }

    public static void A0J(C52744Pse c52744Pse, InterfaceC55997Rtz interfaceC55997Rtz, Object obj, int i) throws C52144Pcu {
        PPN ppn = c52744Pse.A00;
        int i2 = i << 3;
        ppn.A05(i2 | 3);
        interfaceC55997Rtz.DMb(ppn.A02, obj);
        ppn.A05(i2 | 4);
    }

    public static void A0K(C54632REo c54632REo, Object obj, int i) {
        C54078Qo3.A01.A07(obj, c54632REo.A0B[c54632REo.A0C[i] + 1] & 1048575);
    }

    public static void A0L(Object message) {
        if (!A0O(message)) {
            throw AnonymousClass002.A05(message, "Mutating immutable message: ", AnonymousClass001.A0k());
        }
    }

    private void A0M(Object message, int pos) {
        int i = this.A0B[pos + 2];
        long j = 1048575 & i;
        if (j != 1048575) {
            C54078Qo3.A04(message, j, (1 << (i >>> 20)) | C54078Qo3.A01.A05(message, j));
        }
    }

    private boolean A0N(int message, Object pos) {
        Object objA00;
        RKR rkr;
        boolean zIsEmpty;
        int[] iArr = this.A0B;
        int i = iArr[message + 2];
        long j = i & 1048575;
        if (j == 1048575) {
            int i2 = iArr[message + 1];
            long j2 = i2 & 1048575;
            switch (AbstractC50863Ofy.A04(i2)) {
                case 0:
                    if (Double.doubleToRawLongBits(C54078Qo3.A01.A02(pos, j2)) != 0) {
                        return true;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C54078Qo3.A01.A03(pos, j2)) != 0) {
                        return true;
                    }
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (C54078Qo3.A01.A06(pos, j2) != 0) {
                        return true;
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (C54078Qo3.A01.A05(pos, j2) != 0) {
                        return true;
                    }
                    break;
                case 7:
                    return C54078Qo3.A01.A0J(pos, j2);
                case 8:
                    objA00 = AbstractC53787QbF.A00(pos, j2);
                    if (objA00 instanceof String) {
                        zIsEmpty = ((String) objA00).isEmpty();
                        return !zIsEmpty;
                    }
                    if (!(objA00 instanceof RKR)) {
                        throw AbstractC50863Ofy.A0f();
                    }
                    rkr = RKR.A00;
                    zIsEmpty = rkr.equals(objA00);
                    return !zIsEmpty;
                case 9:
                case 17:
                    if (AbstractC53787QbF.A00(pos, j2) != null) {
                        return true;
                    }
                    break;
                case 10:
                    rkr = RKR.A00;
                    objA00 = AbstractC53787QbF.A00(pos, j2);
                    zIsEmpty = rkr.equals(objA00);
                    return !zIsEmpty;
                default:
                    throw AbstractC50863Ofy.A0f();
            }
        } else {
            if ((C54078Qo3.A01.A05(pos, j) & (1 << (i >>> 20))) != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0O(Object message) {
        if (message != null) {
            return ((message instanceof PPK) && (((PPK) message).memoizedSerializedSize & Integer.MIN_VALUE) == 0) ? false : true;
        }
        return false;
    }

    private boolean A0P(Object message, int fieldNumber, int pos) {
        return C54078Qo3.A01.A05(message, AbstractC50864Ofz.A0Q(this.A0B, pos)) == fieldNumber;
    }

    private boolean A0Q(Object message, int pos, int presenceFieldOffset, int presenceField, int presenceMask) {
        return presenceFieldOffset == 1048575 ? A0N(pos, message) : (presenceField & presenceMask) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x05e2, code lost:
    
        if (r40 != 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x05e4, code lost:
    
        if (r0 != r39) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x05e6, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x05e7, code lost:
    
        if (r0 > r39) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x05ed, code lost:
    
        if (r20 != r40) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x05ef, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x05f0, code lost:
    
        r0 = new p000X.Pd2("Failed to parse the message.");
        r0.unfinishedMessage = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x05f9, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0600, code lost:
    
        throw p000X.Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x060e, code lost:
    
        throw p000X.Pd2.A01("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0615, code lost:
    
        throw p000X.Pd2.A01("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b1, code lost:
    
        r1 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        if (r1 == 1048575) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b8, code lost:
    
        r10.putInt(r36, r1, r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
    
        r6 = r34.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        if (r6 >= r34.A03) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c5, code lost:
    
        p000X.C54078Qo3.A01.A07(r36, r34.A0B[r34.A0C[r6] + 1] & 1048575);
        r6 = r6 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:355:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0608 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A0R(C53487QJq message, Object data, byte[] position, int limit, int endDelimited, int registers) throws Pd2 {
        int iA06;
        int iA00;
        C53934QjE c53934QjE;
        Object objA0D;
        Object objValueOf;
        int i;
        long j;
        int iA05;
        String strA0v;
        Object objA0E;
        int iA04 = limit;
        A0L(data);
        Unsafe unsafe = A0E;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            if (iA04 < endDelimited) {
                iA06 = iA04 + 1;
                i4 = position[iA04];
                if (i4 < 0) {
                    iA06 = A08(message, position, i4, iA06);
                    i4 = message.A00;
                }
                int i7 = i4 >>> 3;
                int i8 = i4 & 7;
                if (i7 > i2) {
                    int i9 = i3 / 3;
                    if (i7 >= this.A02 && i7 <= this.A01) {
                        int[] iArr = this.A0B;
                        int length = (iArr.length / 3) - 1;
                        while (i9 <= length) {
                            int i10 = (length + i9) >>> 1;
                            iA00 = i10 * 3;
                            int i11 = iArr[iA00];
                            if (i7 != i11) {
                                if (i7 < i11) {
                                    length = i10 - 1;
                                } else {
                                    i9 = i10 + 1;
                                }
                            }
                        }
                    }
                    iA00 = 0;
                    if (i4 == registers || registers == 0) {
                        PPK ppk = (PPK) data;
                        c53934QjE = ppk.unknownFields;
                        if (c53934QjE == C53934QjE.A05) {
                            c53934QjE = new C53934QjE();
                            ppk.unknownFields = c53934QjE;
                        }
                        iA04 = A04(message, c53934QjE, position, i4, iA06, endDelimited);
                        i3 = iA00;
                        i2 = i7;
                    }
                } else {
                    iA00 = A00(i7);
                }
                i3 = iA00;
                if (iA00 != -1) {
                    int[] iArr2 = this.A0B;
                    int i12 = iArr2[iA00 + 1];
                    int iA042 = AbstractC50863Ofy.A04(i12);
                    long j2 = i12 & 1048575;
                    if (iA042 <= 17) {
                        int i13 = iArr2[iA00 + 2];
                        int i14 = 1 << (i13 >>> 20);
                        int i15 = i13 & 1048575;
                        int i16 = i6;
                        if (i15 != i16) {
                            if (i16 != 1048575) {
                                unsafe.putInt(data, i16, i5);
                            }
                            i5 = i15 == 1048575 ? 0 : unsafe.getInt(data, i15);
                            i6 = i15;
                        }
                        switch (iA042) {
                            case 0:
                                if (i8 == 1) {
                                    C54078Qo3.A01.A0A(data, j2, Double.longBitsToDouble(AbstractC50867Og2.A0J(position, iA06)));
                                    iA04 = iA06 + 8;
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 1:
                                if (i8 == 5) {
                                    C54078Qo3.A01.A0B(data, j2, Float.intBitsToFloat(AbstractC50867Og2.A0D(position, iA06)));
                                    iA04 = iA06 + 4;
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 2:
                            case 3:
                                if (i8 == 0) {
                                    iA04 = A07(message, position, iA06);
                                    j = message.A01;
                                    unsafe.putLong(data, j2, j);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 4:
                            case 11:
                            case 12:
                                if (i8 == 0) {
                                    iA04 = A06(message, position, iA06);
                                    iA05 = message.A00;
                                    unsafe.putInt(data, j2, iA05);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 5:
                            case 14:
                                if (i8 == 1) {
                                    unsafe.putLong(data, j2, AbstractC50867Og2.A0J(position, iA06));
                                    iA04 = iA06 + 8;
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 6:
                            case 13:
                                if (i8 == 5) {
                                    unsafe.putInt(data, j2, AbstractC50867Og2.A0D(position, iA06));
                                    iA04 = iA06 + 4;
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 7:
                                if (i8 == 0) {
                                    iA04 = A07(message, position, iA06);
                                    C54078Qo3.A01.A0F(data, j2, AnonymousClass001.A1N((message.A01 > 0L ? 1 : (message.A01 == 0L ? 0 : -1))));
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 8:
                                if (i8 == 2) {
                                    int i17 = i12 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                                    iA04 = A06(message, position, iA06);
                                    int i18 = message.A00;
                                    if (i17 == 0) {
                                        if (i18 < 0) {
                                            break;
                                        } else {
                                            if (i18 != 0) {
                                                strA0v = AbstractC50863Ofy.A0v(AbstractC53353QDj.A04, position, iA04, i18);
                                                message.A03 = strA0v;
                                                iA04 += i18;
                                            }
                                            message.A03 = "";
                                        }
                                    } else if (i18 < 0) {
                                        break;
                                    } else {
                                        if (i18 != 0) {
                                            strA0v = AbstractC53647QUr.A00.A02(position, iA04, i18);
                                            message.A03 = strA0v;
                                            iA04 += i18;
                                        }
                                        message.A03 = "";
                                    }
                                    unsafe.putObject(data, j2, message.A03);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 9:
                                if (i8 == 2) {
                                    objA0E = A0E(data, iA00);
                                    iA04 = A01(message, A0C(iA00), objA0E, position, iA06, endDelimited);
                                    unsafe.putObject(data, AbstractC50864Ofz.A0P(this.A0B, iA00), objA0E);
                                    A0M(data, iA00);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 10:
                                if (i8 == 2) {
                                    iA04 = A05(message, position, iA06);
                                    unsafe.putObject(data, j2, message.A03);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 15:
                                if (i8 == 0) {
                                    iA04 = A06(message, position, iA06);
                                    iA05 = AbstractC50863Ofy.A05(message.A00);
                                    unsafe.putInt(data, j2, iA05);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 16:
                                if (i8 == 0) {
                                    iA04 = A07(message, position, iA06);
                                    long j3 = message.A01;
                                    j = (-(j3 & 1)) ^ (j3 >>> 1);
                                    unsafe.putLong(data, j2, j);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                            case 17:
                                if (i8 == 3) {
                                    objA0E = A0E(data, iA00);
                                    iA04 = A02(message, A0C(iA00), objA0E, position, iA06, endDelimited, (i7 << 3) | 4);
                                    unsafe.putObject(data, AbstractC50864Ofz.A0P(this.A0B, iA00), objA0E);
                                    A0M(data, iA00);
                                    i5 |= i14;
                                    i2 = i7;
                                }
                                break;
                        }
                    } else if (iA042 == 27) {
                        if (i8 == 2) {
                            Ry8 ry8Bkn = (Ry8) unsafe.getObject(data, j2);
                            if (!((AbstractC55217Rch) ry8Bkn).A00) {
                                ry8Bkn = ry8Bkn.Bkn(AbstractC50864Ofz.A0E(ry8Bkn));
                                unsafe.putObject(data, j2, ry8Bkn);
                            }
                            InterfaceC55997Rtz interfaceC55997RtzA0C = A0C(iA00);
                            do {
                                Object objBlJ = interfaceC55997RtzA0C.BlJ();
                                iA04 = A01(message, interfaceC55997RtzA0C, objBlJ, position, iA06, endDelimited);
                                interfaceC55997RtzA0C.Bi4(objBlJ);
                                message.A03 = objBlJ;
                                ry8Bkn.add(objBlJ);
                                if (iA04 < endDelimited) {
                                    iA06 = A06(message, position, iA04);
                                }
                            } while (i4 == message.A00);
                        }
                        i2 = i7;
                    } else {
                        if (iA042 > 49) {
                            if (iA042 != 50) {
                                long j4 = iArr2[iA00 + 2] & 1048575;
                                switch (iA042) {
                                    case 51:
                                        if (i8 == 1) {
                                            unsafe.putObject(data, j2, Double.valueOf(Double.longBitsToDouble(AbstractC50867Og2.A0J(position, iA06))));
                                            iA04 = iA06 + 8;
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 52:
                                        if (i8 == 5) {
                                            unsafe.putObject(data, j2, Float.valueOf(Float.intBitsToFloat(AbstractC50867Og2.A0D(position, iA06))));
                                            iA04 = iA06 + 4;
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 53:
                                    case 54:
                                        if (i8 == 0) {
                                            iA04 = A07(message, position, iA06);
                                            objValueOf = Long.valueOf(message.A01);
                                            unsafe.putObject(data, j2, objValueOf);
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 55:
                                    case 62:
                                        if (i8 == 0) {
                                            iA04 = A06(message, position, iA06);
                                            objValueOf = Integer.valueOf(message.A00);
                                            unsafe.putObject(data, j2, objValueOf);
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                    case 65:
                                        if (i8 == 1) {
                                            unsafe.putObject(data, j2, Long.valueOf(AbstractC50867Og2.A0J(position, iA06)));
                                            iA04 = iA06 + 8;
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 57:
                                    case 64:
                                        if (i8 == 5) {
                                            unsafe.putObject(data, j2, Integer.valueOf(AbstractC50867Og2.A0D(position, iA06)));
                                            iA04 = iA06 + 4;
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 58:
                                        if (i8 == 0) {
                                            iA04 = A07(message, position, iA06);
                                            objValueOf = Boolean.valueOf(AnonymousClass001.A1N((message.A01 > 0L ? 1 : (message.A01 == 0L ? 0 : -1))));
                                            unsafe.putObject(data, j2, objValueOf);
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 59:
                                        if (i8 == 2) {
                                            iA04 = A06(message, position, iA06);
                                            int i19 = message.A00;
                                            if (i19 == 0) {
                                                unsafe.putObject(data, j2, "");
                                            } else {
                                                if ((i12 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0) {
                                                    if (AbstractC53647QUr.A00.A01(position, iA04, iA04 + i19) != 0) {
                                                        throw Pd2.A01("Protocol message had invalid UTF-8.");
                                                    }
                                                }
                                                unsafe.putObject(data, j2, AbstractC50863Ofy.A0v(AbstractC53353QDj.A04, position, iA04, i19));
                                                iA04 += i19;
                                            }
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 60:
                                        if (i8 == 2) {
                                            objA0D = A0D(i7, iA00, data);
                                            iA04 = A01(message, A0C(iA00), objA0D, position, iA06, endDelimited);
                                            A0H(i7, iA00, data, objA0D);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 61:
                                        if (i8 == 2) {
                                            iA04 = A05(message, position, iA06);
                                            unsafe.putObject(data, j2, message.A03);
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                        if (i8 == 0) {
                                            iA04 = A06(message, position, iA06);
                                            unsafe.putObject(data, j2, Integer.valueOf(message.A00));
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 66:
                                        if (i8 == 0) {
                                            iA04 = A06(message, position, iA06);
                                            objValueOf = Integer.valueOf(AbstractC50863Ofy.A05(message.A00));
                                            unsafe.putObject(data, j2, objValueOf);
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 67:
                                        if (i8 == 0) {
                                            iA04 = A07(message, position, iA06);
                                            objValueOf = Long.valueOf(AbstractC50865Og0.A0H(message.A01));
                                            unsafe.putObject(data, j2, objValueOf);
                                            unsafe.putInt(data, j4, i7);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    case 68:
                                        if (i8 == 3) {
                                            objA0D = A0D(i7, iA00, data);
                                            iA04 = A02(message, A0C(iA00), objA0D, position, iA06, endDelimited, (i4 & (-8)) | 4);
                                            A0H(i7, iA00, data, objA0D);
                                            break;
                                        }
                                        iA04 = iA06;
                                        break;
                                    default:
                                        iA04 = iA06;
                                        break;
                                }
                            } else if (i8 == 2) {
                                Object object = unsafe.getObject(data, j2);
                                if (!((OLA) object).isMutable) {
                                    OLA olaA01 = OLA.A00.A01();
                                    C53616QTb.A00(olaA01, object);
                                    unsafe.putObject(data, j2, olaA01);
                                }
                                throw AnonymousClass001.A0R("getMetadata");
                            }
                        } else {
                            long j5 = i12;
                            iA04 = iA06;
                            Ry8 ry8Bkn2 = (Ry8) unsafe.getObject(data, j2);
                            if (!((AbstractC55217Rch) ry8Bkn2).A00) {
                                ry8Bkn2 = ry8Bkn2.Bkn(AbstractC50864Ofz.A0E(ry8Bkn2));
                                unsafe.putObject(data, j2, ry8Bkn2);
                            }
                            switch (iA042) {
                                case 18:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            throw AnonymousClass001.A0R("addDouble");
                                        }
                                        if (iA04 != i) {
                                            break;
                                        }
                                    } else if (i8 == 1) {
                                        throw AnonymousClass001.A0R("addDouble");
                                    }
                                    break;
                                case 19:
                                case 36:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            throw AnonymousClass001.A0R("addFloat");
                                        }
                                        if (iA04 != i) {
                                        }
                                    } else if (i8 == 5) {
                                        throw AnonymousClass001.A0R("addFloat");
                                    }
                                    break;
                                case 20:
                                case 21:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            A07(message, position, iA04);
                                            throw AnonymousClass001.A0R("addLong");
                                        }
                                        if (iA04 != i) {
                                        }
                                    } else if (i8 == 0) {
                                        A07(message, position, iA06);
                                        throw AnonymousClass001.A0R("addLong");
                                    }
                                    break;
                                case 22:
                                case 29:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            A06(message, position, iA04);
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                        if (iA04 != i) {
                                        }
                                    }
                                    if (i8 == 0) {
                                        A06(message, position, iA06);
                                        throw AbstractC50863Ofy.A0i();
                                    }
                                    break;
                                case 23:
                                case 27:
                                case 32:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                case 46:
                                default:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            throw AnonymousClass001.A0R("addLong");
                                        }
                                        if (iA04 != i) {
                                        }
                                    } else if (i8 == 1) {
                                        throw AnonymousClass001.A0R("addLong");
                                    }
                                    break;
                                case 24:
                                case 31:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                case 45:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                        if (iA04 != i) {
                                        }
                                    } else if (i8 == 5) {
                                        throw AbstractC50863Ofy.A0i();
                                    }
                                    break;
                                case 25:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            A07(message, position, iA04);
                                            throw AnonymousClass001.A0R("addBoolean");
                                        }
                                        if (iA04 != i) {
                                        }
                                    } else if (i8 == 0) {
                                        A07(message, position, iA06);
                                        throw AnonymousClass001.A0R("addBoolean");
                                    }
                                    break;
                                case 26:
                                    if (i8 == 2) {
                                        long j6 = j5 & 536870912;
                                        iA04 = A06(message, position, iA06);
                                        int i20 = message.A00;
                                        if (j6 != 0) {
                                            if (i20 < 0) {
                                                break;
                                            } else {
                                                do {
                                                    if (i20 == 0) {
                                                        ry8Bkn2.add("");
                                                    } else {
                                                        if (AbstractC53647QUr.A00.A01(position, iA04, iA04 + i20) != 0) {
                                                            throw Pd2.A01("Protocol message had invalid UTF-8.");
                                                        }
                                                        AbstractC50864Ofz.A1V(AbstractC53353QDj.A04, ry8Bkn2, position, iA04, i20);
                                                        iA04 += i20;
                                                    }
                                                    if (iA04 >= endDelimited) {
                                                        break;
                                                    } else {
                                                        int iA062 = A06(message, position, iA04);
                                                        if (i4 != message.A00) {
                                                            break;
                                                        } else {
                                                            iA04 = A06(message, position, iA062);
                                                            i20 = message.A00;
                                                        }
                                                    }
                                                } while (i20 >= 0);
                                            }
                                        } else if (i20 < 0) {
                                            break;
                                        } else {
                                            do {
                                                if (i20 == 0) {
                                                    ry8Bkn2.add("");
                                                } else {
                                                    AbstractC50864Ofz.A1V(AbstractC53353QDj.A04, ry8Bkn2, position, iA04, i20);
                                                    iA04 += i20;
                                                }
                                                if (iA04 >= endDelimited) {
                                                    break;
                                                } else {
                                                    int iA063 = A06(message, position, iA04);
                                                    if (i4 != message.A00) {
                                                        break;
                                                    } else {
                                                        iA04 = A06(message, position, iA063);
                                                        i20 = message.A00;
                                                    }
                                                }
                                            } while (i20 >= 0);
                                        }
                                    }
                                    break;
                                case 28:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        int i21 = message.A00;
                                        if (i21 < 0) {
                                            break;
                                        } else {
                                            int length2 = position.length;
                                            while (i21 <= length2 - iA04) {
                                                if (i21 == 0) {
                                                    ry8Bkn2.add(RKR.A00);
                                                } else {
                                                    ry8Bkn2.add(RKR.A01(position, iA04, i21));
                                                    iA04 += i21;
                                                }
                                                if (iA04 >= endDelimited) {
                                                    break;
                                                } else {
                                                    int iA064 = A06(message, position, iA04);
                                                    if (i4 != message.A00) {
                                                        break;
                                                    } else {
                                                        iA04 = A06(message, position, iA064);
                                                        i21 = message.A00;
                                                        if (i21 < 0) {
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
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        int i22 = message.A00 + iA04;
                                        if (iA04 >= i22) {
                                            if (iA04 != i22) {
                                                break;
                                            } else {
                                                QZC qzc = QVL.A01;
                                                break;
                                            }
                                        } else {
                                            A06(message, position, iA04);
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                    } else if (i8 == 0) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                case 47:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            A06(message, position, iA04);
                                            throw AbstractC50863Ofy.A0i();
                                        }
                                        if (iA04 != i) {
                                        }
                                    } else if (i8 == 0) {
                                        A06(message, position, iA06);
                                        throw AbstractC50863Ofy.A0i();
                                    }
                                    break;
                                case 34:
                                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                    if (i8 == 2) {
                                        iA04 = A06(message, position, iA06);
                                        i = message.A00 + iA04;
                                        if (iA04 < i) {
                                            A07(message, position, iA04);
                                            throw AnonymousClass001.A0R("addLong");
                                        }
                                        if (iA04 != i) {
                                        }
                                    } else if (i8 == 0) {
                                        A07(message, position, iA06);
                                        throw AnonymousClass001.A0R("addLong");
                                    }
                                    break;
                                case 49:
                                    if (i8 == 3) {
                                        InterfaceC55997Rtz interfaceC55997RtzA0C2 = A0C(iA00);
                                        int iA065 = iA06;
                                        int i23 = (i4 & (-8)) | 4;
                                        do {
                                            iA04 = A03(message, interfaceC55997RtzA0C2, position, iA065, endDelimited, i23);
                                            ry8Bkn2.add(message.A03);
                                            if (iA04 >= endDelimited) {
                                                break;
                                            } else {
                                                iA065 = A06(message, position, iA04);
                                            }
                                        } while (i4 == message.A00);
                                    }
                                    break;
                            }
                        }
                        if (iA04 == iA06) {
                            iA06 = iA04;
                        } else {
                            continue;
                            i2 = i7;
                        }
                    }
                } else {
                    iA00 = 0;
                }
                if (i4 == registers) {
                }
                PPK ppk2 = (PPK) data;
                c53934QjE = ppk2.unknownFields;
                if (c53934QjE == C53934QjE.A05) {
                }
                iA04 = A04(message, c53934QjE, position, i4, iA06, endDelimited);
                i3 = iA00;
                i2 = i7;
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
    @Override // p000X.InterfaceC55997Rtz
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
                    if (A0N(i, obj) != A0N(i, obj2)) {
                        break;
                    } else {
                        AbstractC53787QbF abstractC53787QbF = C54078Qo3.A01;
                        jA06 = Double.doubleToLongBits(abstractC53787QbF.A02(obj, jA0H));
                        jA062 = Double.doubleToLongBits(abstractC53787QbF.A02(obj2, jA0H));
                        if (jA06 == jA062) {
                            break;
                        }
                    }
                case 1:
                    if (A0N(i, obj) != A0N(i, obj2)) {
                        break;
                    } else {
                        AbstractC53787QbF abstractC53787QbF2 = C54078Qo3.A01;
                        int iFloatToIntBits = Float.floatToIntBits(abstractC53787QbF2.A03(obj, jA0H));
                        zA0J = Float.floatToIntBits(abstractC53787QbF2.A03(obj2, jA0H));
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
                    if (A0N(i, obj) != A0N(i, obj2)) {
                        break;
                    } else {
                        AbstractC53787QbF abstractC53787QbF3 = C54078Qo3.A01;
                        jA06 = abstractC53787QbF3.A06(obj, jA0H);
                        jA062 = abstractC53787QbF3.A06(obj2, jA0H);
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
                    if (A0N(i, obj) != A0N(i, obj2)) {
                        break;
                    } else {
                        AbstractC53787QbF abstractC53787QbF4 = C54078Qo3.A01;
                        int iA05 = abstractC53787QbF4.A05(obj, jA0H);
                        zA0J = abstractC53787QbF4.A05(obj2, jA0H);
                        z2 = iA05;
                        if (z2 != zA0J) {
                        }
                    }
                    break;
                case 7:
                    if (A0N(i, obj) != A0N(i, obj2)) {
                        break;
                    } else {
                        AbstractC53787QbF abstractC53787QbF5 = C54078Qo3.A01;
                        boolean zA0J2 = abstractC53787QbF5.A0J(obj, jA0H);
                        zA0J = abstractC53787QbF5.A0J(obj2, jA0H);
                        z2 = zA0J2;
                        if (z2 != zA0J) {
                        }
                    }
                    break;
                case 8:
                case 9:
                case 10:
                case 17:
                    boolean zA0N = A0N(i, obj);
                    zA05 = A0N(i, obj2);
                    z = zA0N;
                    if (z != zA05) {
                        break;
                    }
                    AbstractC53787QbF abstractC53787QbF6 = C54078Qo3.A01;
                    Object objA07 = abstractC53787QbF6.A07(obj, jA0H);
                    Object objA072 = abstractC53787QbF6.A07(obj2, jA0H);
                    QZC qzc = QVL.A01;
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
                    AbstractC53787QbF abstractC53787QbF62 = C54078Qo3.A01;
                    Object objA073 = abstractC53787QbF62.A07(obj, jA0H);
                    Object objA0722 = abstractC53787QbF62.A07(obj2, jA0H);
                    QZC qzc2 = QVL.A01;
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
                    AbstractC53787QbF abstractC53787QbF7 = C54078Qo3.A01;
                    int iA052 = abstractC53787QbF7.A05(obj, jA0Q);
                    zA05 = abstractC53787QbF7.A05(obj2, jA0Q);
                    z = iA052;
                    if (z != zA05) {
                    }
                    AbstractC53787QbF abstractC53787QbF622 = C54078Qo3.A01;
                    Object objA0732 = abstractC53787QbF622.A07(obj, jA0H);
                    Object objA07222 = abstractC53787QbF622.A07(obj2, jA0H);
                    QZC qzc22 = QVL.A01;
                    if (objA0732 == objA07222) {
                    }
                    break;
                default:
            }
        }
        return ((PPK) obj).unknownFields.equals(((PPK) obj2).unknownFields);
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
    @Override // p000X.InterfaceC55997Rtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int BD8(Object obj) {
        int i;
        int i2;
        int iA03;
        int iA032;
        int iA01;
        int iA012;
        boolean zA0Q;
        boolean zA0Q2;
        Object object;
        int iA09;
        int iA033;
        int length;
        int iA00;
        int length2;
        int iA002;
        int iA092;
        int length3;
        Unsafe unsafe = A0E;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.A0B;
            if (i >= iArr.length) {
                return i5 + ((PPK) obj).unknownFields.A01();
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
            Pg9[] pg9Arr = Pg9.A00;
            switch (iA04) {
                case 0:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 8;
                        i5 += iA03;
                    }
                case 1:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 4;
                        i5 += iA03;
                    }
                case 2:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A01(j2);
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 3:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        long j3 = unsafe.getLong(obj, j);
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A01(j3);
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 4:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA012 = unsafe.getInt(obj, j);
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = iA012 >= 0 ? PPN.A00(iA012) : 10;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 5:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 8;
                        i5 += iA03;
                    }
                case 6:
                    zA0Q = A0Q(obj, i, i3, i4, i2);
                    if (!zA0Q) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 4;
                        i5 += iA03;
                    }
                case 7:
                    zA0Q2 = A0Q(obj, i, i3, i4, i2);
                    if (!zA0Q2) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 1;
                        i5 += iA03;
                    }
                case 8:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        object = unsafe.getObject(obj, j);
                        if (object instanceof RKR) {
                            String strA00 = (String) object;
                            int iA034 = AbstractC54023QmQ.A03(i7);
                            try {
                                strA00 = AbstractC53647QUr.A00(strA00);
                                length3 = strA00;
                            } catch (C52319Pka unused) {
                                length3 = strA00.getBytes(AbstractC53353QDj.A04).length;
                            }
                            iA03 = iA034 + PPN.A00(length3) + length3;
                        } else {
                            iA03 = AbstractC54023QmQ.A03(i7) + AbstractC54023QmQ.A04((RKR) object);
                        }
                        i5 += iA03;
                    }
                case 9:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        Object object2 = unsafe.getObject(obj, j);
                        InterfaceC55997Rtz interfaceC55997RtzA0C = A0C(i);
                        QZC qzc = QVL.A01;
                        iA032 = AbstractC54023QmQ.A03(i7);
                        int iA0D = ((AbstractC54628REk) ((InterfaceC56191Rxp) object2)).A0D(interfaceC55997RtzA0C);
                        iA01 = PPN.A00(iA0D) + iA0D;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 10:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + AbstractC54023QmQ.A04((RKR) unsafe.getObject(obj, j));
                        i5 += iA03;
                    }
                case 11:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A00(i10);
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 12:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA012 = unsafe.getInt(obj, j);
                        iA032 = AbstractC54023QmQ.A03(i7);
                        if (iA012 >= 0) {
                        }
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    break;
                case 13:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 4;
                        i5 += iA03;
                    }
                case 14:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 8;
                        i5 += iA03;
                    }
                case 15:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        int i11 = unsafe.getInt(obj, j);
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A00((i11 >> 31) ^ (i11 << 1));
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 16:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        long j4 = unsafe.getLong(obj, j);
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A01((j4 >> 63) ^ (j4 << 1));
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 17:
                    if (A0Q(obj, i, i3, i4, i2)) {
                        InterfaceC56191Rxp interfaceC56191Rxp = (InterfaceC56191Rxp) unsafe.getObject(obj, j);
                        InterfaceC55997Rtz interfaceC55997RtzA0C2 = A0C(i);
                        iA032 = AbstractC54023QmQ.A03(i7) * 2;
                        iA01 = ((AbstractC54628REk) interfaceC56191Rxp).A0D(interfaceC55997RtzA0C2);
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 18:
                case 23:
                case 32:
                    int iA093 = A09((List) unsafe.getObject(obj, j));
                    iA03 = iA093 != 0 ? iA093 * (AbstractC54023QmQ.A03(i7) + 8) : 0;
                    i5 += iA03;
                case 19:
                case 24:
                case 31:
                    int iA094 = A09((List) unsafe.getObject(obj, j));
                    iA03 = 0;
                    if (iA094 != 0) {
                        iA03 = iA094 * (AbstractC54023QmQ.A03(i7) + 4);
                    }
                    i5 += iA03;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    if (A09(list) != 0) {
                        int size = list.size();
                        iA032 = 0;
                        if (size != 0) {
                            for (int i12 = 0; i12 < size; i12++) {
                                iA032 += PPN.A01(ECI.A08(list, i12));
                            }
                        }
                        iA01 = list.size() * AbstractC54023QmQ.A03(i7);
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    i5 += iA03;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    iA09 = A09(list2);
                    if (iA09 != 0) {
                        int size2 = list2.size();
                        iA032 = 0;
                        if (size2 != 0) {
                            for (int i13 = 0; i13 < size2; i13++) {
                                iA032 += PPN.A01(ECI.A08(list2, i13));
                            }
                        }
                        iA033 = AbstractC54023QmQ.A03(i7);
                        iA01 = iA09 * iA033;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    i5 += iA03;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    iA09 = A09(list3);
                    if (iA09 != 0) {
                        QZC qzc2 = QVL.A01;
                        int size3 = list3.size();
                        iA032 = 0;
                        if (size3 != 0) {
                            for (int i14 = 0; i14 < size3; i14++) {
                                int iA06 = AbstractC93754aD.A06(list3, i14);
                                boolean z = PPN.A05;
                                iA032 += iA06 >= 0 ? PPN.A00(iA06) : 10;
                            }
                        }
                        iA033 = AbstractC54023QmQ.A03(i7);
                        iA01 = iA09 * iA033;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    i5 += iA03;
                case 25:
                    int iA095 = A09((List) unsafe.getObject(obj, j));
                    if (iA095 != 0) {
                        iA03 = iA095 * (AbstractC54023QmQ.A03(i7) + 1);
                    }
                    i5 += iA03;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int iA096 = A09(list4);
                    int i15 = 0;
                    if (iA096 != 0) {
                        iA03 = AbstractC54023QmQ.A03(i7) * iA096;
                        if (list4 instanceof InterfaceC56203Ry4) {
                            InterfaceC56203Ry4 interfaceC56203Ry4 = (InterfaceC56203Ry4) list4;
                            while (i15 < iA096) {
                                Object objB8U = interfaceC56203Ry4.B8U(i15);
                                if (objB8U instanceof RKR) {
                                    iA002 = AbstractC54023QmQ.A04((RKR) objB8U);
                                } else {
                                    String strA002 = (String) objB8U;
                                    try {
                                        strA002 = AbstractC53647QUr.A00(strA002);
                                        length2 = strA002;
                                    } catch (C52319Pka unused2) {
                                        length2 = strA002.getBytes(AbstractC53353QDj.A04).length;
                                    }
                                    iA002 = PPN.A00(length2) + length2;
                                }
                                iA03 += iA002;
                                i15++;
                            }
                        } else {
                            while (i15 < iA096) {
                                Object obj2 = list4.get(i15);
                                if (obj2 instanceof RKR) {
                                    iA00 = AbstractC54023QmQ.A04((RKR) obj2);
                                } else {
                                    String strA003 = (String) obj2;
                                    try {
                                        strA003 = AbstractC53647QUr.A00(strA003);
                                        length = strA003;
                                    } catch (C52319Pka unused3) {
                                        length = strA003.getBytes(AbstractC53353QDj.A04).length;
                                    }
                                    iA00 = PPN.A00(length) + length;
                                }
                                iA03 += iA00;
                                i15++;
                            }
                        }
                    }
                    i5 += iA03;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(obj, j);
                    InterfaceC55997Rtz interfaceC55997RtzA0C3 = A0C(i);
                    int iA097 = A09(list5);
                    if (iA097 != 0) {
                        iA03 = AbstractC54023QmQ.A03(i7) * iA097;
                        for (int i16 = 0; i16 < iA097; i16++) {
                            int iA0D2 = ((AbstractC54628REk) ((InterfaceC56191Rxp) list5.get(i16))).A0D(interfaceC55997RtzA0C3);
                            iA03 += PPN.A00(iA0D2) + iA0D2;
                        }
                    }
                    i5 += iA03;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int iA098 = A09(list6);
                    if (iA098 != 0) {
                        iA03 = iA098 * AbstractC54023QmQ.A03(i7);
                        for (int i17 = 0; i17 < list6.size(); i17++) {
                            iA03 += AbstractC54023QmQ.A04((RKR) list6.get(i17));
                        }
                    }
                    i5 += iA03;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(obj, j);
                    iA09 = A09(list7);
                    if (iA09 != 0) {
                        int size4 = list7.size();
                        iA032 = 0;
                        if (size4 != 0) {
                            for (int i18 = 0; i18 < size4; i18++) {
                                iA032 += PPN.A00(AbstractC93754aD.A06(list7, i18));
                            }
                        }
                        iA033 = AbstractC54023QmQ.A03(i7);
                        iA01 = iA09 * iA033;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    i5 += iA03;
                case 30:
                    List list8 = (List) unsafe.getObject(obj, j);
                    iA09 = A09(list8);
                    if (iA09 != 0) {
                        QZC qzc3 = QVL.A01;
                        int size5 = list8.size();
                        iA032 = 0;
                        if (size5 != 0) {
                            for (int i19 = 0; i19 < size5; i19++) {
                                int iA062 = AbstractC93754aD.A06(list8, i19);
                                boolean z2 = PPN.A05;
                                iA032 += iA062 >= 0 ? PPN.A00(iA062) : 10;
                            }
                        }
                        iA033 = AbstractC54023QmQ.A03(i7);
                        iA01 = iA09 * iA033;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    i5 += iA03;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    List list9 = (List) unsafe.getObject(obj, j);
                    iA09 = A09(list9);
                    if (iA09 != 0) {
                        int size6 = list9.size();
                        iA032 = 0;
                        if (size6 != 0) {
                            for (int i20 = 0; i20 < size6; i20++) {
                                iA032 += PPN.A00(AbstractC50865Og0.A0E(list9, i20));
                            }
                        }
                        iA033 = AbstractC54023QmQ.A03(i7);
                        iA01 = iA09 * iA033;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    i5 += iA03;
                case 34:
                    List list10 = (List) unsafe.getObject(obj, j);
                    iA09 = A09(list10);
                    if (iA09 != 0) {
                        QZC qzc4 = QVL.A01;
                        int size7 = list10.size();
                        iA032 = 0;
                        if (size7 != 0) {
                            for (int i21 = 0; i21 < size7; i21++) {
                                iA032 += PPN.A01(AbstractC50865Og0.A0J(list10, i21));
                            }
                        }
                        iA033 = AbstractC54023QmQ.A03(i7);
                        iA01 = iA09 * iA033;
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                    i5 += iA03;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                case 46:
                    iA092 = A09((List) unsafe.getObject(obj, j)) * 8;
                    if (iA092 <= 0) {
                        iA03 = AbstractC54023QmQ.A03(i7) + PPN.A00(iA092) + iA092;
                        i5 += iA03;
                    }
                case 36:
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                case 45:
                    iA092 = A09((List) unsafe.getObject(obj, j)) * 4;
                    if (iA092 <= 0) {
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int iA099 = A09(list11);
                    if (iA099 != 0) {
                        iA092 = 0;
                        for (int i22 = 0; i22 < iA099; i22++) {
                            iA092 += PPN.A01(ECI.A08(list11, i22));
                        }
                        if (iA092 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int iA0910 = A09(list12);
                    if (iA0910 != 0) {
                        iA092 = 0;
                        for (int i23 = 0; i23 < iA0910; i23++) {
                            iA092 += PPN.A01(ECI.A08(list12, i23));
                        }
                        if (iA092 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    List list13 = (List) unsafe.getObject(obj, j);
                    QZC qzc5 = QVL.A01;
                    int size8 = list13.size();
                    if (size8 != 0) {
                        iA092 = 0;
                        for (int i24 = 0; i24 < size8; i24++) {
                            int iA063 = AbstractC93754aD.A06(list13, i24);
                            boolean z3 = PPN.A05;
                            iA092 += iA063 >= 0 ? PPN.A00(iA063) : 10;
                        }
                        if (iA092 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    iA092 = A09((List) unsafe.getObject(obj, j));
                    if (iA092 <= 0) {
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    List list14 = (List) unsafe.getObject(obj, j);
                    int iA0911 = A09(list14);
                    if (iA0911 != 0) {
                        iA092 = 0;
                        for (int i25 = 0; i25 < iA0911; i25++) {
                            iA092 += PPN.A00(AbstractC93754aD.A06(list14, i25));
                        }
                        if (iA092 <= 0) {
                        }
                    }
                    break;
                case 44:
                    List list15 = (List) unsafe.getObject(obj, j);
                    QZC qzc6 = QVL.A01;
                    int size9 = list15.size();
                    if (size9 != 0) {
                        iA092 = 0;
                        for (int i26 = 0; i26 < size9; i26++) {
                            int iA064 = AbstractC93754aD.A06(list15, i26);
                            boolean z4 = PPN.A05;
                            iA092 += iA064 >= 0 ? PPN.A00(iA064) : 10;
                        }
                        if (iA092 <= 0) {
                        }
                    }
                    break;
                case 47:
                    List list16 = (List) unsafe.getObject(obj, j);
                    int iA0912 = A09(list16);
                    if (iA0912 != 0) {
                        iA092 = 0;
                        for (int i27 = 0; i27 < iA0912; i27++) {
                            iA092 += PPN.A00(AbstractC50865Og0.A0E(list16, i27));
                        }
                        if (iA092 <= 0) {
                        }
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    List list17 = (List) unsafe.getObject(obj, j);
                    QZC qzc7 = QVL.A01;
                    int size10 = list17.size();
                    if (size10 != 0) {
                        iA092 = 0;
                        for (int i28 = 0; i28 < size10; i28++) {
                            iA092 += PPN.A01(AbstractC50865Og0.A0J(list17, i28));
                        }
                        if (iA092 <= 0) {
                        }
                    }
                    break;
                case 49:
                    List list18 = (List) unsafe.getObject(obj, j);
                    InterfaceC55997Rtz interfaceC55997RtzA0C4 = A0C(i);
                    int iA0913 = A09(list18);
                    if (iA0913 != 0) {
                        iA03 = 0;
                        for (int i29 = 0; i29 < iA0913; i29++) {
                            iA03 += (AbstractC54023QmQ.A03(i7) * 2) + ((AbstractC54628REk) ((InterfaceC56191Rxp) list18.get(i29))).A0D(interfaceC55997RtzA0C4);
                        }
                    }
                    i5 += iA03;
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
                    i5 += iA03;
                case 51:
                    if (A0P(obj, i7, i)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 8;
                        i5 += iA03;
                    }
                case 52:
                    if (A0P(obj, i7, i)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 4;
                        i5 += iA03;
                    }
                case 53:
                    i = A0P(obj, i7, i) ? 0 : i + 3;
                    long jA07 = AnonymousClass001.A07(AbstractC53787QbF.A00(obj, j));
                    iA032 = AbstractC54023QmQ.A03(i7);
                    iA01 = PPN.A01(jA07);
                    iA03 = iA032 + iA01;
                    i5 += iA03;
                case 54:
                    if (!A0P(obj, i7, i)) {
                    }
                    long jA072 = AnonymousClass001.A07(AbstractC53787QbF.A00(obj, j));
                    iA032 = AbstractC54023QmQ.A03(i7);
                    iA01 = PPN.A01(jA072);
                    iA03 = iA032 + iA01;
                    i5 += iA03;
                case 55:
                    if (!A0P(obj, i7, i)) {
                    }
                    iA012 = AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j));
                    iA032 = AbstractC54023QmQ.A03(i7);
                    if (iA012 < 0) {
                    }
                    iA03 = iA032 + iA01;
                    i5 += iA03;
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0P(obj, i7, i)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 8;
                        i5 += iA03;
                    }
                case 57:
                    zA0Q = A0P(obj, i7, i);
                    if (!zA0Q) {
                    }
                    break;
                case 58:
                    zA0Q2 = A0P(obj, i7, i);
                    if (!zA0Q2) {
                    }
                    break;
                case 59:
                    if (A0P(obj, i7, i)) {
                        object = unsafe.getObject(obj, j);
                        if (object instanceof RKR) {
                        }
                        i5 += iA03;
                    }
                    break;
                case 60:
                    if (A0P(obj, i7, i)) {
                        Object object3 = unsafe.getObject(obj, j);
                        InterfaceC55997Rtz interfaceC55997RtzA0C5 = A0C(i);
                        QZC qzc8 = QVL.A01;
                        int iA035 = AbstractC54023QmQ.A03(i7);
                        int iA0D3 = ((AbstractC54628REk) ((InterfaceC56191Rxp) object3)).A0D(interfaceC55997RtzA0C5);
                        iA03 = iA035 + PPN.A00(iA0D3) + iA0D3;
                        i5 += iA03;
                    }
                case 61:
                    if (A0P(obj, i7, i)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + AbstractC54023QmQ.A04((RKR) unsafe.getObject(obj, j));
                        i5 += iA03;
                    }
                case 62:
                    if (A0P(obj, i7, i)) {
                        int iA013 = AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j));
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A00(iA013);
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (!A0P(obj, i7, i)) {
                    }
                    iA012 = AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j));
                    iA032 = AbstractC54023QmQ.A03(i7);
                    if (iA012 < 0) {
                    }
                    iA03 = iA032 + iA01;
                    i5 += iA03;
                    break;
                case 64:
                    if (A0P(obj, i7, i)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 4;
                        i5 += iA03;
                    }
                case 65:
                    if (A0P(obj, i7, i)) {
                        iA03 = AbstractC54023QmQ.A03(i7) + 8;
                        i5 += iA03;
                    }
                case 66:
                    if (A0P(obj, i7, i)) {
                        int iA014 = AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j));
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A00((iA014 >> 31) ^ (iA014 << 1));
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 67:
                    if (A0P(obj, i7, i)) {
                        long jA073 = AnonymousClass001.A07(AbstractC53787QbF.A00(obj, j));
                        iA032 = AbstractC54023QmQ.A03(i7);
                        iA01 = PPN.A01((jA073 >> 63) ^ (jA073 << 1));
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                case 68:
                    if (A0P(obj, i7, i)) {
                        InterfaceC56191Rxp interfaceC56191Rxp2 = (InterfaceC56191Rxp) unsafe.getObject(obj, j);
                        InterfaceC55997Rtz interfaceC55997RtzA0C6 = A0C(i);
                        iA032 = AbstractC54023QmQ.A03(i7) * 2;
                        iA01 = ((AbstractC54628REk) interfaceC56191Rxp2).A0D(interfaceC55997RtzA0C6);
                        iA03 = iA032 + iA01;
                        i5 += iA03;
                    }
                default:
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    @Override // p000X.InterfaceC55997Rtz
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
                    dA02 = C54078Qo3.A01.A02(message, jA0H);
                    jA06 = Double.doubleToLongBits(dA02);
                    Charset charset = AbstractC53353QDj.A04;
                    iA05 = C18O.A00(jA06);
                    iHashCode = i + iA05;
                    break;
                case 1:
                    i = iHashCode * 53;
                    fA03 = C54078Qo3.A01.A03(message, jA0H);
                    iA05 = Float.floatToIntBits(fA03);
                    iHashCode = i + iA05;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i = iHashCode * 53;
                    jA06 = C54078Qo3.A01.A06(message, jA0H);
                    Charset charset2 = AbstractC53353QDj.A04;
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
                    iA05 = C54078Qo3.A01.A05(message, jA0H);
                    iHashCode = i + iA05;
                    break;
                case 7:
                    i = iHashCode * 53;
                    zA0J = C54078Qo3.A01.A0J(message, jA0H);
                    Charset charset3 = AbstractC53353QDj.A04;
                    iA05 = 1237;
                    if (zA0J) {
                        iA05 = 1231;
                    }
                    iHashCode = i + iA05;
                    break;
                case 8:
                    i = iHashCode * 53;
                    iA05 = ((String) AbstractC53787QbF.A00(message, jA0H)).hashCode();
                    iHashCode = i + iA05;
                    break;
                case 9:
                case 17:
                    Object objA00 = AbstractC53787QbF.A00(message, jA0H);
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
                    iA05 = AbstractC53787QbF.A00(message, jA0H).hashCode();
                    iHashCode = i + iA05;
                    break;
                case 51:
                    if (A0P(message, i4, i2)) {
                        i = iHashCode * 53;
                        dA02 = AbstractC50863Ofy.A01(AbstractC53787QbF.A00(message, jA0H));
                        jA06 = Double.doubleToLongBits(dA02);
                        Charset charset22 = AbstractC53353QDj.A04;
                        iA05 = C18O.A00(jA06);
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A0P(message, i4, i2)) {
                        i = iHashCode * 53;
                        fA03 = C18N.A00(AbstractC53787QbF.A00(message, jA0H));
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
                    if (A0P(message, i4, i2)) {
                        i = iHashCode * 53;
                        jA06 = AnonymousClass001.A07(AbstractC53787QbF.A00(message, jA0H));
                        Charset charset222 = AbstractC53353QDj.A04;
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
                    if (A0P(message, i4, i2)) {
                        i = iHashCode * 53;
                        iA05 = AnonymousClass001.A01(AbstractC53787QbF.A00(message, jA0H));
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A0P(message, i4, i2)) {
                        i = iHashCode * 53;
                        zA0J = AnonymousClass001.A1U(AbstractC53787QbF.A00(message, jA0H));
                        Charset charset32 = AbstractC53353QDj.A04;
                        iA05 = 1237;
                        if (zA0J) {
                        }
                        iHashCode = i + iA05;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!A0P(message, i4, i2)) {
                        break;
                    }
                    i = iHashCode * 53;
                    iA05 = ((String) AbstractC53787QbF.A00(message, jA0H)).hashCode();
                    iHashCode = i + iA05;
                    break;
                case 60:
                case 61:
                case 68:
                    if (!A0P(message, i4, i2)) {
                        break;
                    }
                    i = iHashCode * 53;
                    iA05 = AbstractC53787QbF.A00(message, jA0H).hashCode();
                    iHashCode = i + iA05;
                    break;
            }
        }
        return C18N.A07(((PPK) message).unknownFields, iHashCode * 53);
    }

    @Override // p000X.InterfaceC55997Rtz
    public final boolean BYN(Object message) {
        boolean zA0Q;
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
            if ((268435456 & i6) == 0 || A0Q(message, i4, i8, i2, i9)) {
                int iA04 = AbstractC50863Ofy.A04(i6);
                if (iA04 == 9 || iA04 == 17) {
                    zA0Q = A0Q(message, i4, i8, i2, i9);
                } else {
                    if (iA04 != 27) {
                        if (iA04 == 60 || iA04 == 68) {
                            zA0Q = A0P(message, i5, i4);
                        } else {
                            if (iA04 != 49) {
                                if (iA04 == 50 && !((OLA) AbstractC53787QbF.A00(message, i6 & 1048575)).isEmpty()) {
                                    throw AnonymousClass001.A0R("getMetadata");
                                }
                            }
                            i3++;
                            i = i8;
                        }
                    }
                    List list = (List) AbstractC53787QbF.A00(message, i6 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC55997Rtz interfaceC55997RtzA0C = A0C(i4);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (interfaceC55997RtzA0C.BYN(list.get(i10))) {
                            }
                        }
                    }
                    i3++;
                    i = i8;
                }
                if (zA0Q && !A0C(i4).BYN(AbstractC53787QbF.A00(message, i6 & 1048575))) {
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
    @Override // p000X.InterfaceC55997Rtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bi4(Object message) {
        boolean zA0N;
        Object objUnmodifiableList;
        if (A0O(message)) {
            if (message instanceof PPK) {
                PPK ppk = (PPK) message;
                ppk.memoizedSerializedSize = Integer.MAX_VALUE | (ppk.memoizedSerializedSize & Integer.MIN_VALUE);
                ppk.memoizedHashCode = 0;
                ppk.memoizedSerializedSize = Integer.MAX_VALUE;
            }
            int length = this.A0B.length;
            for (int i = 0; i < length; i += 3) {
                int[] iArr = this.A0B;
                int i2 = iArr[i + 1];
                long jA0H = AbstractC50863Ofy.A0H(i2);
                int iA04 = AbstractC50863Ofy.A04(i2);
                if (iA04 == 9) {
                    zA0N = A0N(i, message);
                    if (zA0N) {
                        A0C(i).Bi4(A0E.getObject(message, jA0H));
                    }
                } else if (iA04 == 60 || iA04 == 68) {
                    zA0N = A0P(message, iArr[i], i);
                    if (zA0N) {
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
                            boolean z = this.A05 instanceof C51971PQg;
                            Object objA00 = AbstractC53787QbF.A00(message, jA0H);
                            if (!z) {
                                List list = (List) objA00;
                                if (list instanceof InterfaceC56203Ry4) {
                                    objUnmodifiableList = ((InterfaceC56203Ry4) list).BLv();
                                } else if (ECK.A1b(C51972PQh.A00, list)) {
                                    break;
                                } else {
                                    objUnmodifiableList = Collections.unmodifiableList(list);
                                }
                                C54078Qo3.A05(message, jA0H, objUnmodifiableList);
                                break;
                            } else {
                                AbstractC55217Rch abstractC55217Rch = (AbstractC55217Rch) ((Ry8) objA00);
                                if (abstractC55217Rch.A00) {
                                    abstractC55217Rch.A00 = false;
                                    break;
                                } else {
                                    continue;
                                }
                            }
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            Unsafe unsafe = A0E;
                            Object object = unsafe.getObject(message, jA0H);
                            if (object != null) {
                                ((OLA) object).isMutable = false;
                                unsafe.putObject(message, jA0H, object);
                                break;
                            } else {
                                continue;
                            }
                    }
                    if (zA0N) {
                    }
                }
            }
            C53934QjE c53934QjE = ((PPK) message).unknownFields;
            if (c53934QjE.A02) {
                c53934QjE.A02 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    @Override // p000X.InterfaceC55997Rtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bjz(Object message, Object other) {
        long jA0H;
        Unsafe unsafe;
        Object object;
        InterfaceC55997Rtz interfaceC55997RtzA0C;
        Object object2;
        A0L(message);
        if (other == null) {
            throw new NullPointerException();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.A0B;
            if (i >= iArr.length) {
                QVL.A00(message, other);
                return;
            }
            int i2 = i + 1;
            int i3 = iArr[i2];
            long jA0H2 = AbstractC50863Ofy.A0H(i3);
            int i4 = iArr[i];
            switch (AbstractC50863Ofy.A04(i3)) {
                case 0:
                    if (A0N(i, other)) {
                        AbstractC53787QbF abstractC53787QbF = C54078Qo3.A01;
                        abstractC53787QbF.A0A(message, jA0H2, abstractC53787QbF.A02(other, jA0H2));
                        A0M(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 1:
                    if (A0N(i, other)) {
                        AbstractC53787QbF abstractC53787QbF2 = C54078Qo3.A01;
                        abstractC53787QbF2.A0B(message, jA0H2, abstractC53787QbF2.A03(other, jA0H2));
                        A0M(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0N(i, other)) {
                        AbstractC53787QbF abstractC53787QbF3 = C54078Qo3.A01;
                        abstractC53787QbF3.A0D(message, jA0H2, abstractC53787QbF3.A06(other, jA0H2));
                        A0M(message, i);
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
                    if (A0N(i, other)) {
                        C54078Qo3.A04(message, jA0H2, C54078Qo3.A01.A05(other, jA0H2));
                        A0M(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 7:
                    if (A0N(i, other)) {
                        AbstractC53787QbF abstractC53787QbF4 = C54078Qo3.A01;
                        abstractC53787QbF4.A0F(message, jA0H2, abstractC53787QbF4.A0J(other, jA0H2));
                        A0M(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 8:
                case 10:
                    if (A0N(i, other)) {
                        C54078Qo3.A05(message, jA0H2, AbstractC53787QbF.A00(other, jA0H2));
                        A0M(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 9:
                case 17:
                    if (A0N(i, other)) {
                        jA0H = AbstractC50863Ofy.A0H(this.A0B[i2]);
                        unsafe = A0E;
                        object = unsafe.getObject(other, jA0H);
                        if (object == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Source subfield ");
                            sbA0k.append(this.A0B[i]);
                            throw C18P.A0d(other, " is present but null: ", sbA0k);
                        }
                        interfaceC55997RtzA0C = A0C(i);
                        if (!A0N(i, message)) {
                            if (A0O(object)) {
                                Object objBlJ = interfaceC55997RtzA0C.BlJ();
                                interfaceC55997RtzA0C.Bjz(objBlJ, object);
                                unsafe.putObject(message, jA0H, objBlJ);
                            } else {
                                unsafe.putObject(message, jA0H, object);
                            }
                            A0M(message, i);
                            i += 3;
                        }
                        object2 = unsafe.getObject(message, jA0H);
                        if (!A0O(object2)) {
                            Object objBlJ2 = interfaceC55997RtzA0C.BlJ();
                            interfaceC55997RtzA0C.Bjz(objBlJ2, object2);
                            unsafe.putObject(message, jA0H, objBlJ2);
                            object2 = objBlJ2;
                        }
                        interfaceC55997RtzA0C.Bjz(object2, object);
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
                    if (this.A05 instanceof C51971PQg) {
                        AbstractC53787QbF abstractC53787QbF5 = C54078Qo3.A01;
                        Ry8 ry8Bkn = (Ry8) abstractC53787QbF5.A07(message, jA0H2);
                        List list = (List) abstractC53787QbF5.A07(other, jA0H2);
                        int size = ry8Bkn.size();
                        int size2 = list.size();
                        if (size > 0) {
                            if (size2 > 0) {
                                if (!((AbstractC55217Rch) ry8Bkn).A00) {
                                    ry8Bkn = ry8Bkn.Bkn(size2 + size);
                                }
                                ry8Bkn.addAll(list);
                            }
                            list = ry8Bkn;
                        }
                        C54078Qo3.A05(message, jA0H2, list);
                    } else {
                        List list2 = (List) AbstractC53787QbF.A00(other, jA0H2);
                        List listA00 = C51972PQh.A00(message, list2.size(), jA0H2);
                        int size3 = listA00.size();
                        int size4 = list2.size();
                        if (size3 > 0) {
                            if (size4 > 0) {
                                listA00.addAll(list2);
                            }
                            list2 = listA00;
                        }
                        C54078Qo3.A05(message, jA0H2, list2);
                    }
                    i += 3;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    QZC qzc = QVL.A01;
                    AbstractC53787QbF abstractC53787QbF6 = C54078Qo3.A01;
                    C54078Qo3.A05(message, jA0H2, C53616QTb.A00(abstractC53787QbF6.A07(message, jA0H2), abstractC53787QbF6.A07(other, jA0H2)));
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
                    if (A0P(other, i4, i)) {
                        C54078Qo3.A05(message, jA0H2, AbstractC53787QbF.A00(other, jA0H2));
                        C54078Qo3.A04(message, AbstractC50864Ofz.A0Q(this.A0B, i), i4);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 60:
                case 68:
                    if (A0P(other, i4, i)) {
                        jA0H = AbstractC50863Ofy.A0H(this.A0B[i2]);
                        unsafe = A0E;
                        object = unsafe.getObject(other, jA0H);
                        if (object == null) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Source subfield ");
                            sbA0k2.append(this.A0B[i]);
                            throw C18P.A0d(other, " is present but null: ", sbA0k2);
                        }
                        interfaceC55997RtzA0C = A0C(i);
                        if (!A0P(message, i4, i)) {
                            if (A0O(object)) {
                                Object objBlJ3 = interfaceC55997RtzA0C.BlJ();
                                interfaceC55997RtzA0C.Bjz(objBlJ3, object);
                                unsafe.putObject(message, jA0H, objBlJ3);
                            } else {
                                unsafe.putObject(message, jA0H, object);
                            }
                            C54078Qo3.A04(message, AbstractC50864Ofz.A0Q(this.A0B, i), i4);
                            i += 3;
                        }
                        object2 = unsafe.getObject(message, jA0H);
                        if (!A0O(object2)) {
                        }
                        interfaceC55997RtzA0C.Bjz(object2, object);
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

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0280, code lost:
    
        throw p000X.Pd2.A00();
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x004d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x002e A[SYNTHETIC] */
    @Override // p000X.InterfaceC55997Rtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bk0(C54019QmG message, C53853QhN reader, Object extensionRegistry) {
        int i;
        int iA00;
        InterfaceC56191Rxp interfaceC56191Rxp;
        int iA0L;
        OLA olaA01;
        if (reader == null) {
            throw new NullPointerException();
        }
        A0L(extensionRegistry);
        QZC qzc = this.A09;
        C53934QjE c53934QjEA00 = null;
        while (true) {
            try {
                int iA0L2 = message.A01;
                if (iA0L2 != 0) {
                    message.A02 = iA0L2;
                    message.A01 = 0;
                } else {
                    iA0L2 = message.A03.A0L();
                    message.A02 = iA0L2;
                    if (iA0L2 != 0) {
                    }
                    i = Integer.MAX_VALUE;
                    iA00 = A00(i);
                    if (iA00 < 0) {
                        int i2 = this.A0B[iA00 + 1];
                        switch (AbstractC50863Ofy.A04(i2)) {
                            case 0:
                                long jA0H = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 1);
                                C54078Qo3.A01.A0A(extensionRegistry, jA0H, message.A03.A0D());
                                A0M(extensionRegistry, iA00);
                            case 1:
                                long jA0H2 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 5);
                                C54078Qo3.A01.A0B(extensionRegistry, jA0H2, message.A03.A0E());
                                A0M(extensionRegistry, iA00);
                            case 2:
                                C54078Qo3.A01.A0D(extensionRegistry, A0A(message, i2), message.A03.A0P());
                                A0M(extensionRegistry, iA00);
                            case 3:
                                C54078Qo3.A01.A0D(extensionRegistry, A0A(message, i2), message.A03.A0S());
                                A0M(extensionRegistry, iA00);
                            case 4:
                                C54078Qo3.A04(extensionRegistry, A0A(message, i2), message.A03.A0I());
                                A0M(extensionRegistry, iA00);
                            case 5:
                                long jA0H3 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 1);
                                C54078Qo3.A01.A0D(extensionRegistry, jA0H3, message.A03.A0O());
                                A0M(extensionRegistry, iA00);
                            case 6:
                                long jA0H4 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 5);
                                C54078Qo3.A04(extensionRegistry, jA0H4, message.A03.A0H());
                                A0M(extensionRegistry, iA00);
                            case 7:
                                C54078Qo3.A01.A0F(extensionRegistry, A0A(message, i2), message.A03.A0Y());
                                A0M(extensionRegistry, iA00);
                            case 8:
                                A0I(message, extensionRegistry, i2);
                                A0M(extensionRegistry, iA00);
                            case 9:
                                InterfaceC56191Rxp interfaceC56191Rxp2 = (InterfaceC56191Rxp) A0E(extensionRegistry, iA00);
                                InterfaceC55997Rtz interfaceC55997RtzA0C = A0C(iA00);
                                C54019QmG.A02(message, 2);
                                C54019QmG.A04(message, reader, interfaceC55997RtzA0C, interfaceC56191Rxp2);
                                A0E.putObject(extensionRegistry, AbstractC50864Ofz.A0P(this.A0B, iA00), interfaceC56191Rxp2);
                                A0M(extensionRegistry, iA00);
                            case 10:
                                long jA0H5 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 2);
                                C54078Qo3.A05(extensionRegistry, jA0H5, message.A03.A0T());
                                A0M(extensionRegistry, iA00);
                            case 11:
                                C54078Qo3.A04(extensionRegistry, A0A(message, i2), message.A03.A0M());
                                A0M(extensionRegistry, iA00);
                            case 12:
                                C54019QmG.A02(message, 0);
                                C54078Qo3.A04(extensionRegistry, AbstractC50863Ofy.A0H(i2), message.A03.A0G());
                                A0M(extensionRegistry, iA00);
                            case 13:
                                long jA0H6 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 5);
                                C54078Qo3.A04(extensionRegistry, jA0H6, message.A03.A0J());
                                A0M(extensionRegistry, iA00);
                            case 14:
                                long jA0H7 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 1);
                                C54078Qo3.A01.A0D(extensionRegistry, jA0H7, message.A03.A0Q());
                                A0M(extensionRegistry, iA00);
                            case 15:
                                C54078Qo3.A04(extensionRegistry, A0A(message, i2), message.A03.A0K());
                                A0M(extensionRegistry, iA00);
                            case 16:
                                C54078Qo3.A01.A0D(extensionRegistry, A0A(message, i2), message.A03.A0R());
                                A0M(extensionRegistry, iA00);
                            case 17:
                                InterfaceC56191Rxp interfaceC56191Rxp3 = (InterfaceC56191Rxp) A0E(extensionRegistry, iA00);
                                InterfaceC55997Rtz interfaceC55997RtzA0C2 = A0C(iA00);
                                C54019QmG.A02(message, 3);
                                C54019QmG.A03(message, reader, interfaceC55997RtzA0C2, interfaceC56191Rxp3);
                                A0E.putObject(extensionRegistry, AbstractC50864Ofz.A0P(this.A0B, iA00), interfaceC56191Rxp3);
                                A0M(extensionRegistry, iA00);
                            case 18:
                                message.A06(A0G(this, extensionRegistry, i2));
                            case 19:
                                message.A0A(A0G(this, extensionRegistry, i2));
                            case 20:
                                message.A0C(A0G(this, extensionRegistry, i2));
                            case 21:
                                message.A0I(A0G(this, extensionRegistry, i2));
                            case 22:
                                message.A0B(A0G(this, extensionRegistry, i2));
                            case 23:
                                message.A09(A0G(this, extensionRegistry, i2));
                            case 24:
                                message.A08(A0G(this, extensionRegistry, i2));
                            case 25:
                                message.A05(A0G(this, extensionRegistry, i2));
                            case 26:
                                boolean zA1N = AnonymousClass001.A1N(536870912 & i2);
                                List listA0G = A0G(this, extensionRegistry, i2);
                                int i3 = message.A02 & 7;
                                if (!zA1N) {
                                    if (i3 != 2) {
                                        break;
                                    } else if (listA0G instanceof InterfaceC56203Ry4) {
                                        InterfaceC56203Ry4 interfaceC56203Ry4 = (InterfaceC56203Ry4) listA0G;
                                        do {
                                            C54019QmG.A02(message, 2);
                                            interfaceC56203Ry4.A4x(message.A03.A0T());
                                            QSU qsu = message.A03;
                                            if (!qsu.A0X()) {
                                                iA0L = qsu.A0L();
                                            }
                                        } while (iA0L == message.A02);
                                        message.A01 = iA0L;
                                    } else {
                                        do {
                                            C54019QmG.A02(message, 2);
                                            listA0G.add(message.A03.A0U());
                                            QSU qsu2 = message.A03;
                                            if (!qsu2.A0X()) {
                                                iA0L = qsu2.A0L();
                                            }
                                        } while (iA0L == message.A02);
                                        message.A01 = iA0L;
                                    }
                                } else if (i3 != 2) {
                                    break;
                                } else {
                                    do {
                                        C54019QmG.A02(message, 2);
                                        listA0G.add(message.A03.A0V());
                                        QSU qsu3 = message.A03;
                                        if (!qsu3.A0X()) {
                                            iA0L = qsu3.A0L();
                                        }
                                    } while (iA0L == message.A02);
                                    message.A01 = iA0L;
                                }
                                break;
                            case 27:
                                InterfaceC55997Rtz interfaceC55997RtzA0C3 = A0C(iA00);
                                List listA01 = this.A05.A01(extensionRegistry, AbstractC50863Ofy.A0H(i2));
                                int i4 = message.A02;
                                if ((i4 & 7) != 2) {
                                    throw Pd2.A00();
                                }
                                do {
                                    Object objBlJ = interfaceC55997RtzA0C3.BlJ();
                                    C54019QmG.A04(message, reader, interfaceC55997RtzA0C3, objBlJ);
                                    interfaceC55997RtzA0C3.Bi4(objBlJ);
                                    listA01.add(objBlJ);
                                    QSU qsu4 = message.A03;
                                    if (qsu4.A0X() || message.A01 != 0) {
                                        break;
                                    } else {
                                        iA0L = qsu4.A0L();
                                    }
                                } while (iA0L == i4);
                                message.A01 = iA0L;
                                break;
                            case 28:
                                List listA0G2 = A0G(this, extensionRegistry, i2);
                                if ((message.A02 & 7) != 2) {
                                    throw Pd2.A00();
                                }
                                do {
                                    C54019QmG.A02(message, 2);
                                    listA0G2.add(message.A03.A0T());
                                    QSU qsu5 = message.A03;
                                    if (!qsu5.A0X()) {
                                        iA0L = qsu5.A0L();
                                    }
                                } while (iA0L == message.A02);
                                message.A01 = iA0L;
                                break;
                            case 29:
                                message.A0H(A0G(this, extensionRegistry, i2));
                            case 30:
                                message.A07(A0G(this, extensionRegistry, i2));
                                QZC qzc2 = QVL.A01;
                            case 31:
                                message.A0D(A0G(this, extensionRegistry, i2));
                            case 32:
                                message.A0E(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                message.A0F(A0G(this, extensionRegistry, i2));
                            case 34:
                                message.A0G(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                message.A06(A0G(this, extensionRegistry, i2));
                            case 36:
                                message.A0A(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                message.A0C(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                message.A0I(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                message.A0B(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                message.A09(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                message.A08(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                message.A05(A0G(this, extensionRegistry, i2));
                            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                message.A0H(A0G(this, extensionRegistry, i2));
                            case 44:
                                message.A07(A0G(this, extensionRegistry, i2));
                                QZC qzc22 = QVL.A01;
                            case 45:
                                message.A0D(A0G(this, extensionRegistry, i2));
                            case 46:
                                message.A0E(A0G(this, extensionRegistry, i2));
                            case 47:
                                message.A0F(A0G(this, extensionRegistry, i2));
                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                message.A0G(A0G(this, extensionRegistry, i2));
                            case 49:
                                long jA0H8 = AbstractC50863Ofy.A0H(i2);
                                InterfaceC55997Rtz interfaceC55997RtzA0C4 = A0C(iA00);
                                List listA012 = this.A05.A01(extensionRegistry, jA0H8);
                                int i5 = message.A02;
                                if ((i5 & 7) != 3) {
                                    throw Pd2.A00();
                                }
                                do {
                                    Object objBlJ2 = interfaceC55997RtzA0C4.BlJ();
                                    C54019QmG.A03(message, reader, interfaceC55997RtzA0C4, objBlJ2);
                                    interfaceC55997RtzA0C4.Bi4(objBlJ2);
                                    listA012.add(objBlJ2);
                                    QSU qsu6 = message.A03;
                                    if (qsu6.A0X() || message.A01 != 0) {
                                        break;
                                    } else {
                                        iA0L = qsu6.A0L();
                                    }
                                } while (iA0L == i5);
                                message.A01 = iA0L;
                                break;
                            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                long jA0H9 = AbstractC50863Ofy.A0H(i2);
                                Object objA00 = AbstractC53787QbF.A00(extensionRegistry, jA0H9);
                                if (objA00 != null) {
                                    if (!((OLA) objA00).isMutable) {
                                        olaA01 = OLA.A00.A01();
                                        C53616QTb.A00(olaA01, objA00);
                                    }
                                    throw AnonymousClass001.A0R("getMetadata");
                                }
                                olaA01 = OLA.A00.A01();
                                C54078Qo3.A05(extensionRegistry, jA0H9, olaA01);
                                throw AnonymousClass001.A0R("getMetadata");
                            case 51:
                                long jA0H10 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 1);
                                C54078Qo3.A05(extensionRegistry, jA0H10, Double.valueOf(message.A03.A0D()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 52:
                                long jA0H11 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 5);
                                C54078Qo3.A05(extensionRegistry, jA0H11, Float.valueOf(message.A03.A0E()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 53:
                                C54078Qo3.A05(extensionRegistry, A0A(message, i2), Long.valueOf(message.A03.A0P()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 54:
                                C54078Qo3.A05(extensionRegistry, A0A(message, i2), Long.valueOf(message.A03.A0S()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 55:
                                C54078Qo3.A05(extensionRegistry, A0A(message, i2), Integer.valueOf(message.A03.A0I()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                long jA0H12 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 1);
                                C54078Qo3.A05(extensionRegistry, jA0H12, Long.valueOf(message.A03.A0O()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 57:
                                long jA0H13 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 5);
                                C54078Qo3.A05(extensionRegistry, jA0H13, Integer.valueOf(message.A03.A0H()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 58:
                                C54078Qo3.A05(extensionRegistry, A0A(message, i2), Boolean.valueOf(message.A03.A0Y()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 59:
                                A0I(message, extensionRegistry, i2);
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 60:
                                interfaceC56191Rxp = (InterfaceC56191Rxp) A0D(i, iA00, extensionRegistry);
                                InterfaceC55997Rtz interfaceC55997RtzA0C5 = A0C(iA00);
                                C54019QmG.A02(message, 2);
                                C54019QmG.A04(message, reader, interfaceC55997RtzA0C5, interfaceC56191Rxp);
                                A0H(i, iA00, extensionRegistry, interfaceC56191Rxp);
                            case 61:
                                long jA0H14 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 2);
                                C54078Qo3.A05(extensionRegistry, jA0H14, message.A03.A0T());
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 62:
                                C54078Qo3.A05(extensionRegistry, A0A(message, i2), Integer.valueOf(message.A03.A0M()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                C54019QmG.A02(message, 0);
                                C54078Qo3.A05(extensionRegistry, AbstractC50863Ofy.A0H(i2), Integer.valueOf(message.A03.A0G()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 64:
                                long jA0H15 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 5);
                                C54078Qo3.A05(extensionRegistry, jA0H15, Integer.valueOf(message.A03.A0J()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 65:
                                long jA0H16 = AbstractC50863Ofy.A0H(i2);
                                C54019QmG.A02(message, 1);
                                C54078Qo3.A05(extensionRegistry, jA0H16, Long.valueOf(message.A03.A0Q()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 66:
                                C54078Qo3.A05(extensionRegistry, A0A(message, i2), Integer.valueOf(message.A03.A0K()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 67:
                                C54078Qo3.A05(extensionRegistry, A0A(message, i2), Long.valueOf(message.A03.A0R()));
                                C54078Qo3.A04(extensionRegistry, AbstractC50864Ofz.A0Q(this.A0B, iA00), i);
                            case 68:
                                interfaceC56191Rxp = (InterfaceC56191Rxp) A0D(i, iA00, extensionRegistry);
                                InterfaceC55997Rtz interfaceC55997RtzA0C6 = A0C(iA00);
                                C54019QmG.A02(message, 3);
                                C54019QmG.A03(message, reader, interfaceC55997RtzA0C6, interfaceC56191Rxp);
                                A0H(i, iA00, extensionRegistry, interfaceC56191Rxp);
                            default:
                                if (c53934QjEA00 == null) {
                                    try {
                                        c53934QjEA00 = qzc.A00(extensionRegistry);
                                    } catch (C51970PQf unused) {
                                        if (c53934QjEA00 == null) {
                                            c53934QjEA00 = qzc.A00(extensionRegistry);
                                        }
                                        if (!qzc.A01(message, c53934QjEA00)) {
                                            for (int i6 = this.A00; i6 < this.A03; i6++) {
                                                A0K(this, extensionRegistry, i6);
                                            }
                                            break;
                                        }
                                    }
                                }
                                if (!qzc.A01(message, c53934QjEA00)) {
                                    for (int i7 = this.A00; i7 < this.A03; i7++) {
                                        A0K(this, extensionRegistry, i7);
                                    }
                                    break;
                                }
                        }
                    } else if (i == Integer.MAX_VALUE) {
                        for (int i8 = this.A00; i8 < this.A03; i8++) {
                            A0K(this, extensionRegistry, i8);
                        }
                    } else {
                        if (c53934QjEA00 == null) {
                            c53934QjEA00 = qzc.A00(extensionRegistry);
                        }
                        if (!qzc.A01(message, c53934QjEA00)) {
                            for (int i9 = this.A00; i9 < this.A03; i9++) {
                                A0K(this, extensionRegistry, i9);
                            }
                        }
                    }
                }
                i = iA0L2 >>> 3;
                if (iA0L2 == message.A00) {
                    i = Integer.MAX_VALUE;
                }
                iA00 = A00(i);
                if (iA00 < 0) {
                }
            } catch (Throwable th) {
                for (int i10 = this.A00; i10 < this.A03; i10++) {
                    A0K(this, extensionRegistry, i10);
                }
                if (c53934QjEA00 != null) {
                    ((PPK) extensionRegistry).unknownFields = c53934QjEA00;
                }
                throw th;
            }
        }
        if (c53934QjEA00 != null) {
            ((PPK) extensionRegistry).unknownFields = c53934QjEA00;
        }
    }

    @Override // p000X.InterfaceC55997Rtz
    public void Bk1(C53487QJq message, Object data, byte[] position, int limit, int registers) throws Pd2 {
        A0R(message, data, position, limit, registers, 0);
    }

    @Override // p000X.InterfaceC55997Rtz
    public Object BlJ() {
        return ((PPK) this.A07).A0G(C0RG.A0N);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0167  */
    @Override // p000X.InterfaceC55997Rtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DMb(C52744Pse c52744Pse, Object obj) throws C52144Pcu {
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
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A07(c52744Pse.A00, i6, Double.doubleToRawLongBits(C54078Qo3.A01.A02(obj, j)));
                    }
                case 1:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A06(c52744Pse.A00, i6, Float.floatToRawIntBits(C54078Qo3.A01.A03(obj, j)));
                    }
                case 2:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A08(c52744Pse.A00, i6, unsafe.getLong(obj, j));
                    }
                case 3:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A08(c52744Pse.A00, i6, unsafe.getLong(obj, j));
                    }
                case 4:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        c52744Pse.A00.A06(i6, unsafe.getInt(obj, j));
                    }
                case 5:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A07(c52744Pse.A00, i6, unsafe.getLong(obj, j));
                    }
                case 6:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A06(c52744Pse.A00, i6, unsafe.getInt(obj, j));
                    }
                case 7:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        boolean zA0J = C54078Qo3.A01.A0J(obj, j);
                        PPN ppn = c52744Pse.A00;
                        ppn.A05(i6 << 3);
                        ppn.A03(zA0J ? (byte) 1 : (byte) 0);
                    }
                case 8:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            c52744Pse.A00.A07(i6, (String) object);
                        } else {
                            c52744Pse.A00.A0A((RKR) object, i6);
                        }
                    }
                case 9:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        c52744Pse.A00(A0C(i4), unsafe.getObject(obj, j), i6);
                    }
                case 10:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        c52744Pse.A00.A0A((RKR) unsafe.getObject(obj, j), i6);
                    }
                case 11:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        int i9 = unsafe.getInt(obj, j);
                        PPN ppn2 = c52744Pse.A00;
                        ppn2.A05(i6 << 3);
                        ppn2.A05(i9);
                    }
                case 12:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        c52744Pse.A00.A06(i6, unsafe.getInt(obj, j));
                    }
                case 13:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A06(c52744Pse.A00, i6, unsafe.getInt(obj, j));
                    }
                case 14:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A07(c52744Pse.A00, i6, unsafe.getLong(obj, j));
                    }
                case 15:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        PPN ppn3 = c52744Pse.A00;
                        ppn3.A05(i6 << 3);
                        ppn3.A05((i10 >> 31) ^ (i10 << 1));
                    }
                case 16:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        AbstractC54023QmQ.A08(c52744Pse.A00, i6, AbstractC50864Ofz.A0L(unsafe.getLong(obj, j)));
                    }
                case 17:
                    if (A0Q(obj, i4, i2, i3, i)) {
                        A0J(c52744Pse, A0C(i4), unsafe.getObject(obj, j), i6);
                    }
                case 18:
                    z = false;
                    int i11 = this.A0B[i4];
                    list = (List) unsafe.getObject(obj, j);
                    QZC qzc = QVL.A01;
                    if (list == null && !list.isEmpty()) {
                        int i12 = 0;
                        if (z) {
                            PPN ppn4 = c52744Pse.A00;
                            AbstractC54023QmQ.A05(ppn4, i11);
                            int i13 = 0;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                list.get(i14);
                                i13 += 8;
                            }
                            ppn4.A05(i13);
                            while (i12 < list.size()) {
                                ppn4.A08(AbstractC50865Og0.A0I(list, i12));
                                i12++;
                            }
                        } else {
                            while (i12 < list.size()) {
                                AbstractC54023QmQ.A07(c52744Pse.A00, i11, AbstractC50865Og0.A0I(list, i12));
                                i12++;
                            }
                        }
                    }
                    break;
                case 19:
                    z2 = false;
                    int i15 = this.A0B[i4];
                    list2 = (List) unsafe.getObject(obj, j);
                    QZC qzc2 = QVL.A01;
                    if (list2 == null && !list2.isEmpty()) {
                        int i16 = 0;
                        if (z2) {
                            PPN ppn5 = c52744Pse.A00;
                            AbstractC54023QmQ.A05(ppn5, i15);
                            int i17 = 0;
                            for (int i18 = 0; i18 < list2.size(); i18++) {
                                list2.get(i18);
                                i17 += 4;
                            }
                            ppn5.A05(i17);
                            while (i16 < list2.size()) {
                                ppn5.A04(Float.floatToRawIntBits(AbstractC50864Ofz.A02(list2, i16)));
                                i16++;
                            }
                        } else {
                            while (i16 < list2.size()) {
                                AbstractC54023QmQ.A06(c52744Pse.A00, i15, Float.floatToRawIntBits(AbstractC50864Ofz.A02(list2, i16)));
                                i16++;
                            }
                        }
                    }
                    break;
                case 20:
                    z3 = false;
                    int i19 = this.A0B[i4];
                    list3 = (List) unsafe.getObject(obj, j);
                    QZC qzc3 = QVL.A01;
                    if (list3 == null && !list3.isEmpty()) {
                        int i20 = 0;
                        if (z3) {
                            PPN ppn6 = c52744Pse.A00;
                            AbstractC54023QmQ.A05(ppn6, i19);
                            int iA01 = 0;
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                iA01 += PPN.A01(ECI.A08(list3, i21));
                            }
                            ppn6.A05(iA01);
                            while (i20 < list3.size()) {
                                ppn6.A09(ECI.A08(list3, i20));
                                i20++;
                            }
                        } else {
                            while (i20 < list3.size()) {
                                AbstractC54023QmQ.A08(c52744Pse.A00, i19, ECI.A08(list3, i20));
                                i20++;
                            }
                        }
                    }
                    break;
                case 21:
                    z4 = false;
                    int i22 = this.A0B[i4];
                    list4 = (List) unsafe.getObject(obj, j);
                    QZC qzc4 = QVL.A01;
                    if (list4 == null && !list4.isEmpty()) {
                        int i23 = 0;
                        if (z4) {
                            PPN ppn7 = c52744Pse.A00;
                            AbstractC54023QmQ.A05(ppn7, i22);
                            int iA012 = 0;
                            for (int i24 = 0; i24 < list4.size(); i24++) {
                                iA012 += PPN.A01(ECI.A08(list4, i24));
                            }
                            ppn7.A05(iA012);
                            while (i23 < list4.size()) {
                                ppn7.A09(ECI.A08(list4, i23));
                                i23++;
                            }
                        } else {
                            while (i23 < list4.size()) {
                                AbstractC54023QmQ.A08(c52744Pse.A00, i22, ECI.A08(list4, i23));
                                i23++;
                            }
                        }
                    }
                    break;
                case 22:
                    z5 = false;
                    int i25 = this.A0B[i4];
                    list5 = (List) unsafe.getObject(obj, j);
                    QZC qzc5 = QVL.A01;
                    if (list5 == null && !list5.isEmpty()) {
                        int i26 = 0;
                        if (z5) {
                            PPN ppn8 = c52744Pse.A00;
                            AbstractC54023QmQ.A05(ppn8, i25);
                            int iA00 = 0;
                            for (int i27 = 0; i27 < list5.size(); i27++) {
                                int iA06 = AbstractC93754aD.A06(list5, i27);
                                iA00 += iA06 >= 0 ? PPN.A00(iA06) : 10;
                            }
                            ppn8.A05(iA00);
                            while (i26 < list5.size()) {
                                int iA062 = AbstractC93754aD.A06(list5, i26);
                                if (iA062 >= 0) {
                                    ppn8.A05(iA062);
                                } else {
                                    ppn8.A09(iA062);
                                }
                                i26++;
                            }
                        } else {
                            while (i26 < list5.size()) {
                                c52744Pse.A00.A06(i25, AbstractC93754aD.A06(list5, i26));
                                i26++;
                            }
                        }
                    }
                    break;
                case 23:
                    z6 = false;
                    int i28 = this.A0B[i4];
                    list6 = (List) unsafe.getObject(obj, j);
                    QZC qzc6 = QVL.A01;
                    if (list6 == null && !list6.isEmpty()) {
                        int i29 = 0;
                        if (z6) {
                            PPN ppn9 = c52744Pse.A00;
                            AbstractC54023QmQ.A05(ppn9, i28);
                            int i30 = 0;
                            for (int i31 = 0; i31 < list6.size(); i31++) {
                                list6.get(i31);
                                i30 += 8;
                            }
                            ppn9.A05(i30);
                            while (i29 < list6.size()) {
                                ppn9.A08(ECI.A08(list6, i29));
                                i29++;
                            }
                        } else {
                            while (i29 < list6.size()) {
                                AbstractC54023QmQ.A07(c52744Pse.A00, i28, ECI.A08(list6, i29));
                                i29++;
                            }
                        }
                    }
                    break;
                case 24:
                    int i32 = this.A0B[i4];
                    List list7 = (List) unsafe.getObject(obj, j);
                    QZC qzc7 = QVL.A01;
                    if (list7 != null && !list7.isEmpty()) {
                        for (int i33 = 0; i33 < list7.size(); i33++) {
                            AbstractC54023QmQ.A06(c52744Pse.A00, i32, AbstractC93754aD.A06(list7, i33));
                        }
                    }
                    break;
                case 25:
                    int i34 = this.A0B[i4];
                    List list8 = (List) unsafe.getObject(obj, j);
                    QZC qzc8 = QVL.A01;
                    if (list8 != null && !list8.isEmpty()) {
                        for (int i35 = 0; i35 < list8.size(); i35++) {
                            PPN ppn10 = c52744Pse.A00;
                            boolean zA1U = AnonymousClass001.A1U(list8.get(i35));
                            ppn10.A05(i34 << 3);
                            ppn10.A03(zA1U ? (byte) 1 : (byte) 0);
                        }
                    }
                    break;
                case 26:
                    int i36 = this.A0B[i4];
                    List list9 = (List) unsafe.getObject(obj, j);
                    QZC qzc9 = QVL.A01;
                    if (list9 != null && !list9.isEmpty()) {
                        int i37 = 0;
                        if (list9 instanceof InterfaceC56203Ry4) {
                            InterfaceC56203Ry4 interfaceC56203Ry4 = (InterfaceC56203Ry4) list9;
                            while (i37 < list9.size()) {
                                Object objB8U = interfaceC56203Ry4.B8U(i37);
                                boolean z7 = objB8U instanceof String;
                                PPN ppn11 = c52744Pse.A00;
                                if (z7) {
                                    ppn11.A07(i36, (String) objB8U);
                                } else {
                                    ppn11.A0A((RKR) objB8U, i36);
                                }
                                i37++;
                            }
                        } else {
                            while (i37 < list9.size()) {
                                c52744Pse.A00.A07(i36, C18N.A0w(list9, i37));
                                i37++;
                            }
                        }
                    }
                    break;
                case 27:
                    int i38 = this.A0B[i4];
                    List list10 = (List) unsafe.getObject(obj, j);
                    InterfaceC55997Rtz interfaceC55997RtzA0C = A0C(i4);
                    QZC qzc10 = QVL.A01;
                    if (list10 != null && !list10.isEmpty()) {
                        for (int i39 = 0; i39 < list10.size(); i39++) {
                            c52744Pse.A00(interfaceC55997RtzA0C, list10.get(i39), i38);
                        }
                    }
                    break;
                case 28:
                    int i40 = this.A0B[i4];
                    List list11 = (List) unsafe.getObject(obj, j);
                    QZC qzc11 = QVL.A01;
                    if (list11 != null && !list11.isEmpty()) {
                        for (int i41 = 0; i41 < list11.size(); i41++) {
                            c52744Pse.A00.A0A((RKR) list11.get(i41), i40);
                        }
                    }
                    break;
                case 29:
                    int i42 = this.A0B[i4];
                    List list12 = (List) unsafe.getObject(obj, j);
                    QZC qzc12 = QVL.A01;
                    if (list12 != null && !list12.isEmpty()) {
                        for (int i43 = 0; i43 < list12.size(); i43++) {
                            PPN ppn12 = c52744Pse.A00;
                            int iA063 = AbstractC93754aD.A06(list12, i43);
                            ppn12.A05(i42 << 3);
                            ppn12.A05(iA063);
                        }
                    }
                    break;
                case 30:
                    int i44 = this.A0B[i4];
                    List list13 = (List) unsafe.getObject(obj, j);
                    QZC qzc13 = QVL.A01;
                    if (list13 != null && !list13.isEmpty()) {
                        for (int i45 = 0; i45 < list13.size(); i45++) {
                            c52744Pse.A00.A06(i44, AbstractC93754aD.A06(list13, i45));
                        }
                    }
                    break;
                case 31:
                    int i46 = this.A0B[i4];
                    List list14 = (List) unsafe.getObject(obj, j);
                    QZC qzc14 = QVL.A01;
                    if (list14 != null && !list14.isEmpty()) {
                        for (int i47 = 0; i47 < list14.size(); i47++) {
                            AbstractC54023QmQ.A06(c52744Pse.A00, i46, AbstractC93754aD.A06(list14, i47));
                        }
                    }
                    break;
                case 32:
                    int i48 = this.A0B[i4];
                    List list15 = (List) unsafe.getObject(obj, j);
                    QZC qzc15 = QVL.A01;
                    if (list15 != null && !list15.isEmpty()) {
                        for (int i49 = 0; i49 < list15.size(); i49++) {
                            AbstractC54023QmQ.A07(c52744Pse.A00, i48, ECI.A08(list15, i49));
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    int i50 = this.A0B[i4];
                    List list16 = (List) unsafe.getObject(obj, j);
                    QZC qzc16 = QVL.A01;
                    if (list16 != null && !list16.isEmpty()) {
                        for (int i51 = 0; i51 < list16.size(); i51++) {
                            PPN ppn13 = c52744Pse.A00;
                            int iA0E = AbstractC50865Og0.A0E(list16, i51);
                            ppn13.A05(i50 << 3);
                            ppn13.A05(iA0E);
                        }
                    }
                    break;
                case 34:
                    int i52 = this.A0B[i4];
                    List list17 = (List) unsafe.getObject(obj, j);
                    QZC qzc17 = QVL.A01;
                    if (list17 != null && !list17.isEmpty()) {
                        for (int i53 = 0; i53 < list17.size(); i53++) {
                            AbstractC54023QmQ.A08(c52744Pse.A00, i52, AbstractC50865Og0.A0J(list17, i53));
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    z = true;
                    int i112 = this.A0B[i4];
                    list = (List) unsafe.getObject(obj, j);
                    QZC qzc18 = QVL.A01;
                    if (list == null) {
                        break;
                    }
                case 36:
                    z2 = true;
                    int i152 = this.A0B[i4];
                    list2 = (List) unsafe.getObject(obj, j);
                    QZC qzc22 = QVL.A01;
                    if (list2 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    z3 = true;
                    int i192 = this.A0B[i4];
                    list3 = (List) unsafe.getObject(obj, j);
                    QZC qzc32 = QVL.A01;
                    if (list3 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    z4 = true;
                    int i222 = this.A0B[i4];
                    list4 = (List) unsafe.getObject(obj, j);
                    QZC qzc42 = QVL.A01;
                    if (list4 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    z5 = true;
                    int i252 = this.A0B[i4];
                    list5 = (List) unsafe.getObject(obj, j);
                    QZC qzc52 = QVL.A01;
                    if (list5 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    z6 = true;
                    int i282 = this.A0B[i4];
                    list6 = (List) unsafe.getObject(obj, j);
                    QZC qzc62 = QVL.A01;
                    if (list6 == null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    int i54 = this.A0B[i4];
                    List list18 = (List) unsafe.getObject(obj, j);
                    QZC qzc19 = QVL.A01;
                    if (list18 != null && !list18.isEmpty()) {
                        PPN ppn14 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn14, i54);
                        int i55 = 0;
                        for (int i56 = 0; i56 < list18.size(); i56++) {
                            list18.get(i56);
                            i55 += 4;
                        }
                        ppn14.A05(i55);
                        for (int i57 = 0; i57 < list18.size(); i57++) {
                            ppn14.A04(AbstractC93754aD.A06(list18, i57));
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    int i58 = this.A0B[i4];
                    List list19 = (List) unsafe.getObject(obj, j);
                    QZC qzc20 = QVL.A01;
                    if (list19 != null && !list19.isEmpty()) {
                        PPN ppn15 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn15, i58);
                        int i59 = 0;
                        for (int i60 = 0; i60 < list19.size(); i60++) {
                            list19.get(i60);
                            i59++;
                        }
                        ppn15.A05(i59);
                        for (int i61 = 0; i61 < list19.size(); i61++) {
                            ppn15.A03(AnonymousClass001.A1U(list19.get(i61)) ? (byte) 1 : (byte) 0);
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    int i62 = this.A0B[i4];
                    List list20 = (List) unsafe.getObject(obj, j);
                    QZC qzc21 = QVL.A01;
                    if (list20 != null && !list20.isEmpty()) {
                        PPN ppn16 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn16, i62);
                        int iA002 = 0;
                        for (int i63 = 0; i63 < list20.size(); i63++) {
                            iA002 += PPN.A00(AbstractC93754aD.A06(list20, i63));
                        }
                        ppn16.A05(iA002);
                        for (int i64 = 0; i64 < list20.size(); i64++) {
                            ppn16.A05(AbstractC93754aD.A06(list20, i64));
                        }
                    }
                    break;
                case 44:
                    int i65 = this.A0B[i4];
                    List list21 = (List) unsafe.getObject(obj, j);
                    QZC qzc23 = QVL.A01;
                    if (list21 != null && !list21.isEmpty()) {
                        PPN ppn17 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn17, i65);
                        int iA003 = 0;
                        for (int i66 = 0; i66 < list21.size(); i66++) {
                            int iA064 = AbstractC93754aD.A06(list21, i66);
                            iA003 += iA064 >= 0 ? PPN.A00(iA064) : 10;
                        }
                        ppn17.A05(iA003);
                        for (int i67 = 0; i67 < list21.size(); i67++) {
                            int iA065 = AbstractC93754aD.A06(list21, i67);
                            if (iA065 >= 0) {
                                ppn17.A05(iA065);
                            } else {
                                ppn17.A09(iA065);
                            }
                        }
                    }
                    break;
                case 45:
                    int i68 = this.A0B[i4];
                    List list22 = (List) unsafe.getObject(obj, j);
                    QZC qzc24 = QVL.A01;
                    if (list22 != null && !list22.isEmpty()) {
                        PPN ppn18 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn18, i68);
                        int i69 = 0;
                        for (int i70 = 0; i70 < list22.size(); i70++) {
                            list22.get(i70);
                            i69 += 4;
                        }
                        ppn18.A05(i69);
                        for (int i71 = 0; i71 < list22.size(); i71++) {
                            ppn18.A04(AbstractC93754aD.A06(list22, i71));
                        }
                    }
                    break;
                case 46:
                    int i72 = this.A0B[i4];
                    List list23 = (List) unsafe.getObject(obj, j);
                    QZC qzc25 = QVL.A01;
                    if (list23 != null && !list23.isEmpty()) {
                        PPN ppn19 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn19, i72);
                        int i73 = 0;
                        for (int i74 = 0; i74 < list23.size(); i74++) {
                            list23.get(i74);
                            i73 += 8;
                        }
                        ppn19.A05(i73);
                        for (int i75 = 0; i75 < list23.size(); i75++) {
                            ppn19.A08(ECI.A08(list23, i75));
                        }
                    }
                    break;
                case 47:
                    int i76 = this.A0B[i4];
                    List list24 = (List) unsafe.getObject(obj, j);
                    QZC qzc26 = QVL.A01;
                    if (list24 != null && !list24.isEmpty()) {
                        PPN ppn20 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn20, i76);
                        int iA004 = 0;
                        for (int i77 = 0; i77 < list24.size(); i77++) {
                            iA004 += PPN.A00(AbstractC50865Og0.A0E(list24, i77));
                        }
                        ppn20.A05(iA004);
                        for (int i78 = 0; i78 < list24.size(); i78++) {
                            ppn20.A05(AbstractC50865Og0.A0E(list24, i78));
                        }
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    int i79 = this.A0B[i4];
                    List list25 = (List) unsafe.getObject(obj, j);
                    QZC qzc27 = QVL.A01;
                    if (list25 != null && !list25.isEmpty()) {
                        PPN ppn21 = c52744Pse.A00;
                        AbstractC54023QmQ.A05(ppn21, i79);
                        int iA013 = 0;
                        for (int i80 = 0; i80 < list25.size(); i80++) {
                            iA013 += PPN.A01(AbstractC50865Og0.A0J(list25, i80));
                        }
                        ppn21.A05(iA013);
                        for (int i81 = 0; i81 < list25.size(); i81++) {
                            ppn21.A09(AbstractC50865Og0.A0J(list25, i81));
                        }
                    }
                    break;
                case 49:
                    int i82 = this.A0B[i4];
                    List list26 = (List) unsafe.getObject(obj, j);
                    InterfaceC55997Rtz interfaceC55997RtzA0C2 = A0C(i4);
                    QZC qzc28 = QVL.A01;
                    if (list26 != null && !list26.isEmpty()) {
                        for (int i83 = 0; i83 < list26.size(); i83++) {
                            A0J(c52744Pse, interfaceC55997RtzA0C2, list26.get(i83), i82);
                        }
                    }
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        throw AnonymousClass001.A0R("getMetadata");
                    }
                case 51:
                    if (A0P(obj, i6, i4)) {
                        AbstractC54023QmQ.A07(c52744Pse.A00, i6, Double.doubleToRawLongBits(AbstractC50863Ofy.A01(AbstractC53787QbF.A00(obj, j))));
                    }
                case 52:
                    if (A0P(obj, i6, i4)) {
                        AbstractC54023QmQ.A06(c52744Pse.A00, i6, Float.floatToRawIntBits(C18N.A00(AbstractC53787QbF.A00(obj, j))));
                    }
                case 53:
                    if (A0P(obj, i6, i4)) {
                        AbstractC54023QmQ.A08(c52744Pse.A00, i6, AnonymousClass001.A07(AbstractC53787QbF.A00(obj, j)));
                    }
                case 54:
                    if (A0P(obj, i6, i4)) {
                    }
                    break;
                case 55:
                    if (A0P(obj, i6, i4)) {
                        c52744Pse.A00.A06(i6, AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j)));
                    }
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0P(obj, i6, i4)) {
                        AbstractC54023QmQ.A07(c52744Pse.A00, i6, AnonymousClass001.A07(AbstractC53787QbF.A00(obj, j)));
                    }
                case 57:
                    if (A0P(obj, i6, i4)) {
                        AbstractC54023QmQ.A06(c52744Pse.A00, i6, AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j)));
                    }
                case 58:
                    if (A0P(obj, i6, i4)) {
                        boolean zA1U2 = AnonymousClass001.A1U(AbstractC53787QbF.A00(obj, j));
                        PPN ppn22 = c52744Pse.A00;
                        ppn22.A05(i6 << 3);
                        ppn22.A03(zA1U2 ? (byte) 1 : (byte) 0);
                    }
                case 59:
                    if (A0P(obj, i6, i4)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            c52744Pse.A00.A07(i6, (String) object2);
                        } else {
                            c52744Pse.A00.A0A((RKR) object2, i6);
                        }
                    }
                case 60:
                    if (A0P(obj, i6, i4)) {
                        c52744Pse.A00(A0C(i4), unsafe.getObject(obj, j), i6);
                    }
                case 61:
                    if (A0P(obj, i6, i4)) {
                        c52744Pse.A00.A0A((RKR) unsafe.getObject(obj, j), i6);
                    }
                case 62:
                    if (A0P(obj, i6, i4)) {
                        int iA014 = AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j));
                        PPN ppn23 = c52744Pse.A00;
                        ppn23.A05(i6 << 3);
                        ppn23.A05(iA014);
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (A0P(obj, i6, i4)) {
                    }
                    break;
                case 64:
                    if (A0P(obj, i6, i4)) {
                    }
                    break;
                case 65:
                    if (A0P(obj, i6, i4)) {
                    }
                    break;
                case 66:
                    if (A0P(obj, i6, i4)) {
                        int iA015 = AnonymousClass001.A01(AbstractC53787QbF.A00(obj, j));
                        PPN ppn24 = c52744Pse.A00;
                        ppn24.A05(i6 << 3);
                        ppn24.A05((iA015 >> 31) ^ (iA015 << 1));
                    }
                case 67:
                    if (A0P(obj, i6, i4)) {
                        AbstractC54023QmQ.A08(c52744Pse.A00, i6, AbstractC50864Ofz.A0L(AnonymousClass001.A07(AbstractC53787QbF.A00(obj, j))));
                    }
                case 68:
                    if (A0P(obj, i6, i4)) {
                        A0J(c52744Pse, A0C(i4), unsafe.getObject(obj, j), i6);
                    }
                default:
            }
        }
        ((PPK) obj).unknownFields.A03(c52744Pse);
    }
}

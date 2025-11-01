package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.repack.protobuf.CodedOutputStream;
import com.google.repack.protobuf.MessageLite;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: X.Om9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51183Om9 implements InterfaceC55989Rtq {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final QMH A04;
    public final MessageLite A05;
    public final int[] A06;
    public final int[] A07;
    public final Object[] A08;
    public final QTf A09;
    public final QTg A0A;
    public final QAO A0B;
    public final QZE A0C;
    public final boolean A0D;
    public static final int[] A0F = new int[0];
    public static final Unsafe A0E = C51188OmG.A03();

    public C51183Om9(QTf qTf, QMH qmh, QTg qTg, MessageLite messageLite, QAO qao, QZE qze, int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, int i3, int i4) {
        this.A06 = iArr;
        this.A08 = objArr;
        this.A02 = i;
        this.A01 = i2;
        this.A0D = messageLite instanceof AbstractC51181Om7;
        this.A07 = iArr2;
        this.A00 = i3;
        this.A03 = i4;
        this.A0B = qao;
        this.A04 = qmh;
        this.A0C = qze;
        this.A09 = qTf;
        this.A05 = messageLite;
        this.A0A = qTg;
    }

    public static int A00(List list) {
        QZE qze = AbstractC54028QmY.A01;
        return list.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0160, code lost:
    
        if ((r7 & androidx.core.view.inputmethod.EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C51183Om9 A01(QTf qTf, QMH qmh, QTg qTg, QAO qao, C51267Ooz c51267Ooz, QZE qze) {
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
        Field fieldA05;
        char cCharAt9;
        int i10;
        Field fieldA052;
        Field fieldA053;
        int i11;
        char cCharAt10;
        char cCharAt11;
        char cCharAt12;
        int i12;
        char cCharAt13;
        char cCharAt14;
        String str = c51267Ooz.A02;
        int length = str.length();
        int i13 = 1;
        if (str.charAt(0) >= '\ud800') {
            do {
                cCharAt14 = str.charAt(i13);
                i13++;
            } while (cCharAt14 >= '\ud800');
        }
        int i14 = i13 + 1;
        int iCharAt7 = str.charAt(i13);
        if (iCharAt7 >= 55296) {
            int iA06 = iCharAt7 & 8191;
            int i15 = 13;
            while (true) {
                i12 = i14 + 1;
                cCharAt13 = str.charAt(i14);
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
            iArr = A0F;
            iCharAt = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            iA0J = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt6 = 0;
        } else {
            int i16 = i14 + 1;
            iCharAt = str.charAt(i14);
            if (iCharAt >= 55296) {
                int iA062 = iCharAt & 8191;
                int i17 = 13;
                while (true) {
                    i8 = i16 + 1;
                    cCharAt8 = str.charAt(i16);
                    if (cCharAt8 < '\ud800') {
                        break;
                    }
                    iA062 = AbstractC50863Ofy.A06(cCharAt8, i17, iA062);
                    i17 += 13;
                    i16 = i8;
                }
                iCharAt = iA062 | (cCharAt8 << i17);
                i16 = i8;
            }
            int i18 = i16 + 1;
            int iCharAt8 = str.charAt(i16);
            if (iCharAt8 >= 55296) {
                int iA063 = iCharAt8 & 8191;
                int i19 = 13;
                while (true) {
                    i7 = i18 + 1;
                    cCharAt7 = str.charAt(i18);
                    if (cCharAt7 < '\ud800') {
                        break;
                    }
                    iA063 = AbstractC50863Ofy.A06(cCharAt7, i19, iA063);
                    i19 += 13;
                    i18 = i7;
                }
                iCharAt8 = iA063 | (cCharAt7 << i19);
                i18 = i7;
            }
            int i20 = i18 + 1;
            iCharAt2 = str.charAt(i18);
            if (iCharAt2 >= 55296) {
                int iA064 = iCharAt2 & 8191;
                int i21 = 13;
                while (true) {
                    i6 = i20 + 1;
                    cCharAt6 = str.charAt(i20);
                    if (cCharAt6 < '\ud800') {
                        break;
                    }
                    iA064 = AbstractC50863Ofy.A06(cCharAt6, i21, iA064);
                    i21 += 13;
                    i20 = i6;
                }
                iCharAt2 = iA064 | (cCharAt6 << i21);
                i20 = i6;
            }
            int i22 = i20 + 1;
            iCharAt3 = str.charAt(i20);
            if (iCharAt3 >= 55296) {
                int iA065 = iCharAt3 & 8191;
                int i23 = 13;
                while (true) {
                    i5 = i22 + 1;
                    cCharAt5 = str.charAt(i22);
                    if (cCharAt5 < '\ud800') {
                        break;
                    }
                    iA065 = AbstractC50863Ofy.A06(cCharAt5, i23, iA065);
                    i23 += 13;
                    i22 = i5;
                }
                iCharAt3 = iA065 | (cCharAt5 << i23);
                i22 = i5;
            }
            int i24 = i22 + 1;
            iCharAt4 = str.charAt(i22);
            if (iCharAt4 >= 55296) {
                int iA066 = iCharAt4 & 8191;
                int i25 = 13;
                while (true) {
                    i4 = i24 + 1;
                    cCharAt4 = str.charAt(i24);
                    if (cCharAt4 < '\ud800') {
                        break;
                    }
                    iA066 = AbstractC50863Ofy.A06(cCharAt4, i25, iA066);
                    i25 += 13;
                    i24 = i4;
                }
                iCharAt4 = iA066 | (cCharAt4 << i25);
                i24 = i4;
            }
            int i26 = i24 + 1;
            iCharAt5 = str.charAt(i24);
            if (iCharAt5 >= 55296) {
                int iA067 = iCharAt5 & 8191;
                int i27 = 13;
                while (true) {
                    i3 = i26 + 1;
                    cCharAt3 = str.charAt(i26);
                    if (cCharAt3 < '\ud800') {
                        break;
                    }
                    iA067 = AbstractC50863Ofy.A06(cCharAt3, i27, iA067);
                    i27 += 13;
                    i26 = i3;
                }
                iCharAt5 = iA067 | (cCharAt3 << i27);
                i26 = i3;
            }
            int i28 = i26 + 1;
            int iCharAt9 = str.charAt(i26);
            if (iCharAt9 >= 55296) {
                int iA068 = iCharAt9 & 8191;
                int i29 = 13;
                while (true) {
                    i2 = i28 + 1;
                    cCharAt2 = str.charAt(i28);
                    if (cCharAt2 < '\ud800') {
                        break;
                    }
                    iA068 = AbstractC50863Ofy.A06(cCharAt2, i29, iA068);
                    i29 += 13;
                    i28 = i2;
                }
                iCharAt9 = iA068 | (cCharAt2 << i29);
                i28 = i2;
            }
            i14 = i28 + 1;
            iCharAt6 = str.charAt(i28);
            if (iCharAt6 >= 55296) {
                int iA069 = iCharAt6 & 8191;
                int i30 = 13;
                while (true) {
                    i = i14 + 1;
                    cCharAt = str.charAt(i14);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    iA069 = AbstractC50863Ofy.A06(cCharAt, i30, iA069);
                    i30 += 13;
                    i14 = i;
                }
                iCharAt6 = iA069 | (cCharAt << i30);
                i14 = i;
            }
            iArr = new int[iCharAt6 + iCharAt5 + iCharAt9];
            iA0J = (iCharAt * 2) + iCharAt8;
        }
        Unsafe unsafe = A0E;
        Object[] objArr = c51267Ooz.A03;
        MessageLite messageLite = c51267Ooz.A01;
        Class<?> cls = messageLite.getClass();
        int[] iArr2 = new int[iCharAt4 * 3];
        Object[] objArr2 = new Object[iCharAt4 * 2];
        int i31 = iCharAt6 + iCharAt5;
        int i32 = iCharAt6;
        int i33 = 0;
        int i34 = 0;
        while (i14 < length) {
            int i35 = i14 + 1;
            int iCharAt10 = str.charAt(i14);
            int i36 = i35;
            if (iCharAt10 >= 55296) {
                int iA0610 = iCharAt10 & 8191;
                int i37 = 13;
                while (true) {
                    i35++;
                    cCharAt12 = str.charAt(i36);
                    if (cCharAt12 < '\ud800') {
                        break;
                    }
                    iA0610 = AbstractC50863Ofy.A06(cCharAt12, i37, iA0610);
                    i37 += 13;
                    i36 = i35;
                }
                iCharAt10 = iA0610 | (cCharAt12 << i37);
            }
            i14 = i35 + 1;
            int iCharAt11 = str.charAt(i35);
            if (iCharAt11 >= 55296) {
                int iA0611 = iCharAt11 & 8191;
                int i38 = i14;
                int i39 = 13;
                while (true) {
                    i14++;
                    cCharAt11 = str.charAt(i38);
                    if (cCharAt11 < '\ud800') {
                        break;
                    }
                    iA0611 = AbstractC50863Ofy.A06(cCharAt11, i39, iA0611);
                    i39 += 13;
                    i38 = i14;
                }
                iCharAt11 = iA0611 | (cCharAt11 << i39);
            }
            int i40 = iCharAt11 & 255;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i33] = i34;
                i33++;
            }
            if (i40 >= 51) {
                int i41 = i14 + 1;
                int iCharAt12 = str.charAt(i14);
                if (iCharAt12 >= 55296) {
                    int iA0612 = iCharAt12 & 8191;
                    int i42 = 13;
                    while (true) {
                        i11 = i41 + 1;
                        cCharAt10 = str.charAt(i41);
                        if (cCharAt10 < '\ud800') {
                            break;
                        }
                        iA0612 = AbstractC50863Ofy.A06(cCharAt10, i42, iA0612);
                        i42 += 13;
                        i41 = i11;
                    }
                    iCharAt12 = iA0612 | (cCharAt10 << i42);
                    i41 = i11;
                }
                int i43 = i40 - 51;
                if (i43 == 9 || i43 == 17 || (i43 == 12 && (AbstractC50865Og0.A0l(c51267Ooz.A00).equals(C0RG.A00) || (iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0))) {
                    iA0J = AbstractC50864Ofz.A0J(objArr, objArr2, i34, iA0J);
                }
                int i44 = iCharAt12 * 2;
                Object obj = objArr[i44];
                if (obj instanceof Field) {
                    fieldA052 = (Field) obj;
                } else {
                    fieldA052 = A05(cls, (String) obj);
                    objArr[i44] = fieldA052;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA052);
                int i45 = i44 + 1;
                Object obj2 = objArr[i45];
                if (obj2 instanceof Field) {
                    fieldA053 = (Field) obj2;
                } else {
                    fieldA053 = A05(cls, (String) obj2);
                    objArr[i45] = fieldA053;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA053);
                i14 = i41;
                i9 = 0;
            } else {
                int iA0J2 = iA0J + 1;
                Field fieldA054 = A05(cls, (String) objArr[iA0J]);
                if (i40 == 9 || i40 == 17) {
                    objArr2[((i34 / 3) * 2) + 1] = fieldA054.getType();
                } else if (i40 == 27 || i40 == 49) {
                    i10 = iA0J2 + 1;
                    objArr2[((i34 / 3) * 2) + 1] = objArr[iA0J2];
                    iA0J2 = i10;
                } else if (i40 == 12 || i40 == 30 || i40 == 44) {
                    int i46 = c51267Ooz.A00;
                    if (((i46 & 1) != 0 ? C0RG.A00 : (i46 & 4) == 4 ? C0RG.A0C : C0RG.A01) != C0RG.A00) {
                    }
                    i10 = iA0J2 + 1;
                    objArr2[((i34 / 3) * 2) + 1] = objArr[iA0J2];
                    iA0J2 = i10;
                } else if (i40 == 50) {
                    int i47 = i32 + 1;
                    iArr[i32] = i34;
                    i10 = iA0J2 + 1;
                    objArr2[(i34 / 3) * 2] = objArr[iA0J2];
                    if ((iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                        iA0J2 = AbstractC50864Ofz.A0J(objArr, objArr2, i34, i10);
                        i32 = i47;
                    } else {
                        i32 = i47;
                        iA0J2 = i10;
                    }
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldA054);
                iObjectFieldOffset = iObjectFieldOffset3;
                if ((iCharAt11 & 4096) == 0 || i40 > 17) {
                    iObjectFieldOffset2 = 1048575;
                    i9 = 0;
                    if (i40 >= 18 && i40 <= 49) {
                        iArr[i31] = iObjectFieldOffset3;
                        i31++;
                    }
                } else {
                    int i48 = i14 + 1;
                    int iCharAt13 = str.charAt(i14);
                    if (iCharAt13 >= 55296) {
                        int iA0613 = iCharAt13 & 8191;
                        int i49 = 13;
                        while (true) {
                            i14 = i48 + 1;
                            cCharAt9 = str.charAt(i48);
                            if (cCharAt9 < '\ud800') {
                                break;
                            }
                            iA0613 = AbstractC50863Ofy.A06(cCharAt9, i49, iA0613);
                            i49 += 13;
                            i48 = i14;
                        }
                        iCharAt13 = iA0613 | (cCharAt9 << i49);
                    } else {
                        i14 = i48;
                    }
                    int i50 = (iCharAt * 2) + (iCharAt13 / 32);
                    Object obj3 = objArr[i50];
                    if (obj3 instanceof Field) {
                        fieldA05 = (Field) obj3;
                    } else {
                        fieldA05 = A05(cls, (String) obj3);
                        objArr[i50] = fieldA05;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA05);
                    i9 = iCharAt13 % 32;
                }
                iA0J = iA0J2;
            }
            int i51 = i34 + 1;
            iArr2[i34] = iCharAt10;
            int i52 = i51 + 1;
            int i53 = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION : 0);
            int i54 = 0;
            if ((iCharAt11 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                i54 = Integer.MIN_VALUE;
            }
            iArr2[i51] = iObjectFieldOffset | i53 | i54 | (i40 << 20);
            i34 = i52 + 1;
            iArr2[i52] = iObjectFieldOffset2 | (i9 << 20);
        }
        return new C51183Om9(qTf, qmh, qTg, messageLite, qao, qze, iArr2, iArr, objArr2, iCharAt2, iCharAt3, iCharAt6, i31);
    }

    private InterfaceC55989Rtq A02(int pos) {
        int i = (pos / 3) * 2;
        Object[] objArr = this.A08;
        InterfaceC55989Rtq interfaceC55989Rtq = (InterfaceC55989Rtq) objArr[i];
        if (interfaceC55989Rtq != null) {
            return interfaceC55989Rtq;
        }
        InterfaceC55989Rtq interfaceC55989RtqA00 = C51182Om8.A02.A00((Class) objArr[i + 1]);
        objArr[i] = interfaceC55989RtqA00;
        return interfaceC55989RtqA00;
    }

    private Object A03(int message, int fieldNumber, Object pos) {
        InterfaceC55989Rtq interfaceC55989RtqA02 = A02(fieldNumber);
        if (!A0C(pos, message, fieldNumber)) {
            return interfaceC55989RtqA02.BlI();
        }
        Object object = A0E.getObject(pos, AbstractC50864Ofz.A0P(this.A06, fieldNumber));
        if (A0B(object)) {
            return object;
        }
        AbstractC51181Om7 abstractC51181Om7BlI = interfaceC55989RtqA02.BlI();
        if (object == null) {
            return abstractC51181Om7BlI;
        }
        interfaceC55989RtqA02.Bjz(abstractC51181Om7BlI, object);
        return abstractC51181Om7BlI;
    }

    private Object A04(Object message, int pos) {
        InterfaceC55989Rtq interfaceC55989RtqA02 = A02(pos);
        long j = this.A06[pos + 1] & 1048575;
        if (!A0A(pos, message)) {
            return interfaceC55989RtqA02.BlI();
        }
        Object object = A0E.getObject(message, j);
        if (A0B(object)) {
            return object;
        }
        AbstractC51181Om7 abstractC51181Om7BlI = interfaceC55989RtqA02.BlI();
        if (object == null) {
            return abstractC51181Om7BlI;
        }
        interfaceC55989RtqA02.Bjz(abstractC51181Om7BlI, object);
        return abstractC51181Om7BlI;
    }

    public static Field A05(Class messageClass, String fieldName) {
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

    public static List A06(C51183Om9 c51183Om9, Object obj, int i) {
        return c51183Om9.A04.A01(obj, i & 1048575);
    }

    private void A07(C51187OmF message, Object typeAndOffset, int reader) throws IOException {
        long jA0H;
        Object objA0C;
        if ((536870912 & reader) != 0) {
            jA0H = reader & 1048575;
            if ((message.A02 & 7) != 2) {
                C51187OmF.A08(message, 2);
            }
            objA0C = message.A03.A0U();
        } else {
            boolean z = this.A0D;
            jA0H = AbstractC50863Ofy.A0H(reader);
            if (z) {
                C51187OmF.A08(message, 2);
                objA0C = message.A03.A0T();
            } else {
                objA0C = message.A0C();
            }
        }
        C51188OmG.A05(typeAndOffset, jA0H, objA0C);
    }

    public static void A08(C51205Omf c51205Omf, InterfaceC55989Rtq interfaceC55989Rtq, Object obj, int i) {
        CodedOutputStream codedOutputStream = c51205Omf.A00;
        int i2 = i << 3;
        codedOutputStream.A05(i2 | 3);
        interfaceC55989Rtq.DMd(codedOutputStream.A00, obj);
        codedOutputStream.A05(i2 | 4);
    }

    private void A09(Object message, int pos) {
        int i = this.A06[pos + 2];
        long j = 1048575 & i;
        if (j != 1048575) {
            C51188OmG.A04(message, j, (1 << (i >>> 20)) | C51188OmG.A02.A06(message, j));
        }
    }

    private boolean A0A(int message, Object pos) {
        Object objA09;
        AbstractC51192OmL abstractC51192OmL;
        boolean zIsEmpty;
        int[] iArr = this.A06;
        int i = iArr[message + 2];
        long j = i & 1048575;
        if (j == 1048575) {
            int i2 = iArr[message + 1];
            long j2 = i2 & 1048575;
            switch ((i2 & 267386880) >>> 20) {
                case 0:
                    if (Double.doubleToRawLongBits(C51188OmG.A02.A03(pos, j2)) != 0) {
                        return true;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C51188OmG.A02.A04(pos, j2)) != 0) {
                        return true;
                    }
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (C51188OmG.A02.A07(pos, j2) != 0) {
                        return true;
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (C51188OmG.A02.A06(pos, j2) != 0) {
                        return true;
                    }
                    break;
                case 7:
                    return C51188OmG.A02.A0L(pos, j2);
                case 8:
                    objA09 = C51188OmG.A02.A09(pos, j2);
                    if (objA09 instanceof String) {
                        zIsEmpty = ((String) objA09).isEmpty();
                        return !zIsEmpty;
                    }
                    if (!(objA09 instanceof AbstractC51192OmL)) {
                        throw AbstractC50863Ofy.A0f();
                    }
                    abstractC51192OmL = AbstractC51192OmL.A00;
                    zIsEmpty = abstractC51192OmL.equals(objA09);
                    return !zIsEmpty;
                case 9:
                case 17:
                    if (C51188OmG.A02.A09(pos, j2) != null) {
                        return true;
                    }
                    break;
                case 10:
                    abstractC51192OmL = AbstractC51192OmL.A00;
                    objA09 = AbstractC51184OmA.A00(pos, j2);
                    zIsEmpty = abstractC51192OmL.equals(objA09);
                    return !zIsEmpty;
                default:
                    throw AbstractC50863Ofy.A0f();
            }
        } else {
            if ((C51188OmG.A02.A06(pos, j) & (1 << (i >>> 20))) != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0B(Object message) {
        if (message == null) {
            return false;
        }
        if (message instanceof AbstractC51181Om7) {
            return ((AbstractC51181Om7) message).A0C();
        }
        return true;
    }

    private boolean A0C(Object message, int fieldNumber, int pos) {
        return C51188OmG.A02.A06(message, (long) (this.A06[pos + 2] & 1048575)) == fieldNumber;
    }

    private boolean A0D(Object message, int pos, int presenceFieldOffset, int presenceField, int presenceMask) {
        return presenceFieldOffset == 1048575 ? A0A(pos, message) : (presenceField & presenceMask) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0018 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0018 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55989Rtq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AS4(Object obj, Object obj2) {
        int i;
        boolean z;
        boolean zA06;
        long jA07;
        long jA072;
        boolean z2;
        boolean zA0L;
        int[] iArr = this.A06;
        int length = iArr.length;
        while (i < length) {
            int i2 = iArr[i + 1];
            long j = 1048575 & i2;
            switch ((i2 & 267386880) >>> 20) {
                case 0:
                    if (A0A(i, obj) != A0A(i, obj2)) {
                        break;
                    } else {
                        AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
                        jA07 = Double.doubleToLongBits(abstractC51184OmA.A03(obj, j));
                        jA072 = Double.doubleToLongBits(abstractC51184OmA.A03(obj2, j));
                        if (jA07 == jA072) {
                            break;
                        }
                    }
                case 1:
                    if (A0A(i, obj) != A0A(i, obj2)) {
                        break;
                    } else {
                        AbstractC51184OmA abstractC51184OmA2 = C51188OmG.A02;
                        int iFloatToIntBits = Float.floatToIntBits(abstractC51184OmA2.A04(obj, j));
                        zA0L = Float.floatToIntBits(abstractC51184OmA2.A04(obj2, j));
                        z2 = iFloatToIntBits;
                        if (z2 != zA0L) {
                            break;
                        }
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0A(i, obj) != A0A(i, obj2)) {
                        break;
                    } else {
                        AbstractC51184OmA abstractC51184OmA3 = C51188OmG.A02;
                        jA07 = abstractC51184OmA3.A07(obj, j);
                        jA072 = abstractC51184OmA3.A07(obj2, j);
                        if (jA07 == jA072) {
                        }
                    }
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    if (A0A(i, obj) != A0A(i, obj2)) {
                        break;
                    } else {
                        AbstractC51184OmA abstractC51184OmA4 = C51188OmG.A02;
                        int iA06 = abstractC51184OmA4.A06(obj, j);
                        zA0L = abstractC51184OmA4.A06(obj2, j);
                        z2 = iA06;
                        if (z2 != zA0L) {
                        }
                    }
                    break;
                case 7:
                    if (A0A(i, obj) != A0A(i, obj2)) {
                        break;
                    } else {
                        AbstractC51184OmA abstractC51184OmA5 = C51188OmG.A02;
                        boolean zA0L2 = abstractC51184OmA5.A0L(obj, j);
                        zA0L = abstractC51184OmA5.A0L(obj2, j);
                        z2 = zA0L2;
                        if (z2 != zA0L) {
                        }
                    }
                    break;
                case 8:
                case 9:
                case 10:
                case 17:
                    boolean zA0A = A0A(i, obj);
                    zA06 = A0A(i, obj2);
                    z = zA0A;
                    if (z != zA06) {
                        break;
                    }
                    AbstractC51184OmA abstractC51184OmA6 = C51188OmG.A02;
                    Object objA09 = abstractC51184OmA6.A09(obj, j);
                    Object objA092 = abstractC51184OmA6.A09(obj2, j);
                    QZE qze = AbstractC54028QmY.A01;
                    i = (objA09 == objA092 || (objA09 != null && objA09.equals(objA092))) ? i + 3 : 0;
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
                    AbstractC51184OmA abstractC51184OmA62 = C51188OmG.A02;
                    Object objA093 = abstractC51184OmA62.A09(obj, j);
                    Object objA0922 = abstractC51184OmA62.A09(obj2, j);
                    QZE qze2 = AbstractC54028QmY.A01;
                    if (objA093 == objA0922) {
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
                    AbstractC51184OmA abstractC51184OmA7 = C51188OmG.A02;
                    int iA062 = abstractC51184OmA7.A06(obj, j2);
                    zA06 = abstractC51184OmA7.A06(obj2, j2);
                    z = iA062;
                    if (z != zA06) {
                    }
                    AbstractC51184OmA abstractC51184OmA622 = C51188OmG.A02;
                    Object objA0932 = abstractC51184OmA622.A09(obj, j);
                    Object objA09222 = abstractC51184OmA622.A09(obj2, j);
                    QZE qze22 = AbstractC54028QmY.A01;
                    if (objA0932 == objA09222) {
                    }
                    break;
                default:
            }
        }
        return ((AbstractC51181Om7) obj).unknownFields.equals(((AbstractC51181Om7) obj2).unknownFields);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05c7 A[PHI: r1 r10
      0x05c7: PHI (r1v70 int) = (r1v4 int), (r1v11 int), (r1v68 int), (r1v69 int), (r1v73 int) binds: [B:232:0x05c5, B:199:0x04fc, B:35:0x00bb, B:53:0x013e, B:23:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x05c7: PHI (r10v81 int) = (r10v4 int), (r10v10 int), (r10v76 int), (r10v78 int), (r10v82 int) binds: [B:232:0x05c5, B:199:0x04fc, B:35:0x00bb, B:53:0x013e, B:23:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05cc A[PHI: r10
      0x05cc: PHI (r10v77 int) = (r10v4 int), (r10v10 int), (r10v78 int) binds: [B:232:0x05c5, B:199:0x04fc, B:53:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x003d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x003d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x003d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v26, types: [int] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v33, types: [int] */
    /* JADX WARN: Type inference failed for: r1v59, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v63, types: [int] */
    @Override // p000X.InterfaceC55989Rtq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int BD8(Object obj) {
        int i;
        int iA03;
        int iA032;
        int iA02;
        int iA01;
        boolean zA0D;
        boolean zA0D2;
        Object object;
        int iA00;
        int iA033;
        int length;
        int iA012;
        int length2;
        int iA013;
        int iA002;
        long jA07;
        int length3;
        Unsafe unsafe = A0E;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.A06;
            if (i4 >= iArr.length) {
                C51199OmU c51199OmU = ((AbstractC51181Om7) obj).unknownFields;
                int iA014 = c51199OmU.A01;
                if (iA014 == -1) {
                    iA014 = c51199OmU.A01();
                }
                return i5 + iA014;
            }
            int i6 = iArr[i4 + 1];
            int i7 = (267386880 & i6) >>> 20;
            int i8 = iArr[i4];
            int i9 = iArr[i4 + 2];
            int i10 = i9 & 1048575;
            if (i7 <= 17) {
                if (i10 != i2) {
                    i3 = i10 == 1048575 ? 0 : unsafe.getInt(obj, i10);
                    i2 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            long j = i6 & 1048575;
            PgB[] pgBArr = PgB.A00;
            switch (i7) {
                case 0:
                    if (A0D(obj, i4, i2, i3, i)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 8;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (A0D(obj, i4, i2, i3, i)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 4;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (A0D(obj, i4, i2, i3, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        iA032 = AbstractC51206Omg.A03(i8);
                        iA02 = CodedOutputStream.A02(j2);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (A0D(obj, i4, i2, i3, i)) {
                        long j3 = unsafe.getLong(obj, j);
                        iA032 = AbstractC51206Omg.A03(i8);
                        iA02 = CodedOutputStream.A02(j3);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (A0D(obj, i4, i2, i3, i)) {
                        iA01 = unsafe.getInt(obj, j);
                        iA032 = CodedOutputStream.A01(i8 << 3);
                        iA02 = iA01 >= 0 ? CodedOutputStream.A01(iA01) : 10;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (A0D(obj, i4, i2, i3, i)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 8;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    zA0D = A0D(obj, i4, i2, i3, i);
                    if (zA0D) {
                        break;
                    } else {
                        iA03 = AbstractC51206Omg.A03(i8) + 4;
                        i5 += iA03;
                        break;
                    }
                case 7:
                    zA0D2 = A0D(obj, i4, i2, i3, i);
                    if (zA0D2) {
                        break;
                    } else {
                        iA03 = CodedOutputStream.A01(i8 << 3) + 1;
                        i5 += iA03;
                        break;
                    }
                case 8:
                    if (!A0D(obj, i4, i2, i3, i)) {
                        break;
                    } else {
                        object = unsafe.getObject(obj, j);
                        if (!(object instanceof AbstractC51192OmL)) {
                            iA03 = AbstractC51206Omg.A03(i8) + AbstractC51206Omg.A04((AbstractC51192OmL) object);
                            i5 += iA03;
                            break;
                        } else {
                            String strA00 = (String) object;
                            iA032 = CodedOutputStream.A01(i8 << 3);
                            try {
                                strA00 = AbstractC51203Omc.A00(strA00);
                                length3 = strA00;
                            } catch (C52321Pkc unused) {
                                length3 = strA00.getBytes(AbstractC53355QDl.A04).length;
                            }
                            iA02 = CodedOutputStream.A01(length3) + length3;
                            iA03 = iA032 + iA02;
                            i5 += iA03;
                        }
                    }
                case 9:
                    if (A0D(obj, i4, i2, i3, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        InterfaceC55989Rtq interfaceC55989RtqA02 = A02(i4);
                        QZE qze = AbstractC54028QmY.A01;
                        iA032 = CodedOutputStream.A01(i8 << 3);
                        int iA09 = ((AbstractC51180Om6) ((MessageLite) object2)).A09(interfaceC55989RtqA02);
                        iA02 = CodedOutputStream.A01(iA09) + iA09;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (A0D(obj, i4, i2, i3, i)) {
                        AbstractC51192OmL abstractC51192OmL = (AbstractC51192OmL) unsafe.getObject(obj, j);
                        int iA015 = CodedOutputStream.A01(i8 << 3);
                        int iA022 = abstractC51192OmL.A02();
                        iA03 = iA015 + CodedOutputStream.A01(iA022) + iA022;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (A0D(obj, i4, i2, i3, i)) {
                        int i11 = unsafe.getInt(obj, j);
                        iA032 = AbstractC51206Omg.A03(i8);
                        iA02 = CodedOutputStream.A01(i11);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (A0D(obj, i4, i2, i3, i)) {
                        iA01 = unsafe.getInt(obj, j);
                        iA032 = CodedOutputStream.A01(i8 << 3);
                        if (iA01 >= 0) {
                        }
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                    break;
                case 13:
                    if (A0D(obj, i4, i2, i3, i)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 4;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (A0D(obj, i4, i2, i3, i)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 8;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (A0D(obj, i4, i2, i3, i)) {
                        int i12 = unsafe.getInt(obj, j);
                        iA032 = AbstractC51206Omg.A03(i8);
                        iA02 = CodedOutputStream.A01((i12 >> 31) ^ (i12 << 1));
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (A0D(obj, i4, i2, i3, i)) {
                        long j4 = unsafe.getLong(obj, j);
                        iA032 = AbstractC51206Omg.A03(i8);
                        iA02 = CodedOutputStream.A02((j4 >> 63) ^ (j4 << 1));
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (A0D(obj, i4, i2, i3, i)) {
                        MessageLite messageLite = (MessageLite) unsafe.getObject(obj, j);
                        InterfaceC55989Rtq interfaceC55989RtqA022 = A02(i4);
                        iA032 = AbstractC51206Omg.A03(i8) * 2;
                        iA02 = ((AbstractC51180Om6) messageLite).A09(interfaceC55989RtqA022);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 18:
                case 23:
                case 32:
                    int iA003 = A00((List) unsafe.getObject(obj, j));
                    iA03 = iA003 != 0 ? iA003 * (AbstractC51206Omg.A03(i8) + 8) : 0;
                    i5 += iA03;
                    break;
                case 19:
                case 24:
                case 31:
                    int iA004 = A00((List) unsafe.getObject(obj, j));
                    iA03 = 0;
                    if (iA004 != 0) {
                        iA03 = iA004 * (AbstractC51206Omg.A03(i8) + 4);
                    }
                    i5 += iA03;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    if (A00(list) != 0) {
                        int size = list.size();
                        iA032 = 0;
                        if (size != 0) {
                            for (int i13 = 0; i13 < size; i13++) {
                                iA032 += CodedOutputStream.A02(ECI.A08(list, i13));
                            }
                        }
                        iA02 = list.size() * AbstractC51206Omg.A03(i8);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    }
                    i5 += iA03;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    iA00 = A00(list2);
                    if (iA00 != 0) {
                        int size2 = list2.size();
                        iA032 = 0;
                        if (size2 != 0) {
                            for (int i14 = 0; i14 < size2; i14++) {
                                iA032 += CodedOutputStream.A02(ECI.A08(list2, i14));
                            }
                        }
                        iA033 = AbstractC51206Omg.A03(i8);
                        iA02 = iA00 * iA033;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    }
                    i5 += iA03;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    iA00 = A00(list3);
                    if (iA00 != 0) {
                        iA032 = AbstractC54028QmY.A01(list3);
                        iA033 = AbstractC51206Omg.A03(i8);
                        iA02 = iA00 * iA033;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    }
                    i5 += iA03;
                case 25:
                    int iA005 = A00((List) unsafe.getObject(obj, j));
                    if (iA005 != 0) {
                        iA03 = iA005 * (AbstractC51206Omg.A03(i8) + 1);
                    }
                    i5 += iA03;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int iA006 = A00(list4);
                    int i15 = 0;
                    if (iA006 != 0) {
                        iA03 = AbstractC51206Omg.A03(i8) * iA006;
                        if (list4 instanceof InterfaceC56205Ry6) {
                            InterfaceC56205Ry6 interfaceC56205Ry6 = (InterfaceC56205Ry6) list4;
                            while (i15 < iA006) {
                                Object objB8U = interfaceC56205Ry6.B8U(i15);
                                if (objB8U instanceof AbstractC51192OmL) {
                                    iA013 = AbstractC51206Omg.A04((AbstractC51192OmL) objB8U);
                                } else {
                                    String strA002 = (String) objB8U;
                                    try {
                                        strA002 = AbstractC51203Omc.A00(strA002);
                                        length2 = strA002;
                                    } catch (C52321Pkc unused2) {
                                        length2 = strA002.getBytes(AbstractC53355QDl.A04).length;
                                    }
                                    iA013 = CodedOutputStream.A01(length2) + length2;
                                }
                                iA03 += iA013;
                                i15++;
                            }
                        } else {
                            while (i15 < iA006) {
                                Object obj2 = list4.get(i15);
                                if (obj2 instanceof AbstractC51192OmL) {
                                    iA012 = AbstractC51206Omg.A04((AbstractC51192OmL) obj2);
                                } else {
                                    String strA003 = (String) obj2;
                                    try {
                                        strA003 = AbstractC51203Omc.A00(strA003);
                                        length = strA003;
                                    } catch (C52321Pkc unused3) {
                                        length = strA003.getBytes(AbstractC53355QDl.A04).length;
                                    }
                                    iA012 = CodedOutputStream.A01(length) + length;
                                }
                                iA03 += iA012;
                                i15++;
                            }
                        }
                    }
                    i5 += iA03;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(obj, j);
                    InterfaceC55989Rtq interfaceC55989RtqA023 = A02(i4);
                    QZE qze2 = AbstractC54028QmY.A01;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iA03 = CodedOutputStream.A01(i8 << 3) * size3;
                        for (int i16 = 0; i16 < size3; i16++) {
                            int iA092 = ((AbstractC51180Om6) ((MessageLite) list5.get(i16))).A09(interfaceC55989RtqA023);
                            iA03 += CodedOutputStream.A01(iA092) + iA092;
                        }
                    }
                    i5 += iA03;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int iA007 = A00(list6);
                    if (iA007 != 0) {
                        iA03 = iA007 * AbstractC51206Omg.A03(i8);
                        for (int i17 = 0; i17 < list6.size(); i17++) {
                            iA03 += AbstractC51206Omg.A04((AbstractC51192OmL) list6.get(i17));
                        }
                    }
                    i5 += iA03;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(obj, j);
                    iA00 = A00(list7);
                    if (iA00 != 0) {
                        iA032 = AbstractC54028QmY.A03(list7);
                        iA033 = AbstractC51206Omg.A03(i8);
                        iA02 = iA00 * iA033;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    }
                    i5 += iA03;
                case 30:
                    List list8 = (List) unsafe.getObject(obj, j);
                    iA00 = A00(list8);
                    if (iA00 != 0) {
                        iA032 = AbstractC54028QmY.A00(list8);
                        iA033 = AbstractC51206Omg.A03(i8);
                        iA02 = iA00 * iA033;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    }
                    i5 += iA03;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    List list9 = (List) unsafe.getObject(obj, j);
                    iA00 = A00(list9);
                    if (iA00 != 0) {
                        iA032 = AbstractC54028QmY.A02(list9);
                        iA033 = AbstractC51206Omg.A03(i8);
                        iA02 = iA00 * iA033;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    }
                    i5 += iA03;
                case 34:
                    List list10 = (List) unsafe.getObject(obj, j);
                    iA00 = A00(list10);
                    if (iA00 != 0) {
                        QZE qze3 = AbstractC54028QmY.A01;
                        int size4 = list10.size();
                        iA032 = 0;
                        if (size4 != 0) {
                            for (int i18 = 0; i18 < size4; i18++) {
                                iA032 += CodedOutputStream.A02(AbstractC50865Og0.A0J(list10, i18));
                            }
                        }
                        iA033 = AbstractC51206Omg.A03(i8);
                        iA02 = iA00 * iA033;
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    }
                    i5 += iA03;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                case 46:
                    iA002 = A00((List) unsafe.getObject(obj, j)) * 8;
                    if (iA002 <= 0) {
                        iA03 = AbstractC51206Omg.A03(i8) + CodedOutputStream.A01(iA002) + iA002;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 36:
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                case 45:
                    iA002 = A00((List) unsafe.getObject(obj, j)) * 4;
                    if (iA002 <= 0) {
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int iA008 = A00(list11);
                    if (iA008 == 0) {
                        break;
                    } else {
                        iA002 = 0;
                        for (int i19 = 0; i19 < iA008; i19++) {
                            iA002 += CodedOutputStream.A02(ECI.A08(list11, i19));
                        }
                        if (iA002 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int iA009 = A00(list12);
                    if (iA009 == 0) {
                        break;
                    } else {
                        iA002 = 0;
                        for (int i20 = 0; i20 < iA009; i20++) {
                            iA002 += CodedOutputStream.A02(ECI.A08(list12, i20));
                        }
                        if (iA002 <= 0) {
                        }
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    iA002 = AbstractC54028QmY.A01((List) unsafe.getObject(obj, j));
                    if (iA002 <= 0) {
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    iA002 = A00((List) unsafe.getObject(obj, j));
                    if (iA002 <= 0) {
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    iA002 = AbstractC54028QmY.A03((List) unsafe.getObject(obj, j));
                    if (iA002 <= 0) {
                    }
                    break;
                case 44:
                    iA002 = AbstractC54028QmY.A00((List) unsafe.getObject(obj, j));
                    if (iA002 <= 0) {
                    }
                    break;
                case 47:
                    iA002 = AbstractC54028QmY.A02((List) unsafe.getObject(obj, j));
                    if (iA002 <= 0) {
                    }
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    List list13 = (List) unsafe.getObject(obj, j);
                    QZE qze4 = AbstractC54028QmY.A01;
                    int size5 = list13.size();
                    if (size5 == 0) {
                        break;
                    } else {
                        iA002 = 0;
                        for (int i21 = 0; i21 < size5; i21++) {
                            iA002 += CodedOutputStream.A02(AbstractC50865Og0.A0J(list13, i21));
                        }
                        if (iA002 <= 0) {
                        }
                    }
                    break;
                case 49:
                    List list14 = (List) unsafe.getObject(obj, j);
                    InterfaceC55989Rtq interfaceC55989RtqA024 = A02(i4);
                    int iA0010 = A00(list14);
                    if (iA0010 != 0) {
                        iA03 = 0;
                        for (int i22 = 0; i22 < iA0010; i22++) {
                            iA03 += (AbstractC51206Omg.A03(i8) * 2) + ((AbstractC51180Om6) ((MessageLite) list14.get(i22))).A09(interfaceC55989RtqA024);
                        }
                    }
                    i5 += iA03;
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    AbstractMap abstractMap = (AbstractMap) unsafe.getObject(obj, j);
                    QJ9 qj9 = (QJ9) this.A08[(i4 / 3) * 2];
                    iA03 = 0;
                    if (!abstractMap.isEmpty()) {
                        Iterator itA10 = AnonymousClass001.A10(abstractMap);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            Object key = entryA13.getKey();
                            Object value = entryA13.getValue();
                            int iA034 = AbstractC51206Omg.A03(i8);
                            C52615PqM c52615PqM = qj9.A00;
                            int iA0011 = Qm1.A00(c52615PqM.A00, key) + Qm1.A00(c52615PqM.A01, value);
                            iA03 += iA034 + CodedOutputStream.A01(iA0011) + iA0011;
                        }
                    }
                    i5 += iA03;
                    break;
                case 51:
                    if (A0C(obj, i8, i4)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 8;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A0C(obj, i8, i4)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 4;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (!A0C(obj, i8, i4)) {
                        break;
                    }
                    jA07 = AnonymousClass001.A07(AbstractC51184OmA.A00(obj, j));
                    iA032 = AbstractC51206Omg.A03(i8);
                    iA02 = CodedOutputStream.A02(jA07);
                    iA03 = iA032 + iA02;
                    i5 += iA03;
                    break;
                case 54:
                    if (!A0C(obj, i8, i4)) {
                        break;
                    }
                    jA07 = AnonymousClass001.A07(AbstractC51184OmA.A00(obj, j));
                    iA032 = AbstractC51206Omg.A03(i8);
                    iA02 = CodedOutputStream.A02(jA07);
                    iA03 = iA032 + iA02;
                    i5 += iA03;
                    break;
                case 55:
                    if (!A0C(obj, i8, i4)) {
                        break;
                    }
                    iA01 = AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j));
                    iA032 = AbstractC51206Omg.A03(i8);
                    if (iA01 < 0) {
                    }
                    iA03 = iA032 + iA02;
                    i5 += iA03;
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0C(obj, i8, i4)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 8;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    zA0D = A0C(obj, i8, i4);
                    if (zA0D) {
                    }
                    break;
                case 58:
                    zA0D2 = A0C(obj, i8, i4);
                    if (zA0D2) {
                    }
                    break;
                case 59:
                    if (!A0C(obj, i8, i4)) {
                        break;
                    } else {
                        object = unsafe.getObject(obj, j);
                        if (!(object instanceof AbstractC51192OmL)) {
                        }
                    }
                    break;
                case 60:
                    if (A0C(obj, i8, i4)) {
                        Object object3 = unsafe.getObject(obj, j);
                        InterfaceC55989Rtq interfaceC55989RtqA025 = A02(i4);
                        QZE qze5 = AbstractC54028QmY.A01;
                        int iA016 = CodedOutputStream.A01(i8 << 3);
                        int iA093 = ((AbstractC51180Om6) ((MessageLite) object3)).A09(interfaceC55989RtqA025);
                        iA03 = iA016 + CodedOutputStream.A01(iA093) + iA093;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A0C(obj, i8, i4)) {
                        iA03 = AbstractC51206Omg.A03(i8) + AbstractC51206Omg.A04((AbstractC51192OmL) unsafe.getObject(obj, j));
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A0C(obj, i8, i4)) {
                        iA01 = AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j));
                        iA032 = AbstractC51206Omg.A03(i8);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (!A0C(obj, i8, i4)) {
                        break;
                    }
                    iA01 = AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j));
                    iA032 = AbstractC51206Omg.A03(i8);
                    if (iA01 < 0) {
                    }
                    iA03 = iA032 + iA02;
                    i5 += iA03;
                    break;
                case 64:
                    if (A0C(obj, i8, i4)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 4;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A0C(obj, i8, i4)) {
                        iA03 = AbstractC51206Omg.A03(i8) + 8;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A0C(obj, i8, i4)) {
                        int iA017 = AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j));
                        iA032 = AbstractC51206Omg.A03(i8);
                        iA01 = (iA017 >> 31) ^ (iA017 << 1);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A0C(obj, i8, i4)) {
                        long jA072 = AnonymousClass001.A07(AbstractC51184OmA.A00(obj, j));
                        iA032 = AbstractC51206Omg.A03(i8);
                        jA07 = (jA072 >> 63) ^ (jA072 << 1);
                        iA02 = CodedOutputStream.A02(jA07);
                        iA03 = iA032 + iA02;
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A0C(obj, i8, i4)) {
                        iA03 = (AbstractC51206Omg.A03(i8) * 2) + ((AbstractC51180Om6) ((MessageLite) unsafe.getObject(obj, j))).A09(A02(i4));
                        i5 += iA03;
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    @Override // p000X.InterfaceC55989Rtq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int BS4(Object message) {
        int i;
        double dA03;
        float fA04;
        long jA07;
        int iA06;
        boolean zA0L;
        int[] iArr = this.A06;
        int length = iArr.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int i3 = iArr[i2 + 1];
            int i4 = iArr[i2];
            long j = 1048575 & i3;
            switch ((i3 & 267386880) >>> 20) {
                case 0:
                    i = iHashCode * 53;
                    dA03 = C51188OmG.A02.A03(message, j);
                    jA07 = Double.doubleToLongBits(dA03);
                    Charset charset = AbstractC53355QDl.A04;
                    iA06 = C18O.A00(jA07);
                    iHashCode = i + iA06;
                    break;
                case 1:
                    i = iHashCode * 53;
                    fA04 = C51188OmG.A02.A04(message, j);
                    iA06 = Float.floatToIntBits(fA04);
                    iHashCode = i + iA06;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i = iHashCode * 53;
                    jA07 = C51188OmG.A02.A07(message, j);
                    Charset charset2 = AbstractC53355QDl.A04;
                    iA06 = C18O.A00(jA07);
                    iHashCode = i + iA06;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i = iHashCode * 53;
                    iA06 = C51188OmG.A02.A06(message, j);
                    iHashCode = i + iA06;
                    break;
                case 7:
                    i = iHashCode * 53;
                    zA0L = C51188OmG.A02.A0L(message, j);
                    Charset charset3 = AbstractC53355QDl.A04;
                    iA06 = 1237;
                    if (zA0L) {
                        iA06 = 1231;
                    }
                    iHashCode = i + iA06;
                    break;
                case 8:
                    i = iHashCode * 53;
                    iA06 = ((String) C51188OmG.A02.A09(message, j)).hashCode();
                    iHashCode = i + iA06;
                    break;
                case 9:
                case 17:
                    Object objA09 = C51188OmG.A02.A09(message, j);
                    iHashCode = (iHashCode * 53) + (objA09 != null ? objA09.hashCode() : 37);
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
                    iA06 = AbstractC51184OmA.A00(message, j).hashCode();
                    iHashCode = i + iA06;
                    break;
                case 51:
                    if (A0C(message, i4, i2)) {
                        i = iHashCode * 53;
                        dA03 = AbstractC50863Ofy.A01(AbstractC51184OmA.A00(message, j));
                        jA07 = Double.doubleToLongBits(dA03);
                        Charset charset22 = AbstractC53355QDl.A04;
                        iA06 = C18O.A00(jA07);
                        iHashCode = i + iA06;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A0C(message, i4, i2)) {
                        i = iHashCode * 53;
                        fA04 = C18N.A00(AbstractC51184OmA.A00(message, j));
                        iA06 = Float.floatToIntBits(fA04);
                        iHashCode = i + iA06;
                        break;
                    } else {
                        break;
                    }
                case 53:
                case 54:
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                case 65:
                case 67:
                    if (A0C(message, i4, i2)) {
                        i = iHashCode * 53;
                        jA07 = AnonymousClass001.A07(AbstractC51184OmA.A00(message, j));
                        Charset charset222 = AbstractC53355QDl.A04;
                        iA06 = C18O.A00(jA07);
                        iHashCode = i + iA06;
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
                    if (A0C(message, i4, i2)) {
                        i = iHashCode * 53;
                        iA06 = AnonymousClass001.A01(AbstractC51184OmA.A00(message, j));
                        iHashCode = i + iA06;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A0C(message, i4, i2)) {
                        i = iHashCode * 53;
                        zA0L = AnonymousClass001.A1U(AbstractC51184OmA.A00(message, j));
                        Charset charset32 = AbstractC53355QDl.A04;
                        iA06 = 1237;
                        if (zA0L) {
                        }
                        iHashCode = i + iA06;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!A0C(message, i4, i2)) {
                        break;
                    }
                    i = iHashCode * 53;
                    iA06 = ((String) C51188OmG.A02.A09(message, j)).hashCode();
                    iHashCode = i + iA06;
                    break;
                case 60:
                case 61:
                case 68:
                    if (!A0C(message, i4, i2)) {
                        break;
                    }
                    i = iHashCode * 53;
                    iA06 = AbstractC51184OmA.A00(message, j).hashCode();
                    iHashCode = i + iA06;
                    break;
            }
        }
        return (iHashCode * 53) + ((AbstractC51181Om7) message).unknownFields.hashCode();
    }

    @Override // p000X.InterfaceC55989Rtq
    public final boolean BYN(Object message) {
        boolean zA0D;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.A00) {
            int i4 = this.A07[i3];
            int[] iArr = this.A06;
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
            if ((268435456 & i6) == 0 || A0D(message, i4, i8, i2, i9)) {
                int iA04 = AbstractC50863Ofy.A04(i6);
                if (iA04 == 9 || iA04 == 17) {
                    zA0D = A0D(message, i4, i8, i2, i9);
                } else {
                    if (iA04 != 27) {
                        if (iA04 == 60 || iA04 == 68) {
                            zA0D = A0C(message, i5, i4);
                        } else {
                            if (iA04 != 49) {
                                if (iA04 == 50) {
                                    OLC olc = (OLC) AbstractC51184OmA.A00(message, i6 & 1048575);
                                    if (!olc.isEmpty() && ((QJ9) this.A08[(i4 / 3) * 2]).A00.A01.javaType == EnumC52200Pfi.MESSAGE) {
                                        Iterator itA0u = C18O.A0u(olc);
                                        InterfaceC55989Rtq interfaceC55989RtqA0l = null;
                                        while (itA0u.hasNext()) {
                                            Object next = itA0u.next();
                                            if (interfaceC55989RtqA0l == null) {
                                                interfaceC55989RtqA0l = AbstractC50864Ofz.A0l(next);
                                            }
                                            if (!interfaceC55989RtqA0l.BYN(next)) {
                                                return false;
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i3++;
                            i = i8;
                        }
                    }
                    List list = (List) AbstractC51184OmA.A00(message, i6 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC55989Rtq interfaceC55989RtqA02 = A02(i4);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (interfaceC55989RtqA02.BYN(list.get(i10))) {
                            }
                        }
                    }
                    i3++;
                    i = i8;
                }
                if (zA0D && !A02(i4).BYN(AbstractC51184OmA.A00(message, i6 & 1048575))) {
                    return false;
                }
                i3++;
                i = i8;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r0 != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0041 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55989Rtq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bi4(Object obj) {
        boolean zA0A;
        Object objUnmodifiableList;
        if (A0B(obj)) {
            if (obj instanceof AbstractC51181Om7) {
                AbstractC51181Om7 abstractC51181Om7 = (AbstractC51181Om7) obj;
                abstractC51181Om7.memoizedSerializedSize = Integer.MAX_VALUE | (abstractC51181Om7.memoizedSerializedSize & Integer.MIN_VALUE);
                abstractC51181Om7.memoizedHashCode = 0;
                abstractC51181Om7.memoizedSerializedSize = Integer.MAX_VALUE;
            }
            int[] iArr = this.A06;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int i2 = iArr[i + 1];
                long j = 1048575 & i2;
                int i3 = (i2 & 267386880) >>> 20;
                if (i3 == 9) {
                    zA0A = A0A(i, obj);
                    if (zA0A) {
                        A02(i).Bi4(A0E.getObject(obj, j));
                    }
                } else if (i3 == 60 || i3 == 68) {
                    zA0A = A0C(obj, iArr[i], i);
                    if (zA0A) {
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
                            boolean z = this.A04 instanceof Pa3;
                            Object objA00 = AbstractC51184OmA.A00(obj, j);
                            Object obj2 = objA00;
                            if (z) {
                                AbstractC51190OmI abstractC51190OmI = (AbstractC51190OmI) ((InterfaceC56206RyA) obj2);
                                if (abstractC51190OmI.A00) {
                                    abstractC51190OmI.A00 = false;
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                List list = (List) objA00;
                                if (list instanceof InterfaceC56205Ry6) {
                                    objUnmodifiableList = ((InterfaceC56205Ry6) list).BLx();
                                } else if (ECK.A1b(Pa4.A00, list)) {
                                    break;
                                } else {
                                    if (list instanceof InterfaceC55590Rkx) {
                                        boolean z2 = list instanceof InterfaceC56206RyA;
                                        obj2 = list;
                                        break;
                                    }
                                    objUnmodifiableList = Collections.unmodifiableList(list);
                                }
                                C51188OmG.A05(obj, j, objUnmodifiableList);
                                continue;
                            }
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            Unsafe unsafe = A0E;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((OLC) object).isMutable = false;
                                unsafe.putObject(obj, j, object);
                                break;
                            } else {
                                continue;
                            }
                    }
                    if (zA0A) {
                    }
                }
            }
            C51199OmU c51199OmU = ((AbstractC51181Om7) obj).unknownFields;
            if (c51199OmU.A02) {
                c51199OmU.A02 = false;
            }
        }
    }

    @Override // p000X.InterfaceC55989Rtq
    public void Bjz(Object message, Object other) {
        if (!A0B(message)) {
            throw AnonymousClass002.A05(message, "Mutating immutable message: ", AnonymousClass001.A0k());
        }
        if (other == null) {
            throw new NullPointerException();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.A06;
            if (i >= iArr.length) {
                AbstractC54028QmY.A04(message, other);
                return;
            }
            int i2 = i + 1;
            int i3 = iArr[i2];
            long jA0H = AbstractC50863Ofy.A0H(i3);
            int i4 = iArr[i];
            switch (AbstractC50863Ofy.A04(i3)) {
                case 0:
                    if (A0A(i, other)) {
                        AbstractC51184OmA abstractC51184OmA = C51188OmG.A02;
                        abstractC51184OmA.A0C(message, jA0H, abstractC51184OmA.A03(other, jA0H));
                        A09(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 1:
                    if (A0A(i, other)) {
                        AbstractC51184OmA abstractC51184OmA2 = C51188OmG.A02;
                        abstractC51184OmA2.A0D(message, jA0H, abstractC51184OmA2.A04(other, jA0H));
                        A09(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    if (A0A(i, other)) {
                        AbstractC51184OmA abstractC51184OmA3 = C51188OmG.A02;
                        abstractC51184OmA3.A0F(message, jA0H, abstractC51184OmA3.A07(other, jA0H));
                        A09(message, i);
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
                    if (A0A(i, other)) {
                        C51188OmG.A04(message, jA0H, C51188OmG.A02.A06(other, jA0H));
                        A09(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 7:
                    if (A0A(i, other)) {
                        AbstractC51184OmA abstractC51184OmA4 = C51188OmG.A02;
                        abstractC51184OmA4.A0H(message, jA0H, abstractC51184OmA4.A0L(other, jA0H));
                        A09(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 8:
                case 10:
                    if (A0A(i, other)) {
                        C51188OmG.A05(message, jA0H, AbstractC51184OmA.A00(other, jA0H));
                        A09(message, i);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 9:
                case 17:
                    if (A0A(i, other)) {
                        long jA0H2 = AbstractC50863Ofy.A0H(iArr[i2]);
                        Unsafe unsafe = A0E;
                        Object object = unsafe.getObject(other, jA0H2);
                        if (object == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Source subfield ");
                            sbA0k.append(iArr[i]);
                            throw C18P.A0d(other, " is present but null: ", sbA0k);
                        }
                        InterfaceC55989Rtq interfaceC55989RtqA02 = A02(i);
                        if (A0A(i, message)) {
                            Object object2 = unsafe.getObject(message, jA0H2);
                            if (!A0B(object2)) {
                                AbstractC51181Om7 abstractC51181Om7BlI = interfaceC55989RtqA02.BlI();
                                interfaceC55989RtqA02.Bjz(abstractC51181Om7BlI, object2);
                                unsafe.putObject(message, jA0H2, abstractC51181Om7BlI);
                                object2 = abstractC51181Om7BlI;
                            }
                            interfaceC55989RtqA02.Bjz(object2, object);
                        } else {
                            if (A0B(object)) {
                                AbstractC51181Om7 abstractC51181Om7BlI2 = interfaceC55989RtqA02.BlI();
                                interfaceC55989RtqA02.Bjz(abstractC51181Om7BlI2, object);
                                unsafe.putObject(message, jA0H2, abstractC51181Om7BlI2);
                            } else {
                                unsafe.putObject(message, jA0H2, object);
                            }
                            A09(message, i);
                        }
                    } else {
                        continue;
                    }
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
                    if (this.A04 instanceof Pa3) {
                        AbstractC51184OmA abstractC51184OmA5 = C51188OmG.A02;
                        InterfaceC56206RyA interfaceC56206RyABkp = (InterfaceC56206RyA) abstractC51184OmA5.A09(message, jA0H);
                        List list = (List) abstractC51184OmA5.A09(other, jA0H);
                        int size = interfaceC56206RyABkp.size();
                        int size2 = list.size();
                        if (size > 0) {
                            if (size2 > 0) {
                                if (!((AbstractC51190OmI) interfaceC56206RyABkp).A00) {
                                    interfaceC56206RyABkp = interfaceC56206RyABkp.Bkp(size2 + size);
                                }
                                interfaceC56206RyABkp.addAll(list);
                            }
                            list = interfaceC56206RyABkp;
                        }
                        C51188OmG.A05(message, jA0H, list);
                    } else {
                        List list2 = (List) AbstractC51184OmA.A00(other, jA0H);
                        List listA00 = Pa4.A00(message, list2.size(), jA0H);
                        int size3 = listA00.size();
                        int size4 = list2.size();
                        if (size3 > 0) {
                            if (size4 > 0) {
                                listA00.addAll(list2);
                            }
                            list2 = listA00;
                        }
                        C51188OmG.A05(message, jA0H, list2);
                    }
                    i += 3;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    QZE qze = AbstractC54028QmY.A01;
                    AbstractC51184OmA abstractC51184OmA6 = C51188OmG.A02;
                    C51188OmG.A05(message, jA0H, QTg.A00(abstractC51184OmA6.A09(message, jA0H), abstractC51184OmA6.A09(other, jA0H)));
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
                    if (A0C(other, i4, i)) {
                        C51188OmG.A05(message, jA0H, AbstractC51184OmA.A00(other, jA0H));
                        C51188OmG.A04(message, AbstractC50864Ofz.A0Q(iArr, i), i4);
                        i += 3;
                    } else {
                        i += 3;
                    }
                case 60:
                case 68:
                    if (A0C(other, i4, i)) {
                        long jA0H3 = AbstractC50863Ofy.A0H(iArr[i2]);
                        Unsafe unsafe2 = A0E;
                        Object object3 = unsafe2.getObject(other, jA0H3);
                        if (object3 == null) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Source subfield ");
                            sbA0k2.append(iArr[i]);
                            throw C18P.A0d(other, " is present but null: ", sbA0k2);
                        }
                        InterfaceC55989Rtq interfaceC55989RtqA022 = A02(i);
                        if (A0C(message, i4, i)) {
                            Object object4 = unsafe2.getObject(message, jA0H3);
                            if (!A0B(object4)) {
                                AbstractC51181Om7 abstractC51181Om7BlI3 = interfaceC55989RtqA022.BlI();
                                interfaceC55989RtqA022.Bjz(abstractC51181Om7BlI3, object4);
                                unsafe2.putObject(message, jA0H3, abstractC51181Om7BlI3);
                                object4 = abstractC51181Om7BlI3;
                            }
                            interfaceC55989RtqA022.Bjz(object4, object3);
                        } else {
                            if (A0B(object3)) {
                                AbstractC51181Om7 abstractC51181Om7BlI4 = interfaceC55989RtqA022.BlI();
                                interfaceC55989RtqA022.Bjz(abstractC51181Om7BlI4, object3);
                                unsafe2.putObject(message, jA0H3, abstractC51181Om7BlI4);
                            } else {
                                unsafe2.putObject(message, jA0H3, object3);
                            }
                            C51188OmG.A04(message, AbstractC50864Ofz.A0Q(iArr, i), i4);
                        }
                    } else {
                        continue;
                    }
                    i += 3;
                default:
                    i += 3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x0346, code lost:
    
        throw p000X.Pd4.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0136, code lost:
    
        r12.put(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0139, code lost:
    
        r11.A0X(r7);
     */
    @Override // p000X.InterfaceC55989Rtq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bk4(C51187OmF message, C51185OmD reader, Object extensionRegistry) {
        int i;
        int iA0L;
        int i2;
        int i3;
        if (reader == null) {
            throw new NullPointerException();
        }
        if (!A0B(extensionRegistry)) {
            throw AnonymousClass002.A05(extensionRegistry, "Mutating immutable message: ", AnonymousClass001.A0k());
        }
        QZE qze = this.A0C;
        C51199OmU c51199OmUA00 = null;
        while (true) {
            try {
                int iA0B = message.A0B();
                if (iA0B < this.A02 || iA0B > this.A01) {
                    i = -1;
                } else {
                    int i4 = 0;
                    int[] iArr = this.A06;
                    int length = (iArr.length / 3) - 1;
                    while (i4 <= length) {
                        int i5 = (length + i4) >>> 1;
                        i = i5 * 3;
                        int i6 = iArr[i];
                        if (iA0B != i6) {
                            if (iA0B < i6) {
                                length = i5 - 1;
                            } else {
                                i4 = i5 + 1;
                            }
                        }
                    }
                    i = -1;
                }
                if (i >= 0) {
                    int[] iArr2 = this.A06;
                    int i7 = i + 1;
                    int i8 = iArr2[i7];
                    switch ((267386880 & i8) >>> 20) {
                        case 0:
                            C51188OmG.A02.A0C(extensionRegistry, AbstractC50863Ofy.A0H(i8), C51187OmF.A02(message).A0D());
                            A09(extensionRegistry, i);
                        case 1:
                            C51188OmG.A02.A0D(extensionRegistry, AbstractC50863Ofy.A0H(i8), C51187OmF.A03(message).A0E());
                            A09(extensionRegistry, i);
                        case 2:
                            long j = i8 & 1048575;
                            if ((message.A02 & 7) != 0) {
                                C51187OmF.A08(message, 0);
                            }
                            C51188OmG.A02.A0F(extensionRegistry, j, message.A03.A0P());
                            A09(extensionRegistry, i);
                        case 3:
                            long j2 = i8 & 1048575;
                            if ((message.A02 & 7) != 0) {
                                C51187OmF.A08(message, 0);
                            }
                            C51188OmG.A02.A0F(extensionRegistry, j2, message.A03.A0S());
                            A09(extensionRegistry, i);
                        case 4:
                            long j3 = i8 & 1048575;
                            if ((message.A02 & 7) != 0) {
                                C51187OmF.A08(message, 0);
                            }
                            C51188OmG.A04(extensionRegistry, j3, message.A03.A0I());
                            A09(extensionRegistry, i);
                        case 5:
                            C51188OmG.A02.A0F(extensionRegistry, AbstractC50863Ofy.A0H(i8), C51187OmF.A02(message).A0O());
                            A09(extensionRegistry, i);
                        case 6:
                            C51188OmG.A04(extensionRegistry, AbstractC50863Ofy.A0H(i8), C51187OmF.A03(message).A0H());
                            A09(extensionRegistry, i);
                        case 7:
                            long j4 = i8 & 1048575;
                            if ((message.A02 & 7) != 0) {
                                C51187OmF.A08(message, 0);
                            }
                            C51188OmG.A02.A0H(extensionRegistry, j4, message.A03.A0Z());
                            A09(extensionRegistry, i);
                        case 8:
                            A07(message, extensionRegistry, i8);
                            A09(extensionRegistry, i);
                        case 9:
                            MessageLite messageLite = (MessageLite) A04(extensionRegistry, i);
                            InterfaceC55989Rtq interfaceC55989RtqA02 = A02(i);
                            if ((message.A02 & 7) != 2) {
                                C51187OmF.A08(message, 2);
                            }
                            C51187OmF.A0A(message, reader, interfaceC55989RtqA02, messageLite);
                            A0E.putObject(extensionRegistry, iArr2[i7] & 1048575, messageLite);
                            A09(extensionRegistry, i);
                        case 10:
                            C51188OmG.A05(extensionRegistry, i8 & 1048575, message.A0C());
                            A09(extensionRegistry, i);
                        case 11:
                            long jA0H = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A08(message, 0);
                            C51188OmG.A04(extensionRegistry, jA0H, message.A03.A0M());
                            A09(extensionRegistry, i);
                        case 12:
                            if ((message.A02 & 7) != 0) {
                                C51187OmF.A08(message, 0);
                            }
                            C51188OmG.A04(extensionRegistry, i8 & 1048575, message.A03.A0G());
                            A09(extensionRegistry, i);
                        case 13:
                            C51188OmG.A04(extensionRegistry, AbstractC50863Ofy.A0H(i8), C51187OmF.A03(message).A0J());
                            A09(extensionRegistry, i);
                        case 14:
                            C51188OmG.A02.A0F(extensionRegistry, AbstractC50863Ofy.A0H(i8), C51187OmF.A02(message).A0Q());
                            A09(extensionRegistry, i);
                        case 15:
                            long jA0H2 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A08(message, 0);
                            C51188OmG.A04(extensionRegistry, jA0H2, message.A03.A0K());
                            A09(extensionRegistry, i);
                        case 16:
                            long jA0H3 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A08(message, 0);
                            C51188OmG.A02.A0F(extensionRegistry, jA0H3, message.A03.A0R());
                            A09(extensionRegistry, i);
                        case 17:
                            MessageLite messageLite2 = (MessageLite) A04(extensionRegistry, i);
                            InterfaceC55989Rtq interfaceC55989RtqA022 = A02(i);
                            C51187OmF.A08(message, 3);
                            C51187OmF.A09(message, reader, interfaceC55989RtqA022, messageLite2);
                            A0E.putObject(extensionRegistry, AbstractC50863Ofy.A0H(iArr2[i7]), messageLite2);
                            A09(extensionRegistry, i);
                        case 18:
                            message.A0E(A06(this, extensionRegistry, i8));
                        case 19:
                            message.A0I(A06(this, extensionRegistry, i8));
                        case 20:
                            message.A0K(A06(this, extensionRegistry, i8));
                        case 21:
                            message.A0Q(A06(this, extensionRegistry, i8));
                        case 22:
                            message.A0J(A06(this, extensionRegistry, i8));
                        case 23:
                            message.A0H(A06(this, extensionRegistry, i8));
                        case 24:
                            message.A0G(A06(this, extensionRegistry, i8));
                        case 25:
                            message.A0D(A06(this, extensionRegistry, i8));
                        case 26:
                            boolean zA1N = AnonymousClass001.A1N(536870912 & i8);
                            List listA06 = A06(this, extensionRegistry, i8);
                            if (zA1N) {
                                int i9 = message.A02;
                                if ((i9 & 7) != 2) {
                                    break;
                                } else {
                                    do {
                                        if ((i9 & 7) != 2) {
                                            C51187OmF.A08(message, 2);
                                        }
                                        AbstractC51189OmH abstractC51189OmH = message.A03;
                                        listA06.add(abstractC51189OmH.A0U());
                                        if (!abstractC51189OmH.A0Y()) {
                                            iA0L = abstractC51189OmH.A0L();
                                            i9 = message.A02;
                                        }
                                    } while (iA0L == i9);
                                    message.A01 = iA0L;
                                }
                            } else if ((message.A02 & 7) != 2) {
                                break;
                            } else if (listA06 instanceof InterfaceC56205Ry6) {
                                InterfaceC56205Ry6 interfaceC56205Ry6 = (InterfaceC56205Ry6) listA06;
                                do {
                                    interfaceC56205Ry6.A4z(message.A0C());
                                    AbstractC51189OmH abstractC51189OmH2 = message.A03;
                                    if (!abstractC51189OmH2.A0Y()) {
                                        iA0L = abstractC51189OmH2.A0L();
                                    }
                                } while (iA0L == message.A02);
                                message.A01 = iA0L;
                            } else {
                                do {
                                    C51187OmF.A08(message, 2);
                                    AbstractC51189OmH abstractC51189OmH3 = message.A03;
                                    listA06.add(abstractC51189OmH3.A0T());
                                    if (!abstractC51189OmH3.A0Y()) {
                                        iA0L = abstractC51189OmH3.A0L();
                                    }
                                } while (iA0L == message.A02);
                                message.A01 = iA0L;
                            }
                            break;
                        case 27:
                            InterfaceC55989Rtq interfaceC55989RtqA023 = A02(i);
                            List listA01 = this.A04.A01(extensionRegistry, i8 & 1048575);
                            int i10 = message.A02;
                            if ((i10 & 7) != 2) {
                                throw Pd4.A00();
                            }
                            do {
                                AbstractC51181Om7 abstractC51181Om7BlI = interfaceC55989RtqA023.BlI();
                                C51187OmF.A0A(message, reader, interfaceC55989RtqA023, abstractC51181Om7BlI);
                                interfaceC55989RtqA023.Bi4(abstractC51181Om7BlI);
                                listA01.add(abstractC51181Om7BlI);
                                AbstractC51189OmH abstractC51189OmH4 = message.A03;
                                if (abstractC51189OmH4.A0Y() || message.A01 != 0) {
                                    break;
                                } else {
                                    iA0L = abstractC51189OmH4.A0L();
                                }
                            } while (iA0L == i10);
                            message.A01 = iA0L;
                            break;
                        case 28:
                            List listA062 = A06(this, extensionRegistry, i8);
                            if ((message.A02 & 7) != 2) {
                                throw Pd4.A00();
                            }
                            do {
                                listA062.add(message.A0C());
                                AbstractC51189OmH abstractC51189OmH5 = message.A03;
                                if (!abstractC51189OmH5.A0Y()) {
                                    iA0L = abstractC51189OmH5.A0L();
                                }
                            } while (iA0L == message.A02);
                            message.A01 = iA0L;
                            break;
                        case 29:
                            message.A0P(A06(this, extensionRegistry, i8));
                        case 30:
                            message.A0F(A06(this, extensionRegistry, i8));
                            QZE qze2 = AbstractC54028QmY.A01;
                        case 31:
                            message.A0L(A06(this, extensionRegistry, i8));
                        case 32:
                            message.A0M(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                            message.A0N(A06(this, extensionRegistry, i8));
                        case 34:
                            message.A0O(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            message.A0E(A06(this, extensionRegistry, i8));
                        case 36:
                            message.A0I(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            message.A0K(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            message.A0Q(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            message.A0J(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                            message.A0H(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            message.A0G(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                            message.A0D(A06(this, extensionRegistry, i8));
                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                            message.A0P(A06(this, extensionRegistry, i8));
                        case 44:
                            message.A0F(A06(this, extensionRegistry, i8));
                            QZE qze22 = AbstractC54028QmY.A01;
                        case 45:
                            message.A0L(A06(this, extensionRegistry, i8));
                        case 46:
                            message.A0M(A06(this, extensionRegistry, i8));
                        case 47:
                            message.A0N(A06(this, extensionRegistry, i8));
                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                            message.A0O(A06(this, extensionRegistry, i8));
                        case 49:
                            long jA0H4 = AbstractC50863Ofy.A0H(i8);
                            InterfaceC55989Rtq interfaceC55989RtqA024 = A02(i);
                            List listA012 = this.A04.A01(extensionRegistry, jA0H4);
                            int i11 = message.A02;
                            if ((i11 & 7) != 3) {
                                throw Pd4.A00();
                            }
                            do {
                                AbstractC51181Om7 abstractC51181Om7BlI2 = interfaceC55989RtqA024.BlI();
                                C51187OmF.A09(message, reader, interfaceC55989RtqA024, abstractC51181Om7BlI2);
                                interfaceC55989RtqA024.Bi4(abstractC51181Om7BlI2);
                                listA012.add(abstractC51181Om7BlI2);
                                AbstractC51189OmH abstractC51189OmH6 = message.A03;
                                if (abstractC51189OmH6.A0Y() || message.A01 != 0) {
                                    break;
                                } else {
                                    iA0L = abstractC51189OmH6.A0L();
                                }
                            } while (iA0L == i11);
                            message.A01 = iA0L;
                            break;
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            Object obj = this.A08[(i / 3) * 2];
                            long jA0H5 = AbstractC50863Ofy.A0H(i8);
                            Object objA00 = AbstractC51184OmA.A00(extensionRegistry, jA0H5);
                            if (objA00 == null) {
                                objA00 = OLC.A00.A01();
                                C51188OmG.A05(extensionRegistry, jA0H5, objA00);
                            } else if (!((OLC) objA00).isMutable) {
                                Object objA01 = OLC.A00.A01();
                                QTg.A00(objA01, objA00);
                                C51188OmG.A05(extensionRegistry, jA0H5, objA01);
                                objA00 = objA01;
                            }
                            OLC olc = (OLC) objA00;
                            C52615PqM c52615PqM = ((QJ9) obj).A00;
                            C51187OmF.A08(message, 2);
                            AbstractC51189OmH abstractC51189OmH7 = message.A03;
                            int iA0N = abstractC51189OmH7.A0N(abstractC51189OmH7.A0M());
                            Object objA04 = c52615PqM.A02;
                            Object objA042 = c52615PqM.A03;
                            while (true) {
                                try {
                                    int iA0B2 = message.A0B();
                                    if (iA0B2 == Integer.MAX_VALUE || abstractC51189OmH7.A0Y()) {
                                        break;
                                    } else if (iA0B2 == 1) {
                                        objA04 = C51187OmF.A04(message, null, c52615PqM.A00, null);
                                    } else if (iA0B2 != 2) {
                                        try {
                                            if (abstractC51189OmH7.A0Y() || (i3 = message.A02) == message.A00 || !abstractC51189OmH7.A0a(i3)) {
                                                throw Pd4.A01("Unable to parse map entry.");
                                                break;
                                            }
                                        } catch (Pa2 unused) {
                                            if (abstractC51189OmH7.A0Y() || (i2 = message.A02) == message.A00 || !abstractC51189OmH7.A0a(i2)) {
                                                throw Pd4.A01("Unable to parse map entry.");
                                            }
                                        }
                                    } else {
                                        objA042 = C51187OmF.A04(message, reader, c52615PqM.A01, objA042.getClass());
                                    }
                                } catch (Throwable th) {
                                    abstractC51189OmH7.A0X(iA0N);
                                    throw th;
                                }
                            }
                            break;
                        case 51:
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), Double.valueOf(C51187OmF.A02(message).A0D()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 52:
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), Float.valueOf(C51187OmF.A03(message).A0E()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 53:
                            long jA0H6 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A07(message, 0);
                            C51188OmG.A05(extensionRegistry, jA0H6, Long.valueOf(message.A03.A0P()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 54:
                            long jA0H7 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A07(message, 0);
                            C51188OmG.A05(extensionRegistry, jA0H7, Long.valueOf(message.A03.A0S()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 55:
                            long jA0H8 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A07(message, 0);
                            C51188OmG.A05(extensionRegistry, jA0H8, Integer.valueOf(message.A03.A0I()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case C0251MC.android_payment.__CONFIG__ /* 56 */:
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), Long.valueOf(C51187OmF.A02(message).A0O()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 57:
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), Integer.valueOf(C51187OmF.A03(message).A0H()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 58:
                            long jA0H9 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A07(message, 0);
                            C51188OmG.A05(extensionRegistry, jA0H9, Boolean.valueOf(message.A03.A0Z()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 59:
                            A07(message, extensionRegistry, i8);
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 60:
                            MessageLite messageLite3 = (MessageLite) A03(iA0B, i, extensionRegistry);
                            InterfaceC55989Rtq interfaceC55989RtqA025 = A02(i);
                            if ((message.A02 & 7) != 2) {
                                C51187OmF.A08(message, 2);
                            }
                            C51187OmF.A0A(message, reader, interfaceC55989RtqA025, messageLite3);
                            A0E.putObject(extensionRegistry, iArr2[i7] & 1048575, messageLite3);
                            C51188OmG.A04(extensionRegistry, iArr2[i + 2] & 1048575, iA0B);
                        case 61:
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), message.A0C());
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 62:
                            long jA0H10 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A08(message, 0);
                            C51188OmG.A05(extensionRegistry, jA0H10, Integer.valueOf(message.A03.A0M()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case StringTreeSet.PAYLOAD_MASK /* 63 */:
                            C51187OmF.A07(message, 0);
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), Integer.valueOf(message.A03.A0G()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 64:
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), Integer.valueOf(C51187OmF.A03(message).A0J()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 65:
                            C51188OmG.A05(extensionRegistry, AbstractC50863Ofy.A0H(i8), Long.valueOf(C51187OmF.A02(message).A0Q()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 66:
                            long jA0H11 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A08(message, 0);
                            C51188OmG.A05(extensionRegistry, jA0H11, Integer.valueOf(message.A03.A0K()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 67:
                            long jA0H12 = AbstractC50863Ofy.A0H(i8);
                            C51187OmF.A08(message, 0);
                            C51188OmG.A05(extensionRegistry, jA0H12, Long.valueOf(message.A03.A0R()));
                            C51188OmG.A04(extensionRegistry, AbstractC50864Ofz.A0Q(iArr2, i), iA0B);
                        case 68:
                            MessageLite messageLite4 = (MessageLite) A03(iA0B, i, extensionRegistry);
                            InterfaceC55989Rtq interfaceC55989RtqA026 = A02(i);
                            C51187OmF.A08(message, 3);
                            C51187OmF.A09(message, reader, interfaceC55989RtqA026, messageLite4);
                            A0E.putObject(extensionRegistry, iArr2[i7] & 1048575, messageLite4);
                            C51188OmG.A04(extensionRegistry, iArr2[i + 2] & 1048575, iA0B);
                        default:
                            if (c51199OmUA00 == null) {
                                try {
                                    c51199OmUA00 = qze.A00(extensionRegistry);
                                } catch (Pa2 unused2) {
                                    if (c51199OmUA00 == null) {
                                        c51199OmUA00 = qze.A00(extensionRegistry);
                                    }
                                    if (!qze.A01(message, c51199OmUA00, 0)) {
                                        for (int i12 = this.A00; i12 < this.A03; i12++) {
                                            C51188OmG.A02.A09(extensionRegistry, AbstractC50864Ofz.A0P(iArr2, this.A07[i12]));
                                        }
                                        break;
                                    }
                                }
                            }
                            if (!qze.A01(message, c51199OmUA00, 0)) {
                                for (int i13 = this.A00; i13 < this.A03; i13++) {
                                    C51188OmG.A02.A09(extensionRegistry, AbstractC50864Ofz.A0P(iArr2, this.A07[i13]));
                                }
                                break;
                            }
                    }
                } else if (iA0B == Integer.MAX_VALUE) {
                    for (int i14 = this.A00; i14 < this.A03; i14++) {
                        C51188OmG.A02.A09(extensionRegistry, AbstractC50864Ofz.A0P(this.A06, this.A07[i14]));
                    }
                } else {
                    if (c51199OmUA00 == null) {
                        c51199OmUA00 = qze.A00(extensionRegistry);
                    }
                    if (!qze.A01(message, c51199OmUA00, 0)) {
                    }
                }
            } finally {
                for (int i15 = this.A00; i15 < this.A03; i15++) {
                    C51188OmG.A02.A09(extensionRegistry, AbstractC50864Ofz.A0P(this.A06, this.A07[i15]));
                }
                if (c51199OmUA00 != null) {
                    ((AbstractC51181Om7) extensionRegistry).unknownFields = c51199OmUA00;
                }
            }
        }
    }

    @Override // p000X.InterfaceC55989Rtq
    public AbstractC51181Om7 BlI() {
        return (AbstractC51181Om7) ((AbstractC51181Om7) this.A05).dynamicMethod(PdU.NEW_MUTABLE_INSTANCE, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017e  */
    @Override // p000X.InterfaceC55989Rtq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DMd(C51205Omf c51205Omf, Object obj) throws IOException {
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
        int[] iArr = this.A06;
        int length = iArr.length;
        Unsafe unsafe = A0E;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int i5 = iArr[i4 + 1];
            int i6 = iArr[i4];
            int i7 = (267386880 & i5) >>> 20;
            if (i7 <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & 1048575;
                if (i9 != i2) {
                    i3 = i9 == 1048575 ? 0 : unsafe.getInt(obj, i9);
                    i2 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = i5 & 1048575;
            switch (i7) {
                case 0:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0B(i6, Double.doubleToRawLongBits(C51188OmG.A02.A03(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A08(i6, Float.floatToRawIntBits(C51188OmG.A02.A04(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0C(i6, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0C(i6, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A09(i6, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0B(i6, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A08(i6, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0D(i6, C51188OmG.A02.A0L(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (A0D(obj, i4, i2, i3, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            CodedOutputStream codedOutputStream = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream, i6);
                            codedOutputStream.A0H((String) object);
                            break;
                        } else {
                            CodedOutputStream codedOutputStream2 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream2, i6);
                            codedOutputStream2.A0G((AbstractC51192OmL) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (A0D(obj, i4, i2, i3, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        InterfaceC55989Rtq interfaceC55989RtqA02 = A02(i4);
                        CodedOutputStream codedOutputStream3 = c51205Omf.A00;
                        MessageLite messageLite = (MessageLite) object2;
                        AbstractC51206Omg.A05(codedOutputStream3, i6);
                        codedOutputStream3.A05(((AbstractC51180Om6) messageLite).A09(interfaceC55989RtqA02));
                        interfaceC55989RtqA02.DMd(codedOutputStream3.A00, messageLite);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (A0D(obj, i4, i2, i3, i)) {
                        AbstractC51192OmL abstractC51192OmL = (AbstractC51192OmL) unsafe.getObject(obj, j);
                        CodedOutputStream codedOutputStream4 = c51205Omf.A00;
                        codedOutputStream4.A05((i6 << 3) | 2);
                        codedOutputStream4.A0G(abstractC51192OmL);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0A(i6, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A09(i6, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A08(i6, unsafe.getInt(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0B(i6, unsafe.getLong(obj, j));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (A0D(obj, i4, i2, i3, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        c51205Omf.A00.A0A(i6, (i10 >> 31) ^ (i10 << 1));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (A0D(obj, i4, i2, i3, i)) {
                        c51205Omf.A00.A0C(i6, AbstractC50864Ofz.A0L(unsafe.getLong(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (A0D(obj, i4, i2, i3, i)) {
                        A08(c51205Omf, A02(i4), unsafe.getObject(obj, j), i6);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    z = false;
                    int i11 = iArr[i4];
                    list = (List) unsafe.getObject(obj, j);
                    QZE qze = AbstractC54028QmY.A01;
                    if (list != null || list.isEmpty()) {
                        break;
                    } else {
                        int i12 = 0;
                        if (z) {
                            CodedOutputStream codedOutputStream5 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream5, i11);
                            int i13 = 0;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                list.get(i14);
                                i13 += 8;
                            }
                            codedOutputStream5.A05(i13);
                            while (i12 < list.size()) {
                                codedOutputStream5.A0E(AbstractC50865Og0.A0I(list, i12));
                                i12++;
                            }
                            break;
                        } else {
                            while (i12 < list.size()) {
                                c51205Omf.A00.A0B(i11, AbstractC50865Og0.A0I(list, i12));
                                i12++;
                            }
                            break;
                        }
                    }
                    break;
                case 19:
                    z2 = false;
                    int i15 = iArr[i4];
                    list2 = (List) unsafe.getObject(obj, j);
                    QZE qze2 = AbstractC54028QmY.A01;
                    if (list2 != null || list2.isEmpty()) {
                        break;
                    } else {
                        int i16 = 0;
                        if (z2) {
                            CodedOutputStream codedOutputStream6 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream6, i15);
                            int i17 = 0;
                            for (int i18 = 0; i18 < list2.size(); i18++) {
                                list2.get(i18);
                                i17 += 4;
                            }
                            codedOutputStream6.A05(i17);
                            while (i16 < list2.size()) {
                                codedOutputStream6.A04(Float.floatToRawIntBits(AbstractC50864Ofz.A02(list2, i16)));
                                i16++;
                            }
                            break;
                        } else {
                            while (i16 < list2.size()) {
                                c51205Omf.A00.A08(i15, Float.floatToRawIntBits(AbstractC50864Ofz.A02(list2, i16)));
                                i16++;
                            }
                            break;
                        }
                    }
                    break;
                case 20:
                    z3 = false;
                    int i19 = iArr[i4];
                    list3 = (List) unsafe.getObject(obj, j);
                    QZE qze3 = AbstractC54028QmY.A01;
                    if (list3 != null || list3.isEmpty()) {
                        break;
                    } else {
                        int i20 = 0;
                        if (z3) {
                            CodedOutputStream codedOutputStream7 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream7, i19);
                            int iA02 = 0;
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                iA02 += CodedOutputStream.A02(ECI.A08(list3, i21));
                            }
                            codedOutputStream7.A05(iA02);
                            while (i20 < list3.size()) {
                                codedOutputStream7.A0F(ECI.A08(list3, i20));
                                i20++;
                            }
                            break;
                        } else {
                            while (i20 < list3.size()) {
                                c51205Omf.A00.A0C(i19, ECI.A08(list3, i20));
                                i20++;
                            }
                            break;
                        }
                    }
                    break;
                case 21:
                    z4 = false;
                    int i22 = iArr[i4];
                    list4 = (List) unsafe.getObject(obj, j);
                    QZE qze4 = AbstractC54028QmY.A01;
                    if (list4 != null || list4.isEmpty()) {
                        break;
                    } else {
                        int i23 = 0;
                        if (z4) {
                            CodedOutputStream codedOutputStream8 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream8, i22);
                            int iA022 = 0;
                            for (int i24 = 0; i24 < list4.size(); i24++) {
                                iA022 += CodedOutputStream.A02(ECI.A08(list4, i24));
                            }
                            codedOutputStream8.A05(iA022);
                            while (i23 < list4.size()) {
                                codedOutputStream8.A0F(ECI.A08(list4, i23));
                                i23++;
                            }
                            break;
                        } else {
                            while (i23 < list4.size()) {
                                c51205Omf.A00.A0C(i22, ECI.A08(list4, i23));
                                i23++;
                            }
                            break;
                        }
                    }
                    break;
                case 22:
                    z5 = false;
                    int i25 = iArr[i4];
                    list5 = (List) unsafe.getObject(obj, j);
                    QZE qze5 = AbstractC54028QmY.A01;
                    if (list5 != null || list5.isEmpty()) {
                        break;
                    } else {
                        int i26 = 0;
                        if (z5) {
                            CodedOutputStream codedOutputStream9 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream9, i25);
                            int iA01 = 0;
                            for (int i27 = 0; i27 < list5.size(); i27++) {
                                int iA06 = AbstractC93754aD.A06(list5, i27);
                                iA01 += iA06 >= 0 ? CodedOutputStream.A01(iA06) : 10;
                            }
                            codedOutputStream9.A05(iA01);
                            while (i26 < list5.size()) {
                                int iA062 = AbstractC93754aD.A06(list5, i26);
                                if (iA062 >= 0) {
                                    codedOutputStream9.A05(iA062);
                                } else {
                                    codedOutputStream9.A0F(iA062);
                                }
                                i26++;
                            }
                            break;
                        } else {
                            while (i26 < list5.size()) {
                                c51205Omf.A00.A09(i25, AbstractC93754aD.A06(list5, i26));
                                i26++;
                            }
                            break;
                        }
                    }
                case 23:
                    z6 = false;
                    int i28 = iArr[i4];
                    list6 = (List) unsafe.getObject(obj, j);
                    QZE qze6 = AbstractC54028QmY.A01;
                    if (list6 != null || list6.isEmpty()) {
                        break;
                    } else {
                        int i29 = 0;
                        if (z6) {
                            CodedOutputStream codedOutputStream10 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream10, i28);
                            int i30 = 0;
                            for (int i31 = 0; i31 < list6.size(); i31++) {
                                list6.get(i31);
                                i30 += 8;
                            }
                            codedOutputStream10.A05(i30);
                            while (i29 < list6.size()) {
                                codedOutputStream10.A0E(ECI.A08(list6, i29));
                                i29++;
                            }
                            break;
                        } else {
                            while (i29 < list6.size()) {
                                c51205Omf.A00.A0B(i28, ECI.A08(list6, i29));
                                i29++;
                            }
                            break;
                        }
                    }
                    break;
                case 24:
                    int i32 = iArr[i4];
                    List list7 = (List) unsafe.getObject(obj, j);
                    QZE qze7 = AbstractC54028QmY.A01;
                    if (list7 != null && !list7.isEmpty()) {
                        for (int i33 = 0; i33 < list7.size(); i33++) {
                            c51205Omf.A00.A08(i32, AbstractC93754aD.A06(list7, i33));
                        }
                        break;
                    } else {
                        break;
                    }
                case 25:
                    int i34 = iArr[i4];
                    List list8 = (List) unsafe.getObject(obj, j);
                    QZE qze8 = AbstractC54028QmY.A01;
                    if (list8 != null && !list8.isEmpty()) {
                        for (int i35 = 0; i35 < list8.size(); i35++) {
                            c51205Omf.A00.A0D(i34, AnonymousClass001.A1U(list8.get(i35)));
                        }
                        break;
                    } else {
                        break;
                    }
                case 26:
                    int i36 = iArr[i4];
                    List list9 = (List) unsafe.getObject(obj, j);
                    QZE qze9 = AbstractC54028QmY.A01;
                    if (list9 != null && !list9.isEmpty()) {
                        int i37 = 0;
                        if (list9 instanceof InterfaceC56205Ry6) {
                            InterfaceC56205Ry6 interfaceC56205Ry6 = (InterfaceC56205Ry6) list9;
                            while (i37 < list9.size()) {
                                Object objB8U = interfaceC56205Ry6.B8U(i37);
                                boolean z7 = objB8U instanceof String;
                                CodedOutputStream codedOutputStream11 = c51205Omf.A00;
                                if (z7) {
                                    AbstractC51206Omg.A05(codedOutputStream11, i36);
                                    codedOutputStream11.A0H((String) objB8U);
                                } else {
                                    AbstractC51206Omg.A05(codedOutputStream11, i36);
                                    codedOutputStream11.A0G((AbstractC51192OmL) objB8U);
                                }
                                i37++;
                            }
                            break;
                        } else {
                            while (i37 < list9.size()) {
                                CodedOutputStream codedOutputStream12 = c51205Omf.A00;
                                String strA0w = C18N.A0w(list9, i37);
                                AbstractC51206Omg.A05(codedOutputStream12, i36);
                                codedOutputStream12.A0H(strA0w);
                                i37++;
                            }
                            break;
                        }
                    } else {
                        break;
                    }
                case 27:
                    int i38 = iArr[i4];
                    List list10 = (List) unsafe.getObject(obj, j);
                    InterfaceC55989Rtq interfaceC55989RtqA022 = A02(i4);
                    QZE qze10 = AbstractC54028QmY.A01;
                    if (list10 != null && !list10.isEmpty()) {
                        for (int i39 = 0; i39 < list10.size(); i39++) {
                            Object obj2 = list10.get(i39);
                            CodedOutputStream codedOutputStream13 = c51205Omf.A00;
                            MessageLite messageLite2 = (MessageLite) obj2;
                            AbstractC51206Omg.A05(codedOutputStream13, i38);
                            codedOutputStream13.A05(((AbstractC51180Om6) messageLite2).A09(interfaceC55989RtqA022));
                            interfaceC55989RtqA022.DMd(codedOutputStream13.A00, messageLite2);
                        }
                        break;
                    } else {
                        break;
                    }
                case 28:
                    int i40 = iArr[i4];
                    List list11 = (List) unsafe.getObject(obj, j);
                    QZE qze11 = AbstractC54028QmY.A01;
                    if (list11 != null && !list11.isEmpty()) {
                        for (int i41 = 0; i41 < list11.size(); i41++) {
                            CodedOutputStream codedOutputStream14 = c51205Omf.A00;
                            AbstractC51192OmL abstractC51192OmL2 = (AbstractC51192OmL) list11.get(i41);
                            AbstractC51206Omg.A05(codedOutputStream14, i40);
                            codedOutputStream14.A0G(abstractC51192OmL2);
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 29:
                    int i42 = iArr[i4];
                    List list12 = (List) unsafe.getObject(obj, j);
                    QZE qze12 = AbstractC54028QmY.A01;
                    if (list12 != null && !list12.isEmpty()) {
                        for (int i43 = 0; i43 < list12.size(); i43++) {
                            c51205Omf.A00.A0A(i42, AbstractC93754aD.A06(list12, i43));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 30:
                    int i44 = iArr[i4];
                    List list13 = (List) unsafe.getObject(obj, j);
                    QZE qze13 = AbstractC54028QmY.A01;
                    if (list13 != null && !list13.isEmpty()) {
                        for (int i45 = 0; i45 < list13.size(); i45++) {
                            c51205Omf.A00.A09(i44, AbstractC93754aD.A06(list13, i45));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 31:
                    int i46 = iArr[i4];
                    List list14 = (List) unsafe.getObject(obj, j);
                    QZE qze14 = AbstractC54028QmY.A01;
                    if (list14 != null && !list14.isEmpty()) {
                        for (int i47 = 0; i47 < list14.size(); i47++) {
                            c51205Omf.A00.A08(i46, AbstractC93754aD.A06(list14, i47));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 32:
                    int i48 = iArr[i4];
                    List list15 = (List) unsafe.getObject(obj, j);
                    QZE qze15 = AbstractC54028QmY.A01;
                    if (list15 != null && !list15.isEmpty()) {
                        for (int i49 = 0; i49 < list15.size(); i49++) {
                            c51205Omf.A00.A0B(i48, ECI.A08(list15, i49));
                        }
                        break;
                    } else {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    int i50 = iArr[i4];
                    List list16 = (List) unsafe.getObject(obj, j);
                    QZE qze16 = AbstractC54028QmY.A01;
                    if (list16 != null && !list16.isEmpty()) {
                        for (int i51 = 0; i51 < list16.size(); i51++) {
                            c51205Omf.A00.A0A(i50, AbstractC50865Og0.A0E(list16, i51));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 34:
                    int i52 = iArr[i4];
                    List list17 = (List) unsafe.getObject(obj, j);
                    QZE qze17 = AbstractC54028QmY.A01;
                    if (list17 != null && !list17.isEmpty()) {
                        for (int i53 = 0; i53 < list17.size(); i53++) {
                            c51205Omf.A00.A0C(i52, AbstractC50865Og0.A0J(list17, i53));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    z = true;
                    int i112 = iArr[i4];
                    list = (List) unsafe.getObject(obj, j);
                    QZE qze18 = AbstractC54028QmY.A01;
                    if (list != null) {
                        break;
                    }
                case 36:
                    z2 = true;
                    int i152 = iArr[i4];
                    list2 = (List) unsafe.getObject(obj, j);
                    QZE qze22 = AbstractC54028QmY.A01;
                    if (list2 != null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    z3 = true;
                    int i192 = iArr[i4];
                    list3 = (List) unsafe.getObject(obj, j);
                    QZE qze32 = AbstractC54028QmY.A01;
                    if (list3 != null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    z4 = true;
                    int i222 = iArr[i4];
                    list4 = (List) unsafe.getObject(obj, j);
                    QZE qze42 = AbstractC54028QmY.A01;
                    if (list4 != null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    z5 = true;
                    int i252 = iArr[i4];
                    list5 = (List) unsafe.getObject(obj, j);
                    QZE qze52 = AbstractC54028QmY.A01;
                    if (list5 != null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    z6 = true;
                    int i282 = iArr[i4];
                    list6 = (List) unsafe.getObject(obj, j);
                    QZE qze62 = AbstractC54028QmY.A01;
                    if (list6 != null) {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    int i54 = iArr[i4];
                    List list18 = (List) unsafe.getObject(obj, j);
                    QZE qze19 = AbstractC54028QmY.A01;
                    if (list18 != null && !list18.isEmpty()) {
                        CodedOutputStream codedOutputStream15 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream15, i54);
                        int i55 = 0;
                        for (int i56 = 0; i56 < list18.size(); i56++) {
                            list18.get(i56);
                            i55 += 4;
                        }
                        codedOutputStream15.A05(i55);
                        for (int i57 = 0; i57 < list18.size(); i57++) {
                            codedOutputStream15.A04(AbstractC93754aD.A06(list18, i57));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    int i58 = iArr[i4];
                    List list19 = (List) unsafe.getObject(obj, j);
                    QZE qze20 = AbstractC54028QmY.A01;
                    if (list19 != null && !list19.isEmpty()) {
                        CodedOutputStream codedOutputStream16 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream16, i58);
                        int i59 = 0;
                        for (int i60 = 0; i60 < list19.size(); i60++) {
                            list19.get(i60);
                            i59++;
                        }
                        codedOutputStream16.A05(i59);
                        for (int i61 = 0; i61 < list19.size(); i61++) {
                            codedOutputStream16.A03(AnonymousClass001.A1U(list19.get(i61)) ? (byte) 1 : (byte) 0);
                        }
                        break;
                    } else {
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    int i62 = iArr[i4];
                    List list20 = (List) unsafe.getObject(obj, j);
                    QZE qze21 = AbstractC54028QmY.A01;
                    if (list20 != null && !list20.isEmpty()) {
                        CodedOutputStream codedOutputStream17 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream17, i62);
                        int iA012 = 0;
                        for (int i63 = 0; i63 < list20.size(); i63++) {
                            iA012 += CodedOutputStream.A01(AbstractC93754aD.A06(list20, i63));
                        }
                        codedOutputStream17.A05(iA012);
                        for (int i64 = 0; i64 < list20.size(); i64++) {
                            codedOutputStream17.A05(AbstractC93754aD.A06(list20, i64));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case 44:
                    int i65 = iArr[i4];
                    List list21 = (List) unsafe.getObject(obj, j);
                    QZE qze23 = AbstractC54028QmY.A01;
                    if (list21 != null && !list21.isEmpty()) {
                        CodedOutputStream codedOutputStream18 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream18, i65);
                        int iA013 = 0;
                        for (int i66 = 0; i66 < list21.size(); i66++) {
                            int iA063 = AbstractC93754aD.A06(list21, i66);
                            iA013 += iA063 >= 0 ? CodedOutputStream.A01(iA063) : 10;
                        }
                        codedOutputStream18.A05(iA013);
                        for (int i67 = 0; i67 < list21.size(); i67++) {
                            int iA064 = AbstractC93754aD.A06(list21, i67);
                            if (iA064 >= 0) {
                                codedOutputStream18.A05(iA064);
                            } else {
                                codedOutputStream18.A0F(iA064);
                            }
                        }
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int i68 = iArr[i4];
                    List list22 = (List) unsafe.getObject(obj, j);
                    QZE qze24 = AbstractC54028QmY.A01;
                    if (list22 != null && !list22.isEmpty()) {
                        CodedOutputStream codedOutputStream19 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream19, i68);
                        int i69 = 0;
                        for (int i70 = 0; i70 < list22.size(); i70++) {
                            list22.get(i70);
                            i69 += 4;
                        }
                        codedOutputStream19.A05(i69);
                        for (int i71 = 0; i71 < list22.size(); i71++) {
                            codedOutputStream19.A04(AbstractC93754aD.A06(list22, i71));
                        }
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int i72 = iArr[i4];
                    List list23 = (List) unsafe.getObject(obj, j);
                    QZE qze25 = AbstractC54028QmY.A01;
                    if (list23 != null && !list23.isEmpty()) {
                        CodedOutputStream codedOutputStream20 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream20, i72);
                        int i73 = 0;
                        for (int i74 = 0; i74 < list23.size(); i74++) {
                            list23.get(i74);
                            i73 += 8;
                        }
                        codedOutputStream20.A05(i73);
                        for (int i75 = 0; i75 < list23.size(); i75++) {
                            codedOutputStream20.A0E(ECI.A08(list23, i75));
                        }
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int i76 = iArr[i4];
                    List list24 = (List) unsafe.getObject(obj, j);
                    QZE qze26 = AbstractC54028QmY.A01;
                    if (list24 != null && !list24.isEmpty()) {
                        CodedOutputStream codedOutputStream21 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream21, i76);
                        int iA014 = 0;
                        for (int i77 = 0; i77 < list24.size(); i77++) {
                            iA014 += CodedOutputStream.A01(AbstractC50865Og0.A0E(list24, i77));
                        }
                        codedOutputStream21.A05(iA014);
                        for (int i78 = 0; i78 < list24.size(); i78++) {
                            codedOutputStream21.A05(AbstractC50865Og0.A0E(list24, i78));
                        }
                        break;
                    } else {
                        break;
                    }
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    int i79 = iArr[i4];
                    List list25 = (List) unsafe.getObject(obj, j);
                    QZE qze27 = AbstractC54028QmY.A01;
                    if (list25 != null && !list25.isEmpty()) {
                        CodedOutputStream codedOutputStream22 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream22, i79);
                        int iA023 = 0;
                        for (int i80 = 0; i80 < list25.size(); i80++) {
                            iA023 += CodedOutputStream.A02(AbstractC50865Og0.A0J(list25, i80));
                        }
                        codedOutputStream22.A05(iA023);
                        for (int i81 = 0; i81 < list25.size(); i81++) {
                            codedOutputStream22.A0F(AbstractC50865Og0.A0J(list25, i81));
                        }
                        break;
                    } else {
                        break;
                    }
                case 49:
                    int i82 = iArr[i4];
                    List list26 = (List) unsafe.getObject(obj, j);
                    InterfaceC55989Rtq interfaceC55989RtqA023 = A02(i4);
                    QZE qze28 = AbstractC54028QmY.A01;
                    if (list26 != null && !list26.isEmpty()) {
                        for (int i83 = 0; i83 < list26.size(); i83++) {
                            A08(c51205Omf, interfaceC55989RtqA023, list26.get(i83), i82);
                        }
                        break;
                    } else {
                        break;
                    }
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        C52615PqM c52615PqM = ((QJ9) this.A08[(i4 / 3) * 2]).A00;
                        CodedOutputStream codedOutputStream23 = c51205Omf.A00;
                        Iterator itA10 = AnonymousClass001.A10((AbstractMap) object3);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AbstractC51206Omg.A05(codedOutputStream23, i6);
                            codedOutputStream23.A05(Qm1.A00(c52615PqM.A00, entryA13.getKey()) + Qm1.A00(c52615PqM.A01, entryA13.getValue()));
                            Object key = entryA13.getKey();
                            Object value = entryA13.getValue();
                            Qm1.A02(codedOutputStream23, c52615PqM.A00, key, 1);
                            Qm1.A02(codedOutputStream23, c52615PqM.A01, value, 2);
                        }
                        break;
                    } else {
                        break;
                    }
                case 51:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A0B(i6, Double.doubleToRawLongBits(AbstractC50863Ofy.A01(AbstractC51184OmA.A00(obj, j))));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A08(i6, Float.floatToRawIntBits(C18N.A00(AbstractC51184OmA.A00(obj, j))));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A0C(i6, AnonymousClass001.A07(AbstractC51184OmA.A00(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (!A0C(obj, i6, i4)) {
                        break;
                    }
                    break;
                case 55:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A09(i6, AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A0B(i6, AnonymousClass001.A07(AbstractC51184OmA.A00(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A08(i6, AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A0D(i6, AnonymousClass001.A1U(AbstractC51184OmA.A00(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (A0C(obj, i6, i4)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            CodedOutputStream codedOutputStream24 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream24, i6);
                            codedOutputStream24.A0H((String) object4);
                            break;
                        } else {
                            CodedOutputStream codedOutputStream25 = c51205Omf.A00;
                            AbstractC51206Omg.A05(codedOutputStream25, i6);
                            codedOutputStream25.A0G((AbstractC51192OmL) object4);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (A0C(obj, i6, i4)) {
                        Object object5 = unsafe.getObject(obj, j);
                        InterfaceC55989Rtq interfaceC55989RtqA024 = A02(i4);
                        CodedOutputStream codedOutputStream26 = c51205Omf.A00;
                        MessageLite messageLite3 = (MessageLite) object5;
                        AbstractC51206Omg.A05(codedOutputStream26, i6);
                        codedOutputStream26.A05(((AbstractC51180Om6) messageLite3).A09(interfaceC55989RtqA024));
                        interfaceC55989RtqA024.DMd(codedOutputStream26.A00, messageLite3);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A0C(obj, i6, i4)) {
                        AbstractC51192OmL abstractC51192OmL3 = (AbstractC51192OmL) unsafe.getObject(obj, j);
                        CodedOutputStream codedOutputStream27 = c51205Omf.A00;
                        AbstractC51206Omg.A05(codedOutputStream27, i6);
                        codedOutputStream27.A0G(abstractC51192OmL3);
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A0A(i6, AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    if (!A0C(obj, i6, i4)) {
                        break;
                    }
                    break;
                case 64:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A08(i6, AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j)));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (!A0C(obj, i6, i4)) {
                        break;
                    }
                    break;
                case 66:
                    if (A0C(obj, i6, i4)) {
                        int iA015 = AnonymousClass001.A01(AbstractC51184OmA.A00(obj, j));
                        c51205Omf.A00.A0A(i6, (iA015 >> 31) ^ (iA015 << 1));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A0C(obj, i6, i4)) {
                        c51205Omf.A00.A0C(i6, AbstractC50864Ofz.A0L(AnonymousClass001.A07(AbstractC51184OmA.A00(obj, j))));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A0C(obj, i6, i4)) {
                        A08(c51205Omf, A02(i4), unsafe.getObject(obj, j), i6);
                        break;
                    } else {
                        break;
                    }
            }
        }
        C51199OmU c51199OmU = ((AbstractC51181Om7) obj).unknownFields;
        if (c51199OmU.A00 != 0) {
            c51199OmU.A03(c51205Omf);
        }
    }
}

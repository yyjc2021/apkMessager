package p000X;

import com.google.repack.protobuf.CodedOutputStream;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.QmY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54028QmY {
    public static final QZE A00;
    public static final QZE A01;
    public static final Class A02;

    static {
        Class<?> cls;
        Class<?> cls2;
        try {
            cls = Class.forName("com.google.repack.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        A02 = cls;
        try {
            cls2 = Class.forName("com.google.repack.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
        }
        QZE qze = cls2 != null ? (QZE) AbstractC50864Ofz.A0u(cls2) : null;
        A00 = qze;
        A01 = new QZE();
    }

    public static int A00(List list) {
        int iA01;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof PTL) {
            PTL ptl = (PTL) list;
            iA01 = 0;
            while (i < size) {
                PTL.A00(ptl, i);
                int i2 = ptl.A01[i];
                boolean z = CodedOutputStream.A02;
                iA01 += i2 >= 0 ? CodedOutputStream.A01(i2) : 10;
                i++;
            }
        } else {
            iA01 = 0;
            while (i < size) {
                int iA06 = AbstractC93754aD.A06(list, i);
                boolean z2 = CodedOutputStream.A02;
                iA01 += iA06 >= 0 ? CodedOutputStream.A01(iA06) : 10;
                i++;
            }
        }
        return iA01;
    }

    public static int A01(List list) {
        int iA01;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof PTL) {
            PTL ptl = (PTL) list;
            iA01 = 0;
            while (i < size) {
                PTL.A00(ptl, i);
                int i2 = ptl.A01[i];
                boolean z = CodedOutputStream.A02;
                iA01 += i2 >= 0 ? CodedOutputStream.A01(i2) : 10;
                i++;
            }
        } else {
            iA01 = 0;
            while (i < size) {
                int iA06 = AbstractC93754aD.A06(list, i);
                boolean z2 = CodedOutputStream.A02;
                iA01 += iA06 >= 0 ? CodedOutputStream.A01(iA06) : 10;
                i++;
            }
        }
        return iA01;
    }

    public static int A02(List list) {
        int iA01;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof PTL) {
            PTL ptl = (PTL) list;
            iA01 = 0;
            while (i < size) {
                PTL.A00(ptl, i);
                int i2 = ptl.A01[i];
                iA01 += CodedOutputStream.A01((i2 >> 31) ^ (i2 << 1));
                i++;
            }
        } else {
            iA01 = 0;
            while (i < size) {
                iA01 += CodedOutputStream.A01(AbstractC50865Og0.A0E(list, i));
                i++;
            }
        }
        return iA01;
    }

    public static int A03(List list) {
        int iA01;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof PTL) {
            PTL ptl = (PTL) list;
            iA01 = 0;
            while (i < size) {
                PTL.A00(ptl, i);
                iA01 += CodedOutputStream.A01(ptl.A01[i]);
                i++;
            }
        } else {
            iA01 = 0;
            while (i < size) {
                iA01 += CodedOutputStream.A01(AbstractC93754aD.A06(list, i));
                i++;
            }
        }
        return iA01;
    }

    public static void A04(Object obj, Object obj2) {
        AbstractC51181Om7 abstractC51181Om7 = (AbstractC51181Om7) obj;
        C51199OmU c51199OmU = abstractC51181Om7.unknownFields;
        C51199OmU c51199OmU2 = ((AbstractC51181Om7) obj2).unknownFields;
        C51199OmU c51199OmU3 = C51199OmU.A05;
        if (!c51199OmU3.equals(c51199OmU2)) {
            if (c51199OmU3.equals(c51199OmU)) {
                int i = c51199OmU.A00 + c51199OmU2.A00;
                int[] iArrCopyOf = Arrays.copyOf(c51199OmU.A03, i);
                System.arraycopy(c51199OmU2.A03, 0, iArrCopyOf, c51199OmU.A00, c51199OmU2.A00);
                Object[] objArrCopyOf = Arrays.copyOf(c51199OmU.A04, i);
                System.arraycopy(c51199OmU2.A04, 0, objArrCopyOf, c51199OmU.A00, c51199OmU2.A00);
                c51199OmU = new C51199OmU();
                c51199OmU.A01 = -1;
                c51199OmU.A00 = i;
                c51199OmU.A03 = iArrCopyOf;
                c51199OmU.A04 = objArrCopyOf;
                c51199OmU.A02 = true;
            } else if (!c51199OmU2.equals(c51199OmU3)) {
                if (!c51199OmU.A02) {
                    throw AnonymousClass001.A0p();
                }
                int i2 = c51199OmU.A00 + c51199OmU2.A00;
                C51199OmU.A00(c51199OmU, i2);
                System.arraycopy(c51199OmU2.A03, 0, c51199OmU.A03, c51199OmU.A00, c51199OmU2.A00);
                System.arraycopy(c51199OmU2.A04, 0, c51199OmU.A04, c51199OmU.A00, c51199OmU2.A00);
                c51199OmU.A00 = i2;
            }
        }
        abstractC51181Om7.unknownFields = c51199OmU;
    }
}

package p000X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.Qh9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53843Qh9 {
    public static final QZD A00;
    public static final QZD A01;
    public static final Class A02;

    static {
        Class<?> cls;
        Class<?> cls2;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        A02 = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
        }
        QZD qzd = cls2 != null ? (QZD) AbstractC50864Ofz.A0u(cls2) : null;
        A00 = qzd;
        A01 = new QZD();
    }

    public static Object A00(InterfaceC55759Ro3 containerMessage, QZD number, Object enumList, Object enumVerifier, List unknownFields, int unknownFieldSchema) {
        if (containerMessage != null) {
            if (unknownFields instanceof RandomAccess) {
                int size = unknownFields.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    Number number2 = (Number) unknownFields.get(i2);
                    int iIntValue = number2.intValue();
                    if (containerMessage.BYI(iIntValue)) {
                        if (i2 != i) {
                            unknownFields.set(i, number2);
                        }
                        i++;
                    } else {
                        if (enumVerifier == null) {
                            enumVerifier = number.A00(enumList);
                        }
                        ((C53935QjF) enumVerifier).A02(unknownFieldSchema << 3, Long.valueOf(iIntValue));
                    }
                }
                if (i != size) {
                    unknownFields.subList(i, size).clear();
                    return enumVerifier;
                }
            } else {
                Iterator it = unknownFields.iterator();
                while (it.hasNext()) {
                    int iA08 = C18P.A08(it);
                    if (!containerMessage.BYI(iA08)) {
                        if (enumVerifier == null) {
                            enumVerifier = number.A00(enumList);
                        }
                        ((C53935QjF) enumVerifier).A02(unknownFieldSchema << 3, Long.valueOf(iA08));
                        it.remove();
                    }
                }
            }
        }
        return enumVerifier;
    }

    public static void A01(Object obj, Object obj2) {
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) obj;
        C53935QjF c53935QjF = abstractC51992PRh.A01;
        C53935QjF c53935QjF2 = ((AbstractC51992PRh) obj2).A01;
        C53935QjF c53935QjF3 = C53935QjF.A05;
        if (!c53935QjF3.equals(c53935QjF2)) {
            if (c53935QjF3.equals(c53935QjF)) {
                int i = c53935QjF.A00 + c53935QjF2.A00;
                int[] iArrCopyOf = Arrays.copyOf(c53935QjF.A03, i);
                System.arraycopy(c53935QjF2.A03, 0, iArrCopyOf, c53935QjF.A00, c53935QjF2.A00);
                Object[] objArrCopyOf = Arrays.copyOf(c53935QjF.A04, i);
                System.arraycopy(c53935QjF2.A04, 0, objArrCopyOf, c53935QjF.A00, c53935QjF2.A00);
                c53935QjF = new C53935QjF();
                c53935QjF.A01 = -1;
                c53935QjF.A00 = i;
                c53935QjF.A03 = iArrCopyOf;
                c53935QjF.A04 = objArrCopyOf;
                c53935QjF.A02 = true;
            } else if (!c53935QjF2.equals(c53935QjF3)) {
                if (!c53935QjF.A02) {
                    throw AnonymousClass001.A0p();
                }
                int i2 = c53935QjF.A00 + c53935QjF2.A00;
                C53935QjF.A00(c53935QjF, i2);
                System.arraycopy(c53935QjF2.A03, 0, c53935QjF.A03, c53935QjF.A00, c53935QjF2.A00);
                System.arraycopy(c53935QjF2.A04, 0, c53935QjF.A04, c53935QjF.A00, c53935QjF2.A00);
                c53935QjF.A00 = i2;
            }
        }
        abstractC51992PRh.A01 = c53935QjF;
    }
}

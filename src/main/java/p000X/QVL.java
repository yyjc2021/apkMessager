package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public abstract class QVL {
    public static final QZC A00;
    public static final QZC A01;
    public static final Class A02;

    static {
        Class<?> cls;
        Class<?> cls2;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        A02 = cls;
        try {
            cls2 = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
        }
        QZC qzc = cls2 != null ? (QZC) AbstractC50864Ofz.A0u(cls2) : null;
        A00 = qzc;
        A01 = new QZC();
    }

    public static void A00(Object obj, Object obj2) {
        PPK ppk = (PPK) obj;
        C53934QjE c53934QjE = ppk.unknownFields;
        C53934QjE c53934QjE2 = ((PPK) obj2).unknownFields;
        C53934QjE c53934QjE3 = C53934QjE.A05;
        if (!c53934QjE3.equals(c53934QjE2)) {
            if (c53934QjE3.equals(c53934QjE)) {
                int i = c53934QjE.A00 + c53934QjE2.A00;
                int[] iArrCopyOf = Arrays.copyOf(c53934QjE.A03, i);
                System.arraycopy(c53934QjE2.A03, 0, iArrCopyOf, c53934QjE.A00, c53934QjE2.A00);
                Object[] objArrCopyOf = Arrays.copyOf(c53934QjE.A04, i);
                System.arraycopy(c53934QjE2.A04, 0, objArrCopyOf, c53934QjE.A00, c53934QjE2.A00);
                c53934QjE = new C53934QjE();
                c53934QjE.A01 = -1;
                c53934QjE.A00 = i;
                c53934QjE.A03 = iArrCopyOf;
                c53934QjE.A04 = objArrCopyOf;
                c53934QjE.A02 = true;
            } else if (!c53934QjE2.equals(c53934QjE3)) {
                if (!c53934QjE.A02) {
                    throw AnonymousClass001.A0p();
                }
                int i2 = c53934QjE.A00 + c53934QjE2.A00;
                C53934QjE.A00(c53934QjE, i2);
                System.arraycopy(c53934QjE2.A03, 0, c53934QjE.A03, c53934QjE.A00, c53934QjE2.A00);
                System.arraycopy(c53934QjE2.A04, 0, c53934QjE.A04, c53934QjE.A00, c53934QjE2.A00);
                c53934QjE.A00 = i2;
            }
        }
        ppk.unknownFields = c53934QjE;
    }
}

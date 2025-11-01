package p000X;

import java.util.Arrays;

/* renamed from: X.QUn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53643QUn {
    public static final QTT A00;

    static {
        QYT qyt = QYT.A02;
        A00 = new QTT();
    }

    public static void A00(Object obj, Object obj2) {
        PMK pmk = (PMK) obj;
        C53993Qkp c53993Qkp = pmk.zzc;
        C53993Qkp c53993Qkp2 = ((PMK) obj2).zzc;
        C53993Qkp c53993Qkp3 = C53993Qkp.A04;
        if (!c53993Qkp3.equals(c53993Qkp2)) {
            if (c53993Qkp3.equals(c53993Qkp)) {
                int i = c53993Qkp.A00 + c53993Qkp2.A00;
                int[] iArrCopyOf = Arrays.copyOf(c53993Qkp.A02, i);
                System.arraycopy(c53993Qkp2.A02, 0, iArrCopyOf, c53993Qkp.A00, c53993Qkp2.A00);
                Object[] objArrCopyOf = Arrays.copyOf(c53993Qkp.A03, i);
                System.arraycopy(c53993Qkp2.A03, 0, objArrCopyOf, c53993Qkp.A00, c53993Qkp2.A00);
                c53993Qkp = new C53993Qkp();
                c53993Qkp.A00 = i;
                c53993Qkp.A02 = iArrCopyOf;
                c53993Qkp.A03 = objArrCopyOf;
                c53993Qkp.A01 = true;
            } else if (!c53993Qkp2.equals(c53993Qkp3)) {
                if (!c53993Qkp.A01) {
                    throw AnonymousClass001.A0p();
                }
                int i2 = c53993Qkp.A00 + c53993Qkp2.A00;
                C53993Qkp.A01(c53993Qkp, i2);
                System.arraycopy(c53993Qkp2.A02, 0, c53993Qkp.A02, c53993Qkp.A00, c53993Qkp2.A00);
                System.arraycopy(c53993Qkp2.A03, 0, c53993Qkp.A03, c53993Qkp.A00, c53993Qkp2.A00);
                c53993Qkp.A00 = i2;
            }
        }
        pmk.zzc = c53993Qkp;
    }
}

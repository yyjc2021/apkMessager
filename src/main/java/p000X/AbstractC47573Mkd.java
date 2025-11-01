package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Mkd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47573Mkd {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.magicwords.production.MagicWordsProductionKillSwitch");
            try {
                try {
                    C272118f.A01(67916);
                    if (C18N.A1X(C1CO.A0A(C1BN.A02()), 36315099539645882L)) {
                        boolean z = ((C1YA) C272118f.A01(67656)).A00() ? false : true;
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    } else {
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A01();
            }
        }
        return A01.booleanValue();
    }
}

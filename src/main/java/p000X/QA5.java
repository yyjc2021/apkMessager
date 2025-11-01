package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QA5 {
    public static PP7 A00(C53529QMu c53529QMu, Integer num, Integer num2) throws GeneralSecurityException {
        if (num2 == null) {
            throw AbstractC44810L6p.A0w("Key size is not set");
        }
        if (num == null) {
            throw AbstractC44810L6p.A0w("IV size is not set");
        }
        int iIntValue = num2.intValue();
        int iIntValue2 = num.intValue();
        PP7 pp7 = new PP7();
        pp7.A01 = iIntValue;
        pp7.A00 = iIntValue2;
        pp7.A02 = 16;
        pp7.A03 = c53529QMu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp7;
    }
}

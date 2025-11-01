package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QA7 {
    public static PP8 A00(C53530QMv c53530QMv, Integer num) throws GeneralSecurityException {
        if (num == null) {
            throw AbstractC44810L6p.A0w("Key size is not set");
        }
        int iIntValue = num.intValue();
        PP8 pp8 = new PP8();
        pp8.A01 = iIntValue;
        pp8.A00 = 12;
        pp8.A02 = 16;
        pp8.A03 = c53530QMv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp8;
    }
}

package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QAC {
    public static PPH A00(QN0 qn0, Integer num, Integer num2) throws GeneralSecurityException {
        if (num == null) {
            throw AbstractC44810L6p.A0w("key size not set");
        }
        if (num2 == null) {
            throw AbstractC44810L6p.A0w("tag size not set");
        }
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        PPH pph = new PPH();
        pph.A00 = iIntValue;
        pph.A01 = iIntValue2;
        pph.A02 = qn0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pph;
    }
}

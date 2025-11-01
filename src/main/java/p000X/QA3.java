package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QA3 {
    public static PPA A00(QN2 qn2, C53528QMt c53528QMt, Integer num, Integer num2, Integer num3, Integer num4) throws GeneralSecurityException {
        if (num == null) {
            throw AbstractC44810L6p.A0w("AES key size is not set");
        }
        if (num2 == null) {
            throw AbstractC44810L6p.A0w("HMAC key size is not set");
        }
        if (num3 == null) {
            throw AbstractC44810L6p.A0w("iv size is not set");
        }
        if (num4 == null) {
            throw AbstractC44810L6p.A0w("tag size is not set");
        }
        int iIntValue = num4.intValue();
        if (qn2 == QN2.A01) {
            if (iIntValue > 20) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", AnonymousClass001.A1Z(iIntValue));
            }
        } else if (qn2 == QN2.A02) {
            if (iIntValue > 28) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", AnonymousClass001.A1Z(iIntValue));
            }
        } else if (qn2 == QN2.A03) {
            if (iIntValue > 32) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", AnonymousClass001.A1Z(iIntValue));
            }
        } else if (qn2 == QN2.A04) {
            if (iIntValue > 48) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", AnonymousClass001.A1Z(iIntValue));
            }
        } else {
            if (qn2 != QN2.A05) {
                throw AbstractC44810L6p.A0w("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", AnonymousClass001.A1Z(iIntValue));
            }
        }
        int iIntValue2 = num.intValue();
        int iIntValue3 = num2.intValue();
        int iIntValue4 = num3.intValue();
        PPA ppa = new PPA();
        ppa.A00 = iIntValue2;
        ppa.A01 = iIntValue3;
        ppa.A02 = iIntValue4;
        ppa.A03 = iIntValue;
        ppa.A05 = c53528QMt;
        ppa.A04 = qn2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ppa;
    }
}

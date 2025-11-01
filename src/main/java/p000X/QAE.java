package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QAE {
    public static PPI A00(QN3 qn3, QN1 qn1, Integer num, Integer num2) throws GeneralSecurityException {
        if (num == null) {
            throw AbstractC44810L6p.A0w("key size is not set");
        }
        if (num2 == null) {
            throw AbstractC44810L6p.A0w("tag size is not set");
        }
        if (qn3 == null) {
            throw AbstractC44810L6p.A0w("hash type is not set");
        }
        if (qn1 == null) {
            throw AbstractC44810L6p.A0w("variant is not set");
        }
        int iIntValue = num.intValue();
        if (iIntValue < 16) {
            throw AbstractC50864Ofz.A1B("Invalid key size in bytes %d; must be at least 16 bytes", new Object[]{num});
        }
        int iIntValue2 = num2.intValue();
        if (iIntValue2 < 10) {
            throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; must be at least 10 bytes", AnonymousClass001.A1Z(iIntValue2));
        }
        if (qn3 == QN3.A01) {
            if (iIntValue2 > 20) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", AnonymousClass001.A1Z(iIntValue2));
            }
        } else if (qn3 == QN3.A02) {
            if (iIntValue2 > 28) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", AnonymousClass001.A1Z(iIntValue2));
            }
        } else if (qn3 == QN3.A03) {
            if (iIntValue2 > 32) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", AnonymousClass001.A1Z(iIntValue2));
            }
        } else if (qn3 == QN3.A04) {
            if (iIntValue2 > 48) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", AnonymousClass001.A1Z(iIntValue2));
            }
        } else {
            if (qn3 != QN3.A05) {
                throw AbstractC44810L6p.A0w("unknown hash type; must be SHA256, SHA384 or SHA512");
            }
            if (iIntValue2 > 64) {
                throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", AnonymousClass001.A1Z(iIntValue2));
            }
        }
        PPI ppi = new PPI();
        ppi.A00 = iIntValue;
        ppi.A01 = iIntValue2;
        ppi.A03 = qn1;
        ppi.A02 = qn3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ppi;
    }
}

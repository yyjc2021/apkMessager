package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PP2 extends AbstractC51928POp {
    public PP4 A00;
    public QRP A01;
    public QYJ A02;
    public Integer A03;

    public static PP2 A00(C53532QMx variant, QYJ secretBytes, Integer idRequirement) throws GeneralSecurityException {
        QRP qrpA0j;
        C53532QMx c53532QMx = C53532QMx.A02;
        if (variant != c53532QMx && idRequirement == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("For given Variant ");
            sbA0k.append(variant);
            throw AbstractC44810L6p.A0w(AnonymousClass001.A0e(" the value of idRequirement must be non-null", sbA0k));
        }
        if (variant == c53532QMx && idRequirement != null) {
            throw AbstractC44810L6p.A0w("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        int length = secretBytes.A00.A00.length;
        if (length != 32) {
            throw AbstractC50864Ofz.A19("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", length);
        }
        PP4 pp4 = new PP4();
        pp4.A00 = variant;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (variant == c53532QMx) {
            qrpA0j = QCG.A00;
        } else if (variant == C53532QMx.A01) {
            qrpA0j = AbstractC50864Ofz.A0i(idRequirement);
        } else {
            if (variant != C53532QMx.A03) {
                throw C18P.A0d(variant, "Unknown Variant: ", AnonymousClass001.A0k());
            }
            qrpA0j = AbstractC50864Ofz.A0j(idRequirement);
        }
        PP2 pp2 = new PP2();
        pp2.A00 = pp4;
        pp2.A02 = secretBytes;
        pp2.A01 = qrpA0j;
        pp2.A03 = idRequirement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp2;
    }
}

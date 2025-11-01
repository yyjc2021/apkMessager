package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PP3 extends AbstractC51928POp {
    public PP5 A00;
    public QRP A01;
    public QYJ A02;
    public Integer A03;

    public static PP3 A00(C53533QMy variant, QYJ secretBytes, Integer idRequirement) throws GeneralSecurityException {
        QRP qrpA0j;
        C53533QMy c53533QMy = C53533QMy.A02;
        if (variant != c53533QMy && idRequirement == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("For given Variant ");
            sbA0k.append(variant);
            throw AbstractC44810L6p.A0w(AnonymousClass001.A0e(" the value of idRequirement must be non-null", sbA0k));
        }
        if (variant == c53533QMy && idRequirement != null) {
            throw AbstractC44810L6p.A0w("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        int length = secretBytes.A00.A00.length;
        if (length != 32) {
            throw AbstractC50864Ofz.A19("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", length);
        }
        PP5 pp5 = new PP5();
        pp5.A00 = variant;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (variant == c53533QMy) {
            qrpA0j = QCG.A00;
        } else if (variant == C53533QMy.A01) {
            qrpA0j = AbstractC50864Ofz.A0i(idRequirement);
        } else {
            if (variant != C53533QMy.A03) {
                throw C18P.A0d(variant, "Unknown Variant: ", AnonymousClass001.A0k());
            }
            qrpA0j = AbstractC50864Ofz.A0j(idRequirement);
        }
        PP3 pp3 = new PP3();
        pp3.A00 = pp5;
        pp3.A02 = secretBytes;
        pp3.A01 = qrpA0j;
        pp3.A03 = idRequirement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp3;
    }
}

package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PP1 extends AbstractC51928POp {
    public PP9 A00;
    public QRP A01;
    public Integer A02;

    public static PP1 A00(PP9 parameters, Integer idRequirement) throws GeneralSecurityException {
        QRP qrpA0j;
        C53526QMr c53526QMr = parameters.A02;
        if (c53526QMr == C53526QMr.A01) {
            if (idRequirement != null) {
                throw AbstractC44810L6p.A0w("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            qrpA0j = QCG.A00;
        } else {
            if (c53526QMr != C53526QMr.A02) {
                throw AbstractC50865Og0.A14(c53526QMr, "Unknown Variant: ", AnonymousClass001.A0k());
            }
            if (idRequirement == null) {
                throw AbstractC44810L6p.A0w("For given Variant TINK the value of idRequirement must be non-null");
            }
            qrpA0j = AbstractC50864Ofz.A0j(idRequirement);
        }
        PP1 pp1 = new PP1();
        pp1.A00 = parameters;
        pp1.A01 = qrpA0j;
        pp1.A02 = idRequirement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp1;
    }
}

package p000X;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PP0 extends AbstractC51928POp {
    public PP6 A00;
    public QRP A01;
    public Integer A02;

    public static PP0 A00(PP6 parameters, Integer idRequirement) throws GeneralSecurityException {
        byte[] bArrArray;
        C53525QMq c53525QMq = parameters.A00;
        if (c53525QMq == C53525QMq.A02) {
            if (idRequirement == null) {
                throw AbstractC44810L6p.A0w("For given Variant TINK the value of idRequirement must be non-null");
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.put((byte) 1);
            byteBufferAllocate.putInt(idRequirement.intValue());
            bArrArray = byteBufferAllocate.array();
        } else {
            if (c53525QMq != C53525QMq.A01) {
                throw AbstractC50865Og0.A14(c53525QMq, "Unknown Variant: ", AnonymousClass001.A0k());
            }
            if (idRequirement != null) {
                throw AbstractC44810L6p.A0w("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            bArrArray = new byte[0];
        }
        QRP qrpA00 = QRP.A00(bArrArray);
        PP0 pp0 = new PP0();
        pp0.A00 = parameters;
        pp0.A01 = qrpA00;
        pp0.A02 = idRequirement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp0;
    }
}

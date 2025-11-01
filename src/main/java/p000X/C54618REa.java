package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* renamed from: X.REa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54618REa implements InterfaceC55751Rnv {
    public C51968PQd A00;
    public QRP A01;

    public static C54618REa A00(C51968PQd keyTemplate) throws GeneralSecurityException {
        String str = keyTemplate.typeUrl_;
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0M("Not a printable ASCII character: ", cCharAt));
            }
            bArr[i] = (byte) cCharAt;
        }
        QRP qrpA00 = QRP.A00(bArr);
        C54618REa c54618REa = new C54618REa();
        c54618REa.A00 = keyTemplate;
        c54618REa.A01 = qrpA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54618REa;
    }

    @Override // p000X.InterfaceC55751Rnv
    public QRP B2y() {
        return this.A01;
    }
}

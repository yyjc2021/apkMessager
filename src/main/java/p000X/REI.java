package p000X;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class REI implements InterfaceC55833RqY {
    public QAA A00;
    public QAA A01;
    public C52658Pr6 A02;

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (ciphertext.length > 5) {
            byte[] bArrCopyOf = Arrays.copyOf(ciphertext, 5);
            List listA0y = AbstractC44810L6p.A0y(QRP.A00(bArrCopyOf), this.A02.A04);
            if (listA0y == null) {
                listA0y = Collections.emptyList();
            }
            Iterator it = listA0y.iterator();
            while (it.hasNext()) {
                try {
                    return ((InterfaceC55833RqY) ((C52684Prc) it.next()).A05).ANM(ciphertext, associatedData);
                } catch (GeneralSecurityException unused) {
                }
            }
        }
        C52658Pr6 c52658Pr6 = this.A02;
        byte[] bArr = QCE.A00;
        List listA0y2 = AbstractC44810L6p.A0y(QRP.A00(bArr), c52658Pr6.A04);
        if (listA0y2 == null) {
            listA0y2 = Collections.emptyList();
        }
        Iterator it2 = listA0y2.iterator();
        while (it2.hasNext()) {
            try {
                return ((InterfaceC55833RqY) ((C52684Prc) it2.next()).A05).ANM(ciphertext, associatedData);
            } catch (GeneralSecurityException unused2) {
            }
        }
        throw AbstractC44810L6p.A0w("decryption failed");
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        try {
            return ((InterfaceC55833RqY) this.A02.A00.A05).ARB(plaintext, associatedData);
        } catch (GeneralSecurityException e) {
            throw e;
        }
    }
}

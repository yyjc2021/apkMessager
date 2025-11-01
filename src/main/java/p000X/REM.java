package p000X;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class REM implements InterfaceC55834RqZ {
    public InterfaceC55834RqZ A00;
    public PjK A01;
    public byte[] A02;

    @Override // p000X.InterfaceC55834RqZ
    public byte[] ANN(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        InterfaceC55834RqZ interfaceC55834RqZ;
        if (this.A01 == PjK.RAW) {
            interfaceC55834RqZ = this.A00;
        } else {
            if (!AbstractC53963Qjz.A02(this.A02, ciphertext)) {
                throw AbstractC44810L6p.A0w("wrong prefix");
            }
            interfaceC55834RqZ = this.A00;
            ciphertext = Arrays.copyOfRange(ciphertext, 5, ciphertext.length);
        }
        return interfaceC55834RqZ.ANN(ciphertext, associatedData);
    }

    @Override // p000X.InterfaceC55834RqZ
    public byte[] ARC(final byte[] plaintext, final byte[] associatedData) {
        return this.A01 == PjK.RAW ? this.A00.ARC(plaintext, associatedData) : NMl.A03(this.A02, this.A00.ARC(plaintext, associatedData));
    }
}

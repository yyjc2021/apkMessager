package p000X;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class REJ implements InterfaceC55833RqY {
    public final InterfaceC55833RqY A00;
    public final byte[] A01;

    public REJ(InterfaceC55833RqY rawAead, byte[] identifier) {
        this.A00 = rawAead;
        int length = identifier.length;
        if (length != 0 && length != 5) {
            throw AnonymousClass001.A0L("identifier has an invalid length");
        }
        this.A01 = identifier;
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(byte[] ciphertext, byte[] associatedData) throws GeneralSecurityException {
        InterfaceC55833RqY interfaceC55833RqY;
        byte[] bArr = this.A01;
        if (bArr.length == 0) {
            interfaceC55833RqY = this.A00;
        } else {
            if (!AbstractC53963Qjz.A02(bArr, ciphertext)) {
                throw AbstractC44810L6p.A0w("wrong prefix");
            }
            interfaceC55833RqY = this.A00;
            ciphertext = Arrays.copyOfRange(ciphertext, 5, ciphertext.length);
        }
        return interfaceC55833RqY.ANM(ciphertext, associatedData);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(byte[] plaintext, byte[] associatedData) {
        byte[] bArr = this.A01;
        return bArr.length == 0 ? this.A00.ARB(plaintext, associatedData) : NMl.A03(bArr, this.A00.ARB(plaintext, associatedData));
    }
}

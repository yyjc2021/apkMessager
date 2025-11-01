package p000X;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class O57 implements InterfaceC55833RqY {
    public ME8 A00;
    public byte[] A01;

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = this.A01;
        int length = bArr.length;
        if (length != 0) {
            if (!AbstractC53963Qjz.A02(bArr, ciphertext)) {
                throw AbstractC44810L6p.A0w("Decryption failed (OutputPrefix mismatch).");
            }
            ciphertext = Arrays.copyOfRange(ciphertext, length, ciphertext.length);
        }
        int length2 = ciphertext.length;
        if (length2 < 40) {
            throw AbstractC44810L6p.A0w("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(ciphertext, 24);
        return this.A00.A05(ByteBuffer.wrap(ciphertext, 24, length2 - 24), bArrCopyOf, associatedData);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(plaintext.length + 24 + 16);
        byte[] bArrA00 = NBE.A00(24);
        byteBufferAllocate.put(bArrA00);
        this.A00.A04(byteBufferAllocate, bArrA00, plaintext, associatedData);
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr = this.A01;
        return bArr.length == 0 ? bArrArray : NMl.A00(bArr, bArrArray);
    }
}

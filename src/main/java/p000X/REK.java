package p000X;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class REK implements InterfaceC55833RqY {
    public static final Set A03;
    public static final byte[] A04 = new byte[0];
    public InterfaceC55833RqY A00;
    public AbstractC52736PsU A01;
    public String A02;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSetA0x.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSetA0x.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSetA0x.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSetA0x.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSetA0x.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        A03 = Collections.unmodifiableSet(hashSetA0x);
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ANM(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(ciphertext);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > ciphertext.length - 4) {
                throw AbstractC44810L6p.A0w("invalid ciphertext");
            }
            byte[] bArr = new byte[i];
            byteBufferWrap.get(bArr, 0, i);
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2, 0, byteBufferWrap.remaining());
            byte[] bArrANM = this.A00.ANM(bArr, A04);
            String str = this.A02;
            RKR rkr = RKR.A00;
            return ((InterfaceC55833RqY) C53736Qa2.A01.A00(C54042Qmq.A01.A04(C54619REb.A00(PjI.SYMMETRIC, PjK.RAW, RKR.A01(bArrANM, 0, bArrANM.length), null, str)), InterfaceC55833RqY.class)).ANM(bArr2, associatedData);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e) {
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    @Override // p000X.InterfaceC55833RqY
    public byte[] ARB(final byte[] plaintext, final byte[] associatedData) {
        PlJ plJA00 = Qi1.A00(this.A01, Qi1.A02);
        byte[] bArrARB = this.A00.ARB(((C54619REb) C54042Qmq.A01.A06(plJA00)).A02.A04(), A04);
        byte[] bArrARB2 = ((InterfaceC55833RqY) C53736Qa2.A01.A00(plJA00, InterfaceC55833RqY.class)).ARB(plaintext, associatedData);
        int length = bArrARB.length;
        ByteBuffer byteBufferA10 = AbstractC50865Og0.A10(length + 4 + bArrARB2.length, length);
        byteBufferA10.put(bArrARB);
        byteBufferA10.put(bArrARB2);
        return byteBufferA10.array();
    }
}

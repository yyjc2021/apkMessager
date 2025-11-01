package com.facebook.privacy.e2ee;

import com.facebook.privacy.aptcrypto.PublicKeyEncryption;
import com.facebook.privacy.aptcrypto.SymmKeyEncryption;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.MHG;
import p000X.MLX;
import p000X.OK4;

/* loaded from: classes9.dex */
public final class HybridPublicKeyEncryption {
    public static final HybridPublicKeyEncryption INSTANCE = new HybridPublicKeyEncryption();

    public static final byte[] authDecap(byte[] bArr, DevicePKEKeypair devicePKEKeypair, PeerPublicKey peerPublicKey) throws HybridPublicKeyEncryptionException {
        throw new HybridPublicKeyEncryptionException("Not implemented");
    }

    public static final EncryptedSymmetricKey authEncap(PeerPublicKey peerPublicKey, DevicePKEKeypair devicePKEKeypair, MHG mhg, byte[] bArr) throws HybridPublicKeyEncryptionException {
        throw new HybridPublicKeyEncryptionException("Not implemented");
    }

    public static final byte[] decap(byte[] bArr, DevicePKEKeypair devicePKEKeypair) throws HybridPublicKeyEncryptionException {
        C24750yX.A0I(bArr, devicePKEKeypair);
        try {
            return PublicKeyEncryption.publicKeyDecrypt(devicePKEKeypair.version, bArr, AbstractC44814L6t.A1a(devicePKEKeypair._privateKey));
        } catch (MLX e) {
            throw new HybridPublicKeyEncryptionException(AbstractC10760Rg.A1C("Public key decryption error: ", e));
        }
    }

    public static final EncryptedSymmetricKey encap(PeerPublicKey peerPublicKey, MHG mhg) throws HybridPublicKeyEncryptionException {
        C24750yX.A0I(peerPublicKey, mhg);
        try {
            byte[] bArrGenerateSymmKeyEncryptionKey = SymmKeyEncryption.generateSymmKeyEncryptionKey(mhg);
            C24750yX.A0F(bArrGenerateSymmKeyEncryptionKey);
            return encap(peerPublicKey, mhg, bArrGenerateSymmKeyEncryptionKey);
        } catch (OK4 e) {
            throw new HybridPublicKeyEncryptionException(AbstractC10760Rg.A1C("Symmetric key generation error: ", e));
        } catch (HybridPublicKeyEncryptionException e2) {
            throw e2;
        }
    }

    public static final EncryptedSymmetricKey authEncap(PeerPublicKey peerPublicKey, DevicePKEKeypair devicePKEKeypair, MHG mhg) throws HybridPublicKeyEncryptionException {
        throw new HybridPublicKeyEncryptionException("Not implemented");
    }

    public static final EncryptedSymmetricKey encap(PeerPublicKey peerPublicKey, MHG mhg, byte[] bArr) throws HybridPublicKeyEncryptionException {
        AbstractC93764aE.A13(peerPublicKey, mhg, bArr);
        try {
            return new EncryptedSymmetricKey(PublicKeyEncryption.publicKeyEncrypt(peerPublicKey.version, bArr, AbstractC44814L6t.A1a(peerPublicKey._publicKey)), peerPublicKey.pkFingerPrint, peerPublicKey.version, mhg);
        } catch (MLX e) {
            throw new HybridPublicKeyEncryptionException(AbstractC10760Rg.A1C("Public key encryption error: ", e));
        }
    }
}

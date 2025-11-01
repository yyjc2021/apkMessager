package com.facebook.privacy.e2ee;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.MHF;
import p000X.MHG;

/* loaded from: classes9.dex */
public final class E2EEUtil {
    public static final char[] HEX_ALPHABET;
    public static final E2EEUtil INSTANCE = new E2EEUtil();
    public static final byte INT_LENGTH_BYTES = 4;
    public static final byte LONG_LENGTH_BYTES = 8;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        C24750yX.A0C(charArray);
        HEX_ALPHABET = charArray;
    }

    private final String bytesToHexString(byte[] bArr) {
        StringBuilder sbA0l = AnonymousClass001.A0l(bArr.length * 2);
        for (byte b : bArr) {
            int i = (b >>> 4) & 15;
            int i2 = b & 15;
            char[] cArr = HEX_ALPHABET;
            sbA0l.append(cArr[i]);
            sbA0l.append(cArr[i2]);
        }
        return C24750yX.A03(sbA0l);
    }

    public static final String computePKFingerPrint(byte[] bArr, MHF mhf, PublicKeyType publicKeyType, int i) {
        AbstractC93764aE.A13(bArr, mhf, publicKeyType);
        byte[] bArr2 = new byte[bArr.length + 12];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        byteBufferWrap.putInt(mhf.value);
        byteBufferWrap.putInt(publicKeyType.getValue());
        byteBufferWrap.putInt(i);
        byteBufferWrap.put(bArr);
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr2);
            E2EEUtil e2EEUtil = INSTANCE;
            C24750yX.A0F(bArrDigest);
            return e2EEUtil.bytesToHexString(bArrDigest);
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static final String computeSkFingerPrint(byte[] bArr, MHG mhg, int i) {
        C24750yX.A0I(bArr, mhg);
        byte[] bArr2 = new byte[bArr.length + 8];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        byteBufferWrap.putInt(mhg.value);
        byteBufferWrap.putInt(i);
        byteBufferWrap.put(bArr);
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr2);
            E2EEUtil e2EEUtil = INSTANCE;
            C24750yX.A0F(bArrDigest);
            return e2EEUtil.bytesToHexString(bArrDigest);
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static final byte[] convertIntToByteArray(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.putInt(i);
        byte[] bArrArray = byteBufferAllocate.array();
        C24750yX.A0C(bArrArray);
        return bArrArray;
    }

    public static final byte[] convertLongToByteArray(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.putLong(j);
        byte[] bArrArray = byteBufferAllocate.array();
        C24750yX.A0C(bArrArray);
        return bArrArray;
    }

    public static final EncryptedBlob extractEncryptedBlob(BroadcastEncryptedBlob broadcastEncryptedBlob) {
        C24750yX.A0G(broadcastEncryptedBlob, 0);
        if (broadcastEncryptedBlob.getEncryptedDEKs().size() != 1) {
            throw new InvalidParameterException("Converting requires broadcast encrypted blob to contain one single encrypted dek");
        }
        EncryptedDEK encryptedDEK = (EncryptedDEK) broadcastEncryptedBlob.getEncryptedDEKs().get(0);
        return new EncryptedBlob(broadcastEncryptedBlob.encryptedData, broadcastEncryptedBlob.skeVersion, AbstractC44814L6t.A1a(encryptedDEK._encryptedDEK), encryptedDEK.version, encryptedDEK.receiverPKFingerPrint);
    }

    public static final PeerPublicKey extractPublicKeyFromKeypair(DevicePKEKeypair devicePKEKeypair) {
        C24750yX.A0G(devicePKEKeypair, 0);
        return PeerPublicKey.Companion.createPeerPublicKeyForBackup(AbstractC44814L6t.A1a(devicePKEKeypair._publicKey), devicePKEKeypair.version, devicePKEKeypair.keyType, devicePKEKeypair.creationTimeOnDevice);
    }
}

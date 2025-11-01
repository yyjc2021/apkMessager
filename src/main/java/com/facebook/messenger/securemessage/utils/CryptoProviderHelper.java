package com.facebook.messenger.securemessage.utils;

import com.facebook.common.stringformat.StringFormatUtil;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18M;
import p000X.C1NI;
import p000X.C48711NMd;

/* loaded from: classes9.dex */
public abstract class CryptoProviderHelper {
    public CryptoProviderHelper() {
        throw C0RU.createAndThrow();
    }

    public static byte[] copyFromSharedPreference(long j, String str) {
        byte[] bArrCreateCbcHmacDecryptedDataHandler;
        try {
            synchronized (C48711NMd.class) {
                byte[] bArrA02 = C48711NMd.A02(Long.toString(j), str);
                if (bArrA02 == null || bArrA02.length == 0) {
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Shared preferences doesn't contain %s", str);
                    C1NI.A00("SecureMessagePrefs", C0RG.A00, strLocaleSafe);
                    throw new SecureMessageKeysSharedPrefs$SharedPrefsKeysDoNotExistException(strLocaleSafe);
                }
                byte[] bArrCopyDecryptedMasterKeyStatic = SecureMessageMasterKeyManager.copyDecryptedMasterKeyStatic(j);
                if (bArrCopyDecryptedMasterKeyStatic == null || bArrCopyDecryptedMasterKeyStatic.length == 0) {
                    String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("Invalid master key");
                    C1NI.A00("SecureMessagePrefs", C0RG.A00, strLocaleSafe2);
                    throw new SecureMessageKeysSharedPrefs$SharedPrefsKeysInvalidKeyException(strLocaleSafe2);
                }
                bArrCreateCbcHmacDecryptedDataHandler = createCbcHmacDecryptedDataHandler(bArrA02, bArrCopyDecryptedMasterKeyStatic);
                if (bArrCreateCbcHmacDecryptedDataHandler == null || bArrCreateCbcHmacDecryptedDataHandler.length == 0) {
                    String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("Decryption error %s", str);
                    C1NI.A00("SecureMessagePrefs", C0RG.A00, strLocaleSafe3);
                    throw new C0185x426a84c4(strLocaleSafe3);
                }
            }
            return bArrCreateCbcHmacDecryptedDataHandler;
        } catch (SecureMessageKeysSharedPrefs$DEKNotAvailableException | C0185x426a84c4 | SecureMessageKeysSharedPrefs$SharedPrefsKeysDoNotExistException | SecureMessageKeysSharedPrefs$SharedPrefsKeysInvalidKeyException unused) {
            return new byte[0];
        }
    }

    public static byte[] createCbcHmacDecryptedDataHandler(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        int length;
        if (bArr == null || (length = bArr.length) == 0 || 33 >= length || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int i = (length - 32) - 1;
        byte[] bArr3 = new byte[i];
        System.arraycopy(bArr, 1, bArr3, 0, i);
        byte[] bArr4 = new byte[32];
        System.arraycopy(bArr, i + 1, bArr4, 0, 32);
        byte[] bArrCreateKeyMaterialForCBC = createKeyMaterialForCBC(bArr2, b);
        if (bArrCreateKeyMaterialForCBC == null) {
            return null;
        }
        byte[] bArr5 = new byte[16];
        System.arraycopy(bArrCreateKeyMaterialForCBC, 0, bArr5, 0, 16);
        byte[] bArr6 = new byte[16];
        System.arraycopy(bArrCreateKeyMaterialForCBC, 16, bArr6, 0, 16);
        byte[] bArrDoHmacSHA256 = doHmacSHA256(bArr6, bArr3);
        if (bArrDoHmacSHA256 == null || !Arrays.equals(bArr4, bArrDoHmacSHA256)) {
            return null;
        }
        byte[] bArr7 = new byte[16];
        System.arraycopy(bArr3, 0, bArr7, 0, 16);
        int i2 = i - 16;
        byte[] bArr8 = new byte[i2];
        System.arraycopy(bArr3, 16, bArr8, 0, i2);
        return decrypt(bArr5, bArr7, bArr8);
    }

    public static byte[] createCbcHmacEncryptedDataHandler(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        byte[] bArrCreateKeyMaterialForCBC;
        if (bArr2 == null || bArr2.length == 0 || bArr == null || (bArrCreateKeyMaterialForCBC = createKeyMaterialForCBC(bArr2, 0)) == null) {
            return null;
        }
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArrCreateKeyMaterialForCBC, 0, bArr3, 0, 16);
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArrCreateKeyMaterialForCBC, 16, bArr4, 0, 16);
        byte[] bArr5 = new byte[16];
        AbstractC44811L6q.A1T(bArr5);
        byte[] bArrEncrypt = encrypt(bArr3, bArr5, bArr);
        if (bArrEncrypt == null) {
            return null;
        }
        int length = bArrEncrypt.length;
        int i = length + 16;
        byte[] bArr6 = new byte[i];
        System.arraycopy(bArr5, 0, bArr6, 0, 16);
        System.arraycopy(bArrEncrypt, 0, bArr6, 16, length);
        byte[] bArrDoHmacSHA256 = doHmacSHA256(bArr4, bArr6);
        if (bArrDoHmacSHA256 == null) {
            return null;
        }
        byte[] bArr7 = new byte[i + 32 + 1];
        bArr7[0] = 0;
        System.arraycopy(bArr6, 0, bArr7, 1, i);
        System.arraycopy(bArrDoHmacSHA256, 0, bArr7, i + 1, 32);
        return bArr7;
    }

    public static byte[] createKeyMaterialForCBC(byte[] bArr, int i) {
        return createSHA256HKDFData(bArr, new byte[]{(byte) i}, C18M.A00(771).getBytes(Charset.defaultCharset()), 32);
    }

    public static byte[] createSHA256HKDFData(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) throws IllegalStateException, InvalidKeyException {
        if (i > 8160) {
            throw AnonymousClass001.A0J("wrong output size is too big");
        }
        byte[] bArrDoHmacSHA256 = doHmacSHA256(bArr2, bArr);
        if (bArrDoHmacSHA256 == null) {
            return null;
        }
        int iCeil = (int) Math.ceil(i / 32.0d);
        byte[] bArr4 = new byte[i];
        byte[] bArrDoFinal = new byte[32];
        int i2 = 0;
        for (int i3 = 0; i3 < iCeil; i3++) {
            Mac mac = getMac();
            try {
                mac.init(new SecretKeySpec(bArrDoHmacSHA256, "HmacSHA256"));
                if (i3 > 0) {
                    mac.update(bArrDoFinal);
                }
                mac.update(bArr3);
                mac.update(new byte[]{(byte) (i3 + 1)});
                bArrDoFinal = mac.doFinal();
                int i4 = i - i2;
                if (i4 >= 32) {
                    i4 = 32;
                }
                System.arraycopy(bArrDoFinal, 0, bArr4, i2, i4);
                i2 += i4;
            } catch (InvalidKeyException e) {
                throw AnonymousClass001.A0J(e);
            }
        }
        if (i2 != i) {
            throw AnonymousClass001.A0J(C18M.A00(2245));
        }
        return bArr4;
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return getPlaintext(AbstractC44810L6p.A11(bArr), new IvParameterSpec(bArr2), bArr3);
    }

    public static void deleteDataFromSharedPreference(long j, String str) {
        C48711NMd.A00(Long.toString(j), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[Catch: InvalidKeyException -> 0x0025, TryCatch #0 {InvalidKeyException -> 0x0025, blocks: (B:7:0x000c, B:9:0x000f, B:11:0x001d, B:10:0x0015), top: B:15:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] doHmacSHA256(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        SecretKeySpec secretKeySpec;
        if (bArr2 == null) {
            return null;
        }
        Mac mac = getMac();
        if (bArr != null) {
            try {
                secretKeySpec = bArr.length != 0 ? new SecretKeySpec(bArr, "HmacSHA256") : new SecretKeySpec(new byte[1], "HmacSHA256");
            } catch (InvalidKeyException unused) {
                return null;
            }
        }
        mac.init(secretKeySpec);
        return mac.doFinal(bArr2);
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return getCiphertext(AbstractC44810L6p.A11(bArr), new IvParameterSpec(bArr2), bArr3);
    }

    public static void generateRandomBytes(byte[] bArr) {
        AbstractC44811L6q.A1T(bArr);
    }

    public static Cipher getCipher(int i, SecretKeySpec secretKeySpec, IvParameterSpec ivParameterSpec) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance(C18M.A00(268));
            cipher.init(i, secretKeySpec, ivParameterSpec);
            return cipher;
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    public static byte[] getCiphertext(SecretKeySpec secretKeySpec, IvParameterSpec ivParameterSpec, byte[] bArr) {
        try {
            return getCipher(1, secretKeySpec, ivParameterSpec).doFinal(bArr);
        } catch (BadPaddingException | IllegalBlockSizeException unused) {
            return null;
        }
    }

    public static Mac getMac() {
        try {
            return Mac.getInstance("HmacSHA256");
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    public static byte[] getPlaintext(SecretKeySpec secretKeySpec, IvParameterSpec ivParameterSpec, byte[] bArr) {
        try {
            return getCipher(2, secretKeySpec, ivParameterSpec).doFinal(bArr);
        } catch (BadPaddingException | IllegalBlockSizeException unused) {
            return null;
        }
    }

    public static byte[] getSHA256Hash(byte[] bArr) {
        try {
            return AbstractC44813L6s.A1a(bArr);
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}

package com.facebook.messenger.msys.filemanager.implementations;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.crypto.module.LoggedInUserCrypto;
import com.facebook.msys.mcf.MsysError;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p000X.AbstractC187008qz;
import p000X.AbstractC19000nL;
import p000X.AbstractC29151Hw;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C19F;
import p000X.C19p;
import p000X.C1HP;
import p000X.C1NI;
import p000X.C1NP;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C29141Hv;
import p000X.C30721Ph;
import p000X.C48c;
import p000X.C4JC;
import p000X.C79153m3;
import p000X.C79163m4;
import p000X.InterfaceC12540aG;

/* loaded from: classes2.dex */
public class FileEncryptionProviderImpl {
    public static boolean sInitialized;
    public final C0M4 mDeviceEncryptionKeyProvider = new C271818c(65977);
    public static final C29141Hv isFileEncryptionProviderInitialized = new C29141Hv();
    public static final AbstractC29151Hw HEX_ENCODING = AbstractC29151Hw.A00.A01();

    static {
        C20050pB.loadLibrary("messengerfileencryptionorcajni");
    }

    public static byte[] createKeyMaterialForCBC(byte[] bArr, int i) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bytes = "LSTincanStorage".getBytes(Charset.defaultCharset());
        byte[] bArrDoHmacSHA256 = doHmacSHA256(new byte[]{(byte) i}, bArr);
        if (bArrDoHmacSHA256 == null) {
            throw AnonymousClass001.A0J("Invalid key from doHmacSHA256");
        }
        int iCeil = (int) Math.ceil(32.0d / 32.0d);
        byte[] bArr2 = new byte[32];
        byte[] bArrDoFinal = new byte[32];
        int i2 = 0;
        for (int i3 = 0; i3 < iCeil; i3++) {
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                try {
                    mac.init(new SecretKeySpec(bArrDoHmacSHA256, "HmacSHA256"));
                    if (i3 > 0) {
                        mac.update(bArrDoFinal);
                    }
                    mac.update(bytes);
                    mac.update(new byte[]{(byte) (i3 + 1)});
                    bArrDoFinal = mac.doFinal();
                    int i4 = 32 - i2;
                    if (i4 >= 32) {
                        i4 = 32;
                    }
                    System.arraycopy(bArrDoFinal, 0, bArr2, i2, i4);
                    i2 += i4;
                } catch (InvalidKeyException e) {
                    throw AnonymousClass001.A0J(e);
                }
            } catch (NoSuchAlgorithmException e2) {
                throw AnonymousClass001.A0J(e2);
            }
        }
        if (i2 == 32) {
            return bArr2;
        }
        throw AnonymousClass001.A0J("wrong number of copied bytes");
    }

    public static synchronized byte[] decryptFile(long j, byte[] bArr) {
        int length;
        byte[] bArrDoFinal;
        try {
            Boolean bool = (Boolean) isFileEncryptionProviderInitialized.A00.get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            AnonymousClass066.A01(bool, "At this moment, if future was not set, that means sInitialized is false which means this should be captured.");
            AnonymousClass066.A04(bool.booleanValue());
        } catch (InterruptedException | NullPointerException | ExecutionException | TimeoutException e) {
            C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "FileEncryptionProvider failed to init when db decryption.");
            C18960nH.A0E("FileEncryptionProviderImpl", "FileEncryptionProvider failed to init when db decryption.");
            logDecryptFileFailure(1, e.getMessage(), -1);
        }
        Integer num = C0RG.A0C;
        C1NI.A00("FileEncryptionProviderImpl", num, "Start decrypt DB file");
        byte[] userDecryptedDEK = getUserDecryptedDEK(Long.toString(j));
        if (userDecryptedDEK == null) {
            C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "Failed to decrypt DB file: Null DEK Key");
            C18960nH.A0E("FileEncryptionProviderImpl", "Failed to decrypt DB file: Null DEK Key");
            logDecryptFileFailure(2, null, -1);
            return null;
        }
        if (bArr == null || (length = bArr.length) == 0 || 33 >= length) {
            C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "Failed to decrypt DB file: Invalid input data");
            C18960nH.A0E("FileEncryptionProviderImpl", "Invalid input length");
            logDecryptFileFailure(3, null, -1);
            return null;
        }
        byte b = bArr[0];
        int i = (length - 32) - 1;
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 1, bArr2, 0, i);
        byte[] bArr3 = new byte[32];
        System.arraycopy(bArr, i + 1, bArr3, 0, 32);
        byte[] bArrCreateKeyMaterialForCBC = createKeyMaterialForCBC(userDecryptedDEK, b);
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArrCreateKeyMaterialForCBC, 0, bArr4, 0, 16);
        byte[] bArr5 = new byte[16];
        System.arraycopy(bArrCreateKeyMaterialForCBC, 16, bArr5, 0, 16);
        if (!Arrays.equals(bArr3, doHmacSHA256(bArr5, bArr2))) {
            C18960nH.A0E("FileEncryptionProviderImpl", "computed MAC and expected MAC do not match");
            logDecryptFileFailure(4, null, b);
            return null;
        }
        byte[] bArr6 = new byte[16];
        System.arraycopy(bArr2, 0, bArr6, 0, 16);
        int i2 = i - 16;
        byte[] bArr7 = new byte[i2];
        System.arraycopy(bArr2, 16, bArr7, 0, i2);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr4, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr6);
        try {
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, secretKeySpec, ivParameterSpec);
                bArrDoFinal = cipher.doFinal(bArr7);
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e2) {
                throw AnonymousClass001.A0J(e2);
            }
        } catch (BadPaddingException | IllegalBlockSizeException e3) {
            AbstractC19000nL.A04("FileEncryptionProviderImpl", "Failed to decrypt data", e3);
            bArrDoFinal = null;
        }
        if (bArrDoFinal != null) {
            C1NI.A00("FileEncryptionProviderImpl", num, "Decrypt DB file success");
        } else {
            C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "Failed to decrypt DB file: Invalid output data");
            C18960nH.A0E("FileEncryptionProviderImpl", "Error decrypt file.");
            logDecryptFileFailure(5, null, b);
        }
        return bArrDoFinal;
    }

    public static byte[] doHmacSHA256(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            try {
                mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
                return mac.doFinal(bArr2);
            } catch (InvalidKeyException e) {
                AbstractC19000nL.A04("FileEncryptionProviderImpl", "Failed to initialize MAC with key", e);
                return null;
            }
        } catch (NoSuchAlgorithmException e2) {
            throw AnonymousClass001.A0J(e2);
        }
    }

    public static synchronized byte[] encryptFile(long j, byte[] bArr) {
        byte[] bArr2;
        int i;
        byte[] bArrDoFinal;
        try {
            C29141Hv c29141Hv = isFileEncryptionProviderInitialized;
            Boolean bool = (Boolean) c29141Hv.A00.get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            AnonymousClass066.A01(bool, "At this moment, if future was not set, that means sInitialized is false which means this should be captured.");
            AnonymousClass066.A04(bool.booleanValue());
        } catch (InterruptedException | NullPointerException | ExecutionException | TimeoutException e) {
            C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "FileEncryptionProvider failed to init when db encryption.");
            logEncryptFileFailure(1, e.getMessage());
        }
        Integer num = C0RG.A0C;
        C1NI.A00("FileEncryptionProviderImpl", num, "Start encrypt DB file");
        byte[] userDecryptedDEK = getUserDecryptedDEK(Long.toString(j));
        bArr2 = null;
        if (userDecryptedDEK == null) {
            C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "Failed to encrypt DB file: Null DEK Key");
            i = 2;
        } else if (bArr == null || bArr.length == 0) {
            C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "Failed to encrypt DB file: Invalid input data");
            i = 3;
        } else {
            byte[] bArrCreateKeyMaterialForCBC = createKeyMaterialForCBC(userDecryptedDEK, 1);
            byte[] bArr3 = new byte[16];
            System.arraycopy(bArrCreateKeyMaterialForCBC, 0, bArr3, 0, 16);
            byte[] bArr4 = new byte[16];
            System.arraycopy(bArrCreateKeyMaterialForCBC, 16, bArr4, 0, 16);
            byte[] bArr5 = new byte[16];
            new SecureRandom().nextBytes(bArr5);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr3, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr5);
            try {
                try {
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, secretKeySpec, ivParameterSpec);
                    bArrDoFinal = cipher.doFinal(bArr);
                } catch (BadPaddingException | IllegalBlockSizeException e2) {
                    AbstractC19000nL.A04("FileEncryptionProviderImpl", "Failed to encrypt data", e2);
                    bArrDoFinal = null;
                }
                if (bArrDoFinal == null) {
                    C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "Failed to encrypt DB file: Invalid output data");
                    C18960nH.A0E("FileEncryptionProviderImpl", "Error encrypt file.");
                    i = 6;
                } else {
                    int length = bArrDoFinal.length;
                    int i2 = length + 16;
                    byte[] bArr6 = new byte[i2];
                    System.arraycopy(bArr5, 0, bArr6, 0, 16);
                    System.arraycopy(bArrDoFinal, 0, bArr6, 16, length);
                    byte[] bArrDoHmacSHA256 = doHmacSHA256(bArr4, bArr6);
                    if (bArrDoHmacSHA256 == null) {
                        C1NI.A00("FileEncryptionProviderImpl", C0RG.A00, "Failed to encrypt DB file: Invalid output data");
                        C18960nH.A0E("FileEncryptionProviderImpl", "Error encrypt file.");
                        i = 7;
                    } else {
                        bArr2 = new byte[i2 + 32 + 1];
                        bArr2[0] = 1;
                        System.arraycopy(bArr6, 0, bArr2, 1, i2);
                        System.arraycopy(bArrDoHmacSHA256, 0, bArr2, i2 + 1, 32);
                        C1NI.A00("FileEncryptionProviderImpl", num, "Encrypt DB file success");
                    }
                }
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e3) {
                throw AnonymousClass001.A0J(e3);
            }
        }
        logEncryptFileFailure(i, null);
        return bArr2;
    }

    public static byte[] getUserDecryptedDEK(String str) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C28051Cd c28051Cd = C30721Ph.A0C;
        C24750yX.A0G(str, 0);
        C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A07, str);
        String strA03 = C19F.A03(c28051CdA0K, fbSharedPreferences);
        byte[] bArrA05 = null;
        if (strA03.isEmpty()) {
            return null;
        }
        try {
            bArrA05 = HEX_ENCODING.A05(strA03);
            return bArrA05;
        } catch (IllegalArgumentException e) {
            AbstractC19000nL.A04("FileEncryptionProviderImpl", "Failed to decode user decrypted DEK", e);
            C48c c48cEdit = fbSharedPreferences.edit();
            c48cEdit.Co4(c28051CdA0K);
            c48cEdit.commit();
            return bArrA05;
        }
    }

    public static boolean isMCPEnabledForFileEncryption() {
        return C1HP.A00(0);
    }

    public static void logDecryptFileFailure(int i, String str, int i2) {
        EventBuilder eventBuilderAnnotate = ((QuickPerformanceLogger) C272118f.A01(16494)).markEventBuilder(734737895, "db_decryption_failure").annotate(TraceFieldType.ErrorCode, i).annotate("current_encryption_version", 1);
        if (str != null) {
            eventBuilderAnnotate.annotate("error_message", str);
        }
        if (i2 >= 0) {
            eventBuilderAnnotate.annotate(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, i2);
        }
        eventBuilderAnnotate.report();
    }

    public static void logEncryptFileFailure(int i, String str) {
        EventBuilder eventBuilderAnnotate = ((QuickPerformanceLogger) C272118f.A01(16494)).markEventBuilder(734729381, "db_encryption_failure").annotate(TraceFieldType.ErrorCode, i).annotate("encryption_version", 1);
        if (str != null) {
            eventBuilderAnnotate.annotate("error_message", str);
        }
        eventBuilderAnnotate.report();
    }

    public static native boolean nativeDecryptFile(String str, String str2, long j);

    public static native boolean nativeEncryptFile(String str, String str2, long j);

    public static void throwMsysError(Throwable th) throws Throwable {
        AnonymousClass066.A04(th instanceof MsysError);
        throw th;
    }

    public synchronized void initialize(FbUserSession fbUserSession) {
        int length;
        byte[] bArrCopyOf;
        if (!sInitialized) {
            InterfaceC12540aG interfaceC12540aGA00 = AbstractC187008qz.A00();
            if (C1NI.A00 == null) {
                C1NI.A00 = interfaceC12540aGA00;
            }
            DeviceEncryptionKeyProviderImpl deviceEncryptionKeyProviderImpl = (DeviceEncryptionKeyProviderImpl) this.mDeviceEncryptionKeyProvider.get();
            synchronized (deviceEncryptionKeyProviderImpl) {
                try {
                    if (DeviceEncryptionKeyProviderImpl.A02 == null) {
                        DeviceEncryptionKeyProviderImpl.A01 = new C1NP();
                        try {
                            ((LoggedInUserCrypto) deviceEncryptionKeyProviderImpl.A00.get()).A02(DeviceEncryptionKeyProviderImpl.A01);
                        } catch (C79153m3 | C79163m4 e) {
                            C18960nH.A0H("com.facebook.messenger.msys.filemanager.implementations.DeviceEncryptionKeyProviderImpl", "Failed to config account key setter", e);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            String str = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
            synchronized (((DeviceEncryptionKeyProviderImpl) this.mDeviceEncryptionKeyProvider.get())) {
                try {
                    byte[] bArr = DeviceEncryptionKeyProviderImpl.A02;
                    if (bArr == null || (length = bArr.length) == 0) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("com.facebook.messenger.msys.filemanager.implementations.DeviceEncryptionKeyProviderImpl");
                        throw AnonymousClass001.A0T(AnonymousClass001.A0b(System.out.printf(" Error fetching DeviceEncryptionKey. mLoggedInUserDeviceEncryptionKey == null: %b", Boolean.valueOf(bArr == null)), sbA0k));
                    }
                    bArrCopyOf = Arrays.copyOf(bArr, length);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
            C4JC c4jcA06 = C30721Ph.A07.A06(str);
            C24750yX.A0C(c4jcA06);
            C28051Cd c28051Cd = (C28051Cd) c4jcA06;
            C48c c48cEdit = fbSharedPreferences.edit();
            if (bArrCopyOf == null) {
                c48cEdit.Co4(c28051Cd);
            } else {
                c48cEdit.CkF(c28051Cd, HEX_ENCODING.A03(bArrCopyOf));
            }
            c48cEdit.commit();
            isFileEncryptionProviderInitialized.A00.set(true);
            sInitialized = true;
        }
    }
}

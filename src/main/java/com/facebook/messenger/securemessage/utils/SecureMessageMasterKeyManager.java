package com.facebook.messenger.securemessage.utils;

import com.facebook.crypto.module.SecureMessageDEKConfigureSetter;
import p000X.AbstractC44811L6q;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C1NI;
import p000X.C48711NMd;

/* loaded from: classes9.dex */
public class SecureMessageMasterKeyManager {
    public static boolean isNewMasterKeyGenerated;
    public static byte[] mDecryptedMasterKey;

    public static synchronized byte[] copyDecryptedMasterKeyStatic(long j) {
        byte[] bArrTryCopyDecryptedMasterKey;
        try {
            bArrTryCopyDecryptedMasterKey = tryCopyDecryptedMasterKey(j);
        } catch (SecureMessageKeysSharedPrefs$DEKNotAvailableException unused) {
            bArrTryCopyDecryptedMasterKey = new byte[0];
        }
        return bArrTryCopyDecryptedMasterKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x002f A[Catch: all -> 0x006f, TryCatch #1 {, blocks: (B:44:0x0003, B:47:0x0009, B:51:0x0011, B:52:0x0012, B:54:0x0015, B:56:0x0023, B:58:0x002b, B:61:0x002f, B:63:0x003f, B:64:0x0042, B:65:0x004e, B:69:0x005e, B:70:0x006c), top: B:78:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized byte[] tryCopyDecryptedMasterKey(long j) {
        byte[] bArrCreateCbcHmacDecryptedDataHandler;
        byte[] bArr;
        bArrCreateCbcHmacDecryptedDataHandler = mDecryptedMasterKey;
        if (bArrCreateCbcHmacDecryptedDataHandler == null) {
            synchronized (SecureMessageDEKConfigureSetter.class) {
                try {
                    bArr = SecureMessageDEKConfigureSetter.A01;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (bArr.length == 0) {
                C1NI.A00("SecureMessageMasterKeyManager", C0RG.A00, "Cannot get DEK");
                throw new SecureMessageKeysSharedPrefs$DEKNotAvailableException("Cannot get DEK");
            }
            String string = Long.toString(j);
            byte[] bArrA02 = C48711NMd.A02(string, "masterKey");
            if (bArrA02 != null) {
                bArrCreateCbcHmacDecryptedDataHandler = CryptoProviderHelper.createCbcHmacDecryptedDataHandler(bArrA02, bArr);
                mDecryptedMasterKey = bArrCreateCbcHmacDecryptedDataHandler;
                if (bArrCreateCbcHmacDecryptedDataHandler == null || bArrCreateCbcHmacDecryptedDataHandler.length != 32) {
                    isNewMasterKeyGenerated = true;
                    byte[] bArr2 = new byte[32];
                    AbstractC44811L6q.A1T(bArr2);
                    mDecryptedMasterKey = bArr2;
                    byte[] bArrCreateCbcHmacEncryptedDataHandler = CryptoProviderHelper.createCbcHmacEncryptedDataHandler(bArr2, bArr);
                    if (bArrCreateCbcHmacEncryptedDataHandler != null) {
                        C48711NMd.A01(string, "masterKey", bArrCreateCbcHmacEncryptedDataHandler);
                    } else {
                        C18960nH.A0F("SecureMessageMasterKeyManager", "skip writing null master key into sharedPrefs");
                        C1NI.A00("SecureMessageMasterKeyManager", C0RG.A01, "skip writing null master key into sharedPrefs");
                    }
                    C1NI.A00("SecureMessageMasterKeyManager", C0RG.A0C, "No valid encryptedMasterKey, generating a new one");
                    bArrCreateCbcHmacDecryptedDataHandler = mDecryptedMasterKey;
                }
            }
        }
        return bArrCreateCbcHmacDecryptedDataHandler;
    }
}

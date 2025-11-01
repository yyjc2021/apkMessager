package p000X;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NL7 {
    public static final Object A00 = AnonymousClass001.A0S();

    public static boolean A00(String keyUri) {
        String str;
        boolean zContainsAlias;
        synchronized (A00) {
            String strA00 = AbstractC53837Qh2.A00(keyUri);
            try {
                try {
                    str = "AndroidKeyStore";
                    zContainsAlias = AbstractC44812L6r.A18().containsAlias(strA00);
                    if (zContainsAlias) {
                        return false;
                    }
                    String strA002 = AbstractC53837Qh2.A00(keyUri);
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", str);
                    keyGenerator.init(new KeyGenParameterSpec.Builder(strA002, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
                    keyGenerator.generateKey();
                    return true;
                } catch (IOException e) {
                    throw new GeneralSecurityException(e);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (NullPointerException unused) {
                    Log.w("AndroidKeystoreKmsClient", "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
                    try {
                        Thread.sleep((int) (Math.random() * 40.0d));
                    } catch (InterruptedException unused2) {
                    }
                    try {
                        str = "AndroidKeyStore";
                        zContainsAlias = AbstractC44812L6r.A18().containsAlias(strA00);
                    } catch (IOException e2) {
                        throw new GeneralSecurityException(e2);
                    }
                }
            }
        }
    }

    public O5C A01(String uri) throws GeneralSecurityException {
        O5C o5c;
        try {
            synchronized (A00) {
                String strA00 = AbstractC53837Qh2.A00(uri);
                o5c = new O5C();
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                SecretKey secretKey = (SecretKey) keyStore.getKey(strA00, null);
                o5c.A00 = secretKey;
                if (secretKey == null) {
                    throw new InvalidKeyException(AbstractC10760Rg.A0Z("Keystore cannot load the key with ID: ", strA00));
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                byte[] bArrA00 = NBE.A00(10);
                byte[] bArr = new byte[0];
                if (!Arrays.equals(bArrA00, o5c.ANM(o5c.ARB(bArrA00, bArr), bArr))) {
                    throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
                }
            }
            return o5c;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }
}

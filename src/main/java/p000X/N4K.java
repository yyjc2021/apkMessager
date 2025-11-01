package p000X;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* loaded from: classes9.dex */
public final class N4K {
    public static final Key A00() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("key_alias_symmetric_encryptor")) {
            Key key = keyStore.getKey("key_alias_symmetric_encryptor", null);
            C24750yX.A0F(key);
            return key;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        C24750yX.A0C(keyGenerator);
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("key_alias_symmetric_encryptor", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).build();
        C24750yX.A0C(keyGenParameterSpecBuild);
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        C24750yX.A0C(secretKeyGenerateKey);
        return secretKeyGenerateKey;
    }
}

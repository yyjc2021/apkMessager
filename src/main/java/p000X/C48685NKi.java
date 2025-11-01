package p000X;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;

/* renamed from: X.NKi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48685NKi {
    public final KeyStore A01 = (KeyStore) AbstractC272018e.A05(132327);
    public final KeyPairGenerator A00 = (KeyPairGenerator) AbstractC272018e.A05(132326);

    public C48685NKi() throws NoSuchAlgorithmException, IOException, CertificateException {
        try {
            this.A01.load(null);
        } catch (IOException | GeneralSecurityException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static void A00(C48685NKi c48685NKi) throws NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, InvalidAlgorithmParameterException {
        try {
            KeyStore keyStore = c48685NKi.A01;
            Key key = keyStore.getKey("fingerprint_nonce_keystore_alias", null);
            Certificate certificate = keyStore.getCertificate("fingerprint_nonce_keystore_alias");
            if (key != null && certificate != null) {
                try {
                    ((Cipher) AbstractC272018e.A05(132328)).init(2, key);
                    return;
                } catch (KeyPermanentlyInvalidatedException unused) {
                }
            }
            KeyPairGenerator keyPairGenerator = c48685NKi.A00;
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("fingerprint_nonce_keystore_alias", 3).setBlockModes("ECB").setUserAuthenticationRequired(true).setEncryptionPaddings("PKCS1Padding").build());
            keyPairGenerator.generateKeyPair();
        } catch (GeneralSecurityException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static boolean A01(C48685NKi c48685NKi, Object obj) {
        return c48685NKi.A01.isKeyEntry(AbstractC10760Rg.A0Z(((FbUserSessionImpl) obj).A00, "_fbpay_client_auth_keystore_alias"));
    }
}

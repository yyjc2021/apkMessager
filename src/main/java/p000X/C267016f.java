package p000X;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.16f */
/* loaded from: classes.dex */
public final class C267016f {
    public final KeyStore A00;

    public static void A00(EnumC267516k enumC267516k, KeyPair keyPair) throws C267316i, InvalidKeySpecException {
        try {
            KeySpec keySpec = KeyFactory.getInstance(enumC267516k.mKeyPairGeneratorAlgorithmName).getKeySpec(keyPair.getPrivate(), KeyInfo.class);
            Preconditions.checkNotNull(keySpec, "key spec should not be null!");
            KeyInfo keyInfo = (KeyInfo) keySpec;
            if (Build.VERSION.SDK_INT >= 31) {
                int securityLevel = keyInfo.getSecurityLevel();
                if (securityLevel == -1 || securityLevel == 1 || securityLevel == 2) {
                    return;
                }
            } else if (keyInfo.isInsideSecureHardware()) {
                return;
            }
            throw new C267316i() { // from class: X.16j
            };
        } catch (GeneralSecurityException e) {
            throw new C267316i("Unable to determine if attested key is hardware backed", e) { // from class: X.16j
            };
        }
    }

    public static void A01(EnumC267516k enumC267516k, byte[] bArr, boolean z, boolean z2) throws C267316i, NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            Date date = new Date();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(1, 10);
            KeyGenParameterSpec.Builder certificateNotAfter = new KeyGenParameterSpec.Builder("w6CmevIyM/PL6Q5uUDw=", 12).setDigests(enumC267516k.mSupportedDigestAlgorithmNames).setCertificateNotBefore(date).setCertificateNotAfter(calendar.getTime());
            if (bArr != null) {
                certificateNotAfter = certificateNotAfter.setAttestationChallenge(bArr);
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(enumC267516k.mKeyPairGeneratorAlgorithmName, "AndroidKeyStore");
            certificateNotAfter.setIsStrongBoxBacked(z);
            keyPairGenerator.initialize(certificateNotAfter.build());
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            if (z2) {
                A00(enumC267516k, keyPairGenerateKeyPair);
            }
        } catch (NullPointerException | GeneralSecurityException e) {
            throw new C267316i("Unable to generate attested key", e);
        }
    }

    public C267016f() throws C267316i, NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.A00 = keyStore;
            keyStore.load(null);
        } catch (IOException | IllegalStateException | GeneralSecurityException e) {
            throw new C267316i("Unable to create or load AndroidKeyStore", e);
        }
    }
}

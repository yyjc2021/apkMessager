package p000X;

import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.UnrecoverableEntryException;
import java.util.Locale;

/* renamed from: X.16h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC267216h {
    public C267016f A00;
    public boolean A01;

    public String A00() throws C267316i, NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        try {
            KeyStore.Entry entry = this.A00.A00.getEntry("w6CmevIyM/PL6Q5uUDw=", null);
            try {
                if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
                    throw AnonymousClass001.A0P("Attestation key is not PrivateKeyEntry in keystore");
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(((KeyStore.PrivateKeyEntry) entry).getCertificate().getPublicKey().getEncoded());
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                for (byte b : bArrDigest) {
                    sbA0k.append(String.format(Locale.US, "%02x", Byte.valueOf(b)));
                }
                return sbA0k.toString();
            } catch (IllegalArgumentException | IllegalStateException | GeneralSecurityException e) {
                throw new C267316i("Unable to get key hash", e);
            }
        } catch (NullPointerException | UnsupportedOperationException | GeneralSecurityException | ProviderException e2) {
            throw new C267316i("Unable to get entry", e2);
        }
    }

    public boolean A01() throws C267316i {
        try {
            return this.A00.A00.containsAlias("w6CmevIyM/PL6Q5uUDw=");
        } catch (NullPointerException | GeneralSecurityException e) {
            throw new C267316i("Unable to check key existance", e);
        }
    }
}

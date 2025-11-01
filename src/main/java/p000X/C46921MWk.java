package p000X;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* renamed from: X.MWk */
/* loaded from: classes9.dex */
public final class C46921MWk {
    public KeyGenParameterSpec A00;
    public String A01;

    public String toString() throws KeyStoreException {
        boolean zContainsAlias;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MasterKey{keyAlias=");
        sbA0k.append(this.A01);
        sbA0k.append(", isKeyStoreBacked=");
        try {
            zContainsAlias = AbstractC44812L6r.A18().containsAlias(this.A01);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            zContainsAlias = false;
        }
        return AbstractC165647oU.A0c(sbA0k, zContainsAlias);
    }
}

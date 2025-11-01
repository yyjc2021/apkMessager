package p000X;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Raa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55119Raa implements InterfaceC55777RpD {
    public Map A00;

    @Override // p000X.InterfaceC55777RpD
    public X509Certificate AUA(X509Certificate x509Certificate) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        Set<X509Certificate> set = (Set) this.A00.get(x509Certificate.getIssuerX500Principal());
        if (set != null) {
            for (X509Certificate x509Certificate2 : set) {
                try {
                    x509Certificate.verify(x509Certificate2.getPublicKey());
                    return x509Certificate2;
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C55119Raa) && ((C55119Raa) obj).A00.equals(this.A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}

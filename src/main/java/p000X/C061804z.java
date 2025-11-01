package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.ByteArrayInputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;

/* renamed from: X.04z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C061804z {
    public X509Certificate A00;
    public final C061804z A01;
    public final byte[] A02;

    public C061804z(C061804z c061804z, byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        this.A02 = bArr;
        this.A01 = c061804z;
    }

    private final X509Certificate A00() throws CertificateException {
        X509Certificate x509Certificate = this.A00;
        if (x509Certificate != null) {
            return x509Certificate;
        }
        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(this.A02));
        C24750yX.A0K(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        X509Certificate x509Certificate2 = (X509Certificate) certificateGenerateCertificate;
        this.A00 = x509Certificate2;
        return x509Certificate2;
    }

    public String toString() {
        String string;
        try {
            C061804z c061804z = this.A01;
            if (c061804z == null || (string = c061804z.toString()) == null) {
                string = StrictModeDI.empty;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("SigningCertificateNode{certificate=");
            sbA0k.append(A00());
            sbA0k.append(", issuer=");
            sbA0k.append(string);
            return AnonymousClass001.A0f(sbA0k);
        } catch (CertificateException unused) {
            return "SigningCertificateNode{certificate=parsing_error}";
        }
    }

    public final boolean A01() throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        C061804z c061804z;
        try {
            X509Certificate x509CertificateA00 = A00();
            if (x509CertificateA00 != null) {
                x509CertificateA00.checkValidity();
            }
            boolean zA01 = false;
            try {
                c061804z = this.A01;
            } catch (CertificateException | GeneralSecurityException unused) {
            }
            if (c061804z == null) {
                return true;
            }
            X509Certificate x509CertificateA002 = A00();
            if (x509CertificateA002 != null) {
                X509Certificate x509CertificateA003 = c061804z.A00();
                x509CertificateA002.verify(x509CertificateA003 != null ? x509CertificateA003.getPublicKey() : null);
            }
            zA01 = c061804z.A01();
            return zA01;
        } catch (CertificateExpiredException | CertificateNotYetValidException | CertificateException unused2) {
            return false;
        }
    }
}

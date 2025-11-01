package p000X;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;

/* renamed from: X.07V */
/* loaded from: classes.dex */
public final class C07V extends AbstractC24520xy implements C0NZ {
    public final X509TrustManagerExtensions A00;

    @Override // p000X.C0LA
    public void AEw(X509Certificate[] x509CertificateArr, String str) {
        A01(this.A00.checkServerTrusted(x509CertificateArr, "ECDHE_ECDSA", str));
    }

    @Override // p000X.C0NZ
    public void AEx(X509Certificate[] x509CertificateArr, String str, boolean z) throws CertificateException {
        List<X509Certificate> listCheckServerTrusted = this.A00.checkServerTrusted(x509CertificateArr, "ECDHE_ECDSA", str);
        if (z) {
            A01(listCheckServerTrusted);
        }
    }

    public C07V(C0FF c0ff) {
        super(c0ff);
        this.A00 = new X509TrustManagerExtensions(this.A03);
    }

    public C07V() {
        this(null);
    }
}

package p000X;

import java.net.Socket;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedTrustManager;

/* renamed from: X.0FS */
/* loaded from: classes.dex */
public final class C0FS extends X509ExtendedTrustManager implements C0NZ {
    public final C07V A00;

    public C0FS() {
        C0FF c0ff;
        synchronized (C0FF.class) {
            c0ff = C0FF.A02;
            if (c0ff == null) {
                c0ff = new C0FF();
                C0FF.A02 = c0ff;
            }
        }
        this.A00 = new C07V(c0ff);
    }

    @Override // p000X.C0LA
    public void AEw(X509Certificate[] x509CertificateArr, String str) {
        this.A00.AEw(x509CertificateArr, str);
    }

    @Override // p000X.C0NZ
    public void AEx(X509Certificate[] x509CertificateArr, String str, boolean z) throws CertificateException {
        this.A00.AEx(x509CertificateArr, str, z);
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
        throw new CertificateException("Client certificates not supported!");
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
        C07V c07v = this.A00;
        ((X509ExtendedTrustManager) c07v.A03).checkServerTrusted(x509CertificateArr, str, socket);
        c07v.A02(x509CertificateArr);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return this.A00.getAcceptedIssuers();
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
        throw new CertificateException("Client certificates not supported!");
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
        C07V c07v = this.A00;
        ((X509ExtendedTrustManager) c07v.A03).checkServerTrusted(x509CertificateArr, str, sSLEngine);
        c07v.A02(x509CertificateArr);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        throw new CertificateException("Client certificates not supported!");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        this.A00.checkServerTrusted(x509CertificateArr, str);
    }
}

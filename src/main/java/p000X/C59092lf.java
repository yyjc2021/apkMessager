package p000X;

import java.lang.ref.SoftReference;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: X.2lf */
/* loaded from: classes2.dex */
public final class C59092lf {
    public SoftReference A00 = new SoftReference(null);

    public static byte[][] A00(List list) {
        byte[][] bArr = new byte[list.size()][];
        for (int i = 0; i < list.size(); i++) {
            try {
                bArr[i] = ((Certificate) list.get(i)).getEncoded();
            } catch (CertificateEncodingException e) {
                C18960nH.A06(C59092lf.class, "Failed to encode Root CA", e);
            }
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0046, code lost:
    
        r5 = (javax.net.ssl.X509TrustManager) r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0032 A[Catch: all -> 0x0059, TryCatch #2 {, blocks: (B:53:0x000d, B:54:0x0015, B:66:0x0032, B:68:0x003a, B:70:0x0040, B:71:0x0043, B:61:0x001f, B:64:0x0029), top: B:85:0x000d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0049 A[Catch: all -> 0x0065, TRY_ENTER, TryCatch #0 {, blocks: (B:50:0x0002, B:74:0x0049, B:75:0x004d, B:77:0x005a, B:53:0x000d, B:54:0x0015, B:66:0x0032, B:68:0x003a, B:70:0x0040, B:71:0x0043, B:61:0x001f, B:64:0x0029), top: B:84:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x004d A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #0 {, blocks: (B:50:0x0002, B:74:0x0049, B:75:0x004d, B:77:0x005a, B:53:0x000d, B:54:0x0015, B:66:0x0032, B:68:0x003a, B:70:0x0040, B:71:0x0043, B:61:0x001f, B:64:0x0029), top: B:84:0x0002, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[][] A01() {
        X509Certificate[] acceptedIssuers;
        TrustManagerFactory trustManagerFactory;
        synchronized (this) {
            acceptedIssuers = (X509Certificate[]) this.A00.get();
            if (acceptedIssuers == null) {
                X509TrustManager x509TrustManager = null;
                try {
                    trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    try {
                        trustManagerFactory.init((KeyStore) null);
                    } catch (KeyStoreException e) {
                        e = e;
                        C18960nH.A05(C59092lf.class, "Failed to create TrustManagerFactory", e);
                        if (trustManagerFactory != null) {
                        }
                        if (x509TrustManager == null) {
                        }
                        return A00(Arrays.asList(acceptedIssuers));
                    } catch (NoSuchAlgorithmException e2) {
                        e = e2;
                        C18960nH.A05(C59092lf.class, "Failed to create TrustManagerFactory", e);
                        if (trustManagerFactory != null) {
                        }
                        if (x509TrustManager == null) {
                        }
                        return A00(Arrays.asList(acceptedIssuers));
                    }
                } catch (KeyStoreException e3) {
                    e = e3;
                    trustManagerFactory = null;
                } catch (NoSuchAlgorithmException e4) {
                    e = e4;
                    trustManagerFactory = null;
                }
                if (trustManagerFactory != null) {
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    int length = trustManagers.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        TrustManager trustManager = trustManagers[i];
                        if (trustManager instanceof X509TrustManager) {
                            break;
                        }
                        i++;
                    }
                }
                if (x509TrustManager == null) {
                    acceptedIssuers = new X509Certificate[0];
                } else {
                    acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                    this.A00 = new SoftReference(acceptedIssuers);
                }
            }
        }
        return A00(Arrays.asList(acceptedIssuers));
    }
}

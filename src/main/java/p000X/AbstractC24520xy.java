package p000X;

import android.content.res.AssetManager;
import android.util.Base64;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: X.0xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC24520xy implements X509TrustManager {
    public C0FF A00;
    public final long A01;
    public final Set A02 = AnonymousClass001.A0x();
    public final X509TrustManager A03;

    public static X509TrustManager A00() throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                return (X509TrustManager) trustManagers[0];
            }
            throw new CertificateException("Unable to create system TrustManger");
        } catch (KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            throw new IllegalStateException("Failure initializing TrustManager", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(X509Certificate[] x509CertificateArr) {
        boolean z;
        C0FF c0ff = this.A00;
        if (c0ff == null) {
            throw new CertificateException("SystemKeystore is not intialized.");
        }
        LinkedList linkedList = new LinkedList();
        X509Certificate x509Certificate = x509CertificateArr[0];
        HashMap map = c0ff.A01;
        Certificate certificate = (Certificate) map.get(x509Certificate.getSubjectX500Principal());
        if (certificate != null) {
            z = certificate.getPublicKey().equals(x509Certificate.getPublicKey());
        }
        linkedList.add(x509Certificate);
        int i = 1;
        while (i < x509CertificateArr.length) {
            X509Certificate x509Certificate2 = x509CertificateArr[i];
            X509Certificate x509Certificate3 = x509CertificateArr[i - 1];
            Certificate certificate2 = (Certificate) map.get(x509Certificate2.getSubjectX500Principal());
            if (certificate2 != null && certificate2.getPublicKey().equals(x509Certificate2.getPublicKey())) {
                z = true;
            }
            if (!x509Certificate2.getSubjectX500Principal().equals(x509Certificate3.getIssuerX500Principal())) {
                break;
            }
            try {
                x509Certificate3.verify(x509Certificate2.getPublicKey());
                linkedList.add(x509Certificate2);
                i++;
            } catch (GeneralSecurityException unused) {
            }
        }
        X509Certificate x509Certificate4 = x509CertificateArr[i - 1];
        X509Certificate x509Certificate5 = (X509Certificate) map.get(x509Certificate4.getIssuerX500Principal());
        if (x509Certificate5 != null && !x509Certificate5.getSubjectX500Principal().equals(x509Certificate4.getSubjectX500Principal())) {
            try {
                x509Certificate4.verify(x509Certificate5.getPublicKey());
                linkedList.add(x509Certificate5);
            } catch (GeneralSecurityException unused2) {
            }
        } else if (!z) {
            throw new CertificateException("Didn't find a trust anchor in chain cleanup!");
        }
        A01(Arrays.asList(linkedList.toArray(new X509Certificate[linkedList.size()])));
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        throw new CertificateException("Client certificates not supported!");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        this.A03.checkServerTrusted(x509CertificateArr, str);
        A02(x509CertificateArr);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return this.A03.getAcceptedIssuers();
    }

    public AbstractC24520xy(C0FF c0ff) throws IllegalAccessException, NoSuchAlgorithmException, KeyStoreException, CertificateException, IllegalArgumentException, InvocationTargetException {
        X509TrustManager x509TrustManagerA00;
        this.A00 = c0ff;
        try {
            try {
                x509TrustManagerA00 = A00();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new IllegalStateException("Failure reinitializing TrustManager", e);
            }
        } catch (NullPointerException unused) {
            AssetManager.class.getMethod("getSystem", null).invoke(null, null);
            x509TrustManagerA00 = A00();
        }
        this.A03 = x509TrustManagerA00;
        this.A01 = 1792090855000L;
        String[] strArr = C07W.A00;
        int i = 0;
        do {
            this.A02.add(ByteBuffer.wrap(Base64.decode(strArr[i], 0)));
            i++;
        } while (i < 18);
    }

    public void A01(List list) {
        if (System.currentTimeMillis() <= this.A01) {
            if (list.isEmpty()) {
                throw new CertificateException("pinning error: certificate chain empty");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    if (this.A02.contains(ByteBuffer.wrap(MessageDigest.getInstance("SHA-256").digest(((Certificate) it.next()).getPublicKey().getEncoded())))) {
                        return;
                    }
                } catch (NoSuchAlgorithmException e) {
                    throw new CertificateException(e);
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("pinning error, trusted chain: ");
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AnonymousClass001.A1I(sbA0k, Base64.encodeToString(((Certificate) it2.next()).getEncoded(), 0));
            }
            throw new CertificateException(sbA0k.toString());
        }
    }
}

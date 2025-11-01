package p000X;

import com.facebook.acra.util.HttpConnectionProvider;
import com.facebook.tigon.tigonhuc.HucClient;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* renamed from: X.0GW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0GW implements HttpConnectionProvider {
    public C24510xx A00;

    @Override // com.facebook.acra.util.HttpConnectionProvider
    public HttpURLConnection getConnection(URL url) throws NoSuchAlgorithmException, KeyManagementException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            C24510xx c24510xx = this.A00;
            if (c24510xx == null) {
                c24510xx = new C24510xx();
                this.A00 = c24510xx;
            }
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, c24510xx.A00, null);
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            } catch (KeyManagementException | NoSuchAlgorithmException e) {
                AbstractC23000uN.A02("lacrima", "Pinning failed", e).C3q("SocketFactory", e, null);
            }
        }
        httpURLConnection.setConnectTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
        httpURLConnection.setReadTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
        return httpURLConnection;
    }
}

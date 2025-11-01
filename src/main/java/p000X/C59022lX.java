package p000X;

import com.facebook.proxygen.HTTPClient;
import org.apache.http.HttpHost;

/* renamed from: X.2lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59022lX {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;

    public void A00(HTTPClient hTTPClient, boolean z) {
        hTTPClient.setProxy(this.A03, this.A00, "", "");
        hTTPClient.setSecureProxy(this.A04, this.A01, "", "");
        hTTPClient.setProxyDomainsRules(null, this.A02);
        if (hTTPClient.mIsSandbox != z) {
            hTTPClient.setIsSandbox(z);
        }
        hTTPClient.reInitializeIfNeeded();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(HttpHost httpHost) throws NumberFormatException {
        int i;
        if (httpHost != null) {
            this.A03 = httpHost.getHostName();
            this.A00 = httpHost.getPort();
            this.A04 = httpHost.getHostName();
            this.A01 = httpHost.getPort();
            this.A02 = "";
            return;
        }
        this.A03 = System.getProperty("http.proxyHost");
        this.A04 = System.getProperty("https.proxyHost");
        this.A02 = System.getProperty("http.nonProxyHosts");
        String property = System.getProperty("http.proxyPort");
        String property2 = System.getProperty("https.proxyPort");
        if (property != null) {
            try {
                i = Integer.parseInt(property);
                this.A00 = i;
            } catch (NumberFormatException e) {
                AbstractC19000nL.A04("LigerProxyHelper", "Failed to parse HTTP proxy port", e);
            }
            if (i < 0 || i >= 65536) {
                this.A03 = "";
                this.A00 = 0;
            }
        }
        if (property2 != null) {
            try {
                int i2 = Integer.parseInt(property2);
                this.A01 = i2;
                if (i2 >= 0 && i2 < 65536) {
                    return;
                }
            } catch (NumberFormatException e2) {
                AbstractC19000nL.A04("LigerProxyHelper", "Failed to parse HTTPS proxy port", e2);
            }
        }
        this.A04 = "";
        this.A01 = 0;
    }
}

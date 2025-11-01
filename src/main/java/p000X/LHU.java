package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.util.concurrent.SettableFuture;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LHU extends ConnectivityManager.NetworkCallback {
    public Context A00;
    public ConnectivityManager A01;
    public NKn A02;
    public C110775Hk A03;
    public SettableFuture A04;
    public Integer A05;
    public String A06;
    public String A07;
    public Map A08;
    public AtomicBoolean A09;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.net.HttpURLConnection, javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        String str;
        String str2;
        Integer num;
        Map map;
        Object obj;
        int responseCode;
        try {
            if (this.A09.getAndSet(true)) {
                return;
            }
            try {
                try {
                    str = this.A07;
                    str2 = this.A06;
                    num = this.A05;
                    map = this.A08;
                    obj = null;
                } catch (Throwable th) {
                    if ((obj instanceof HttpURLConnection) || (obj instanceof HttpsURLConnection)) {
                        ((HttpURLConnection) null).disconnect();
                    }
                    throw th;
                }
            } catch (IOException | RuntimeException e) {
                this.A04.setException(e);
            }
            try {
                boolean zEquals = num.equals(C0RG.A00);
                URLConnection uRLConnectionOpenConnection = network.openConnection(new URL(str));
                String stringBuffer = zEquals ? "POST" : "GET";
                uRLConnectionOpenConnection.setDoOutput(zEquals);
                uRLConnectionOpenConnection.setConnectTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                uRLConnectionOpenConnection.setReadTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    uRLConnectionOpenConnection.setRequestProperty(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
                try {
                    if (zEquals && !AbstractC29281Ij.A0A(str2)) {
                        C0FB c0fbA01 = C0F9.A01(uRLConnectionOpenConnection, -441275369);
                        try {
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(c0fbA01, "UTF-8");
                            try {
                                outputStreamWriter.write(str2);
                                outputStreamWriter.flush();
                                outputStreamWriter.close();
                                c0fbA01.close();
                            } finally {
                            }
                        } catch (Throwable th2) {
                            c0fbA01.close();
                            throw th2;
                        }
                    }
                    boolean z = uRLConnectionOpenConnection instanceof HttpsURLConnection;
                    if (z) {
                        ?? r0 = (HttpsURLConnection) uRLConnectionOpenConnection;
                        r0.setInstanceFollowRedirects(false);
                        r0.setRequestMethod(stringBuffer);
                        responseCode = r0.getResponseCode();
                    } else {
                        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                            throw AnonymousClass001.A0P("Unknown connection type");
                        }
                        ?? r02 = (HttpURLConnection) uRLConnectionOpenConnection;
                        r02.setInstanceFollowRedirects(false);
                        r02.setRequestMethod(stringBuffer);
                        responseCode = r02.getResponseCode();
                    }
                    stringBuffer = new StringBuffer();
                    BufferedReader bufferedReaderA0y = AbstractC44812L6r.A0y(C0F9.A00(uRLConnectionOpenConnection, -1333262618));
                    while (true) {
                        try {
                            String line = bufferedReaderA0y.readLine();
                            if (line == null) {
                                break;
                            } else {
                                stringBuffer.append(line);
                            }
                        } catch (Throwable th3) {
                            bufferedReaderA0y.close();
                            throw th3;
                        }
                    }
                    bufferedReaderA0y.close();
                    String string = stringBuffer.toString();
                    MQS mqs = new MQS();
                    mqs.A01 = string;
                    mqs.A00 = responseCode;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if ((uRLConnectionOpenConnection instanceof HttpURLConnection) || z) {
                        ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                    }
                    this.A04.set(mqs);
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(stringBuffer, th4);
                }
            } catch (IOException | RuntimeException e2) {
                throw e2;
            }
        } finally {
            try {
                this.A01.unregisterNetworkCallback(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        if (this.A09.getAndSet(true)) {
            return;
        }
        this.A04.setException(AnonymousClass001.A0H("Network unavailable"));
        this.A01.unregisterNetworkCallback(this);
    }
}

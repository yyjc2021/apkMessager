package p000X;

import com.facebook.tigon.iface.TigonErrorCode;
import com.facebook.tigon.iface.TigonRequest;
import com.facebook.tigon.tigonhuc.HucBodyStream;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.tigon.tigonhuc.TigonHucBodyProvider;
import com.facebook.tigon.tigonhuc.TigonHucCallbackForwarder;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.security.cert.Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes9.dex */
public final class OFA implements Runnable {
    public static final String __redex_internal_original_name = "HucClient$startRequest$requestTask$1";
    public final /* synthetic */ TigonRequest A00;
    public final /* synthetic */ HucClient A01;
    public final /* synthetic */ TigonHucBodyProvider A02;
    public final /* synthetic */ TigonHucCallbackForwarder A03;

    public OFA(TigonRequest tigonRequest, HucClient hucClient, TigonHucBodyProvider tigonHucBodyProvider, TigonHucCallbackForwarder tigonHucCallbackForwarder) {
        this.A00 = tigonRequest;
        this.A03 = tigonHucCallbackForwarder;
        this.A01 = hucClient;
        this.A02 = tigonHucBodyProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0234: IGET (r3 I:com.facebook.tigon.tigonhuc.TigonHucCallbackForwarder) = (r6 I:X.OFA) X.OFA.A03 com.facebook.tigon.tigonhuc.TigonHucCallbackForwarder, block:B:121:0x0234 */
    /* JADX WARN: Type inference failed for: r3v12, types: [X.0FV] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.OFA] */
    @Override // java.lang.Runnable
    public final void run() throws IOException, NumberFormatException {
        ?? r6;
        TigonHucCallbackForwarder tigonHucCallbackForwarder;
        int i;
        String str;
        int i2;
        InputStream errorStream;
        HttpsURLConnection httpsURLConnection;
        TigonHucBodyProvider tigonHucBodyProvider;
        try {
            try {
                TigonRequest tigonRequest = this.A00;
                URL url = new URL(tigonRequest.url());
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                C24750yX.A0K(uRLConnectionOpenConnection, AnonymousClass000.A00(319));
                ?? A00 = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    try {
                        long jConnectionTimeoutMS = tigonRequest.connectionTimeoutMS();
                        A00.setConnectTimeout((jConnectionTimeoutMS == 0 || Long.valueOf(jConnectionTimeoutMS) == null) ? HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS : (int) jConnectionTimeoutMS);
                        long jIdleTimeoutMS = tigonRequest.idleTimeoutMS();
                        A00.setReadTimeout((jIdleTimeoutMS == 0 || Long.valueOf(jIdleTimeoutMS) == null) ? HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS : (int) jIdleTimeoutMS);
                        A00.setUseCaches(false);
                        A00.setDoInput(true);
                        A00.setInstanceFollowRedirects(false);
                        if ("https".equals(url.getProtocol())) {
                            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) A00;
                            HucClient hucClient = this.A01;
                            SSLSocketFactory sSLSocketFactory = hucClient.sslSocketFactory;
                            if (sSLSocketFactory != null) {
                                httpsURLConnection2.setSSLSocketFactory(sSLSocketFactory);
                            }
                            httpsURLConnection2.setHostnameVerifier(hucClient.hostnameVerifier);
                        }
                        Iterator itA12 = AnonymousClass001.A12(tigonRequest.headers());
                        long j = -1;
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            if (j == -1 && C24750yX.A04((String) entryA13.getKey()).equals("content-length")) {
                                j = Long.parseLong(AnonymousClass001.A0i(entryA13));
                            }
                            A00.addRequestProperty(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                        A00.setRequestMethod(tigonRequest.method());
                        if (C24750yX.areEqual(A00.getRequestMethod(), "POST") && (tigonHucBodyProvider = this.A02) != null) {
                            A00.setDoOutput(true);
                            if (j == -1) {
                                A00.setChunkedStreamingMode(0);
                            } else {
                                A00.setFixedLengthStreamingMode(j);
                            }
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(C0F9.A01(A00, -222769129));
                            TigonHucCallbackForwarder tigonHucCallbackForwarder2 = this.A03;
                            try {
                                tigonHucBodyProvider.beginStream(new HucBodyStream(bufferedOutputStream, countDownLatch, j, tigonHucCallbackForwarder2));
                                if (!countDownLatch.await(120L, TimeUnit.SECONDS)) {
                                    tigonHucCallbackForwarder2.onError(TigonErrorCode.TRANSIENT_ERROR.value, "HucClient", 3, "Timed out uploading request body");
                                    bufferedOutputStream.close();
                                    return;
                                }
                                bufferedOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(bufferedOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        C0F9.A02(A00, 405908572);
                        HucClient.CertificatePinner certificatePinner = this.A01.certificatePinner;
                        if (certificatePinner != null && (A00 instanceof HttpsURLConnection) && (httpsURLConnection = (HttpsURLConnection) A00) != null) {
                            String host = url.getHost();
                            if (host == null) {
                                throw AnonymousClass001.A0L("Host cannot be null");
                            }
                            Certificate[] serverCertificates = httpsURLConnection.getServerCertificates();
                            C24750yX.A0C(serverCertificates);
                            certificatePinner.checkCertificates(host, serverCertificates);
                        }
                        int responseCode = A00.getResponseCode();
                        if (responseCode == -1) {
                            this.A03.onError(TigonErrorCode.TRANSIENT_ERROR.value, "HucClient", 1, "Could not retrieve response code from HttpUrlConnection");
                            return;
                        }
                        Map<String, List<String>> headerFields = A00.getHeaderFields();
                        C24750yX.A0C(headerFields);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        Iterator itA122 = AnonymousClass001.A12(headerFields);
                        while (itA122.hasNext()) {
                            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                            if (AnonymousClass001.A0j(entryA132) != null) {
                                AbstractC93754aD.A1P(linkedHashMapA10, entryA132);
                            }
                        }
                        LinkedHashMap linkedHashMapA102 = AbstractC36438HSt.A10(linkedHashMapA10);
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA10);
                            Object key = entryA0z.getKey();
                            List list = (List) entryA0z.getValue();
                            linkedHashMapA102.put(key, list != null ? AbstractC12100Xa.A0j(list) : C17700kr.A00);
                        }
                        TigonHucCallbackForwarder tigonHucCallbackForwarder3 = this.A03;
                        tigonHucCallbackForwarder3.onResponse(responseCode, linkedHashMapA102);
                        String requestMethod = A00.getRequestMethod();
                        C24750yX.A0C(requestMethod);
                        if (!requestMethod.equals("HEAD") && (100 > responseCode || (responseCode >= 200 && responseCode != 204 && responseCode != 304))) {
                            try {
                                A00 = C0F9.A00(A00, 665044123);
                                errorStream = A00;
                            } catch (IOException unused) {
                                errorStream = A00.getErrorStream();
                            }
                            byte[] bArr = new byte[4096];
                            while (true) {
                                try {
                                    int i3 = errorStream.read(bArr);
                                    if (i3 == -1) {
                                        break;
                                    } else {
                                        tigonHucCallbackForwarder3.onBody(bArr, i3);
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        C0GM.A00(errorStream, th3);
                                        throw th4;
                                    }
                                }
                            }
                            errorStream.close();
                        }
                        tigonHucCallbackForwarder3.onEOM();
                    } catch (IllegalArgumentException e) {
                        tigonHucCallbackForwarder = this.A03;
                        i = TigonErrorCode.FATAL_ERROR.value;
                        String message = e.getMessage();
                        str = message != null ? message : "";
                        i2 = 7;
                        tigonHucCallbackForwarder.onError(i, "HucClient", i2, str);
                    } catch (InterruptedException unused2) {
                        AnonymousClass001.A16();
                        this.A03.onError(TigonErrorCode.CANCEL.value, "HucClient", 4, "Request cancelled");
                    } catch (Exception e2) {
                        tigonHucCallbackForwarder = this.A03;
                        i = TigonErrorCode.TRANSIENT_ERROR.value;
                        String message2 = e2.getMessage();
                        str = message2 != null ? message2 : "";
                        i2 = 5;
                        tigonHucCallbackForwarder.onError(i, "HucClient", i2, str);
                    }
                } catch (IOException e3) {
                    TigonHucCallbackForwarder tigonHucCallbackForwarder4 = this.A03;
                    int i4 = TigonErrorCode.TRANSIENT_ERROR.value;
                    String message3 = e3.getMessage();
                    tigonHucCallbackForwarder4.onError(i4, "HucClient", 1, message3 != null ? message3 : "");
                }
            } catch (MalformedURLException | ProtocolException e4) {
                tigonHucCallbackForwarder = r6.A03;
                i = TigonErrorCode.FATAL_ERROR.value;
                String message4 = e4.getMessage();
                str = message4 != null ? message4 : "";
                i2 = 2;
            }
        } catch (IOException e5) {
            tigonHucCallbackForwarder = this.A03;
            i = TigonErrorCode.TRANSIENT_ERROR.value;
            String message5 = e5.getMessage();
            str = message5 != null ? message5 : "";
            i2 = 6;
        }
    }
}

package p000X;

import android.util.Base64;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.DeflaterOutputStream;

/* renamed from: X.10Z */
/* loaded from: classes.dex */
public final class C10Z {
    public C251710a A00;
    public String A01;
    public String A02;

    public int A00(String str) throws IOException {
        String str2;
        String str3;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("format", "json");
        mapA0w.put("access_token", this.A01);
        if (str == null) {
            try {
                C18960nH.A0F("AnalyticsHttpClient", "Json data cannot be null");
            } catch (IOException e) {
                C18960nH.A0Q("AnalyticsHttpClient", e, "Unable to compress message to Json object, using original message");
                mapA0w.put("message", str);
            }
        }
        byte[] bytes = str.getBytes("UTF-8");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        deflaterOutputStream.write(bytes);
        deflaterOutputStream.close();
        mapA0w.put("message", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2));
        mapA0w.put("compressed", ConstantsKt.CAMERA_ID_BACK);
        C251710a c251710a = this.A00;
        String str4 = this.A02;
        int responseCode = -1;
        try {
        } catch (MalformedURLException e2) {
            e = e2;
            str2 = "AnalyticsService";
            str3 = "Logging end point malformed";
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL((String) c251710a.A00.get()).openConnection();
            httpURLConnection.setConnectTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            try {
                try {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    httpURLConnection.setRequestProperty("User-Agent", str4);
                    httpURLConnection.setRequestProperty("X-FB-HTTP-Engine", "MQTT Analytics");
                    try {
                        DataOutputStream dataOutputStream = new DataOutputStream(C0F9.A01(httpURLConnection, 133641169));
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        Iterator itA10 = AnonymousClass001.A10(mapA0w);
                        while (itA10.hasNext()) {
                            try {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                if (sbA0k.length() != 0) {
                                    sbA0k.append("&");
                                }
                                try {
                                    sbA0k.append(URLEncoder.encode(AnonymousClass001.A0j(entryA13), "UTF-8"));
                                    sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                    sbA0k.append(URLEncoder.encode(AnonymousClass001.A0i(entryA13), "UTF-8"));
                                } catch (UnsupportedEncodingException e3) {
                                    C18960nH.A0Q("AnalyticsService", e3, "");
                                    dataOutputStream.close();
                                    return responseCode;
                                }
                            } catch (Throwable th) {
                                dataOutputStream.close();
                                throw th;
                            }
                        }
                        try {
                            dataOutputStream.writeBytes(sbA0k.toString());
                            dataOutputStream.flush();
                            dataOutputStream.close();
                            responseCode = httpURLConnection.getResponseCode();
                        } catch (IOException e4) {
                            C18960nH.A0Q("AnalyticsService", e4, "Failed to write to output stream");
                            dataOutputStream.close();
                            return responseCode;
                        }
                    } catch (IOException | SecurityException e5) {
                        C18960nH.A0Q("AnalyticsService", e5, "Unable to create output stream");
                    }
                } catch (IOException e6) {
                    C18960nH.A0Q("AnalyticsService", e6, "");
                }
                return responseCode;
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e7) {
            e = e7;
            str2 = "AnalyticsService";
            str3 = "Failed to open http connection";
            C18960nH.A0Q(str2, e, str3);
            return -1;
        }
    }
}

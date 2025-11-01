package p000X;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.SRn */
/* loaded from: classes11.dex */
public final class C56684SRn extends AbstractC56687SRq {
    public static final byte[] A02 = "\n".getBytes();
    public C58422TEq A00;
    public String A01;

    public static final int A00(C56684SRn c56684SRn, URL url, byte[] bArr) throws IOException {
        C1ZW.A02(bArr);
        int length = bArr.length;
        HttpURLConnection httpURLConnectionA02 = null;
        TVA.A0E(c56684SRn, Integer.valueOf(length), url, null, "POST bytes, url", 3);
        if (Log.isLoggable((String) AbstractC58317T9i.A0D.A00, 2)) {
            c56684SRn.A0H("Post payload\n", new String(bArr));
        }
        C0FB c0fbA01 = null;
        try {
            try {
                ((TVA) c56684SRn).A00.A00.getPackageName();
                httpURLConnectionA02 = A02(c56684SRn, url);
                httpURLConnectionA02.setDoOutput(true);
                httpURLConnectionA02.setFixedLengthStreamingMode(length);
                C0F9.A02(httpURLConnectionA02, -342800347);
                c0fbA01 = C0F9.A01(httpURLConnectionA02, -313428621);
                c0fbA01.write(bArr);
                A03(c56684SRn, httpURLConnectionA02);
                int responseCode = httpURLConnectionA02.getResponseCode();
                if (responseCode == 200) {
                    AbstractC56687SRq.A07(c56684SRn);
                }
                c56684SRn.A0I("POST status", Integer.valueOf(responseCode));
                try {
                    c0fbA01.close();
                } catch (IOException e) {
                    c56684SRn.A0K("Error closing http post connection output stream", e);
                }
                httpURLConnectionA02.disconnect();
                return responseCode;
            } catch (IOException e2) {
                c56684SRn.A0J("Network POST connection error", e2);
                if (c0fbA01 != null) {
                    try {
                        c0fbA01.close();
                    } catch (IOException e3) {
                        c56684SRn.A0K("Error closing http post connection output stream", e3);
                    }
                }
                if (httpURLConnectionA02 == null) {
                    return 0;
                }
                httpURLConnectionA02.disconnect();
                return 0;
            }
        } finally {
        }
    }

    public static final String A01(TMI tmi, C56684SRn c56684SRn, boolean z) throws NumberFormatException {
        C1ZW.A02(tmi);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        try {
            Map map = tmi.A04;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                if (!"ht".equals(strA0j) && !"qt".equals(strA0j) && !"AppUID".equals(strA0j) && !"z".equals(strA0j) && !"_gmsv".equals(strA0j)) {
                    A04(strA0j, AnonymousClass001.A0i(entryA13), sbA0k);
                }
            }
            long j = tmi.A02;
            A04("ht", String.valueOf(j), sbA0k);
            A04("qt", String.valueOf(System.currentTimeMillis() - j), sbA0k);
            if (z) {
                String str = ConstantsKt.CAMERA_ID_FRONT;
                C1ZW.A04("_s");
                C1ZW.A08(!"_s".startsWith("&"), "Short param name required");
                String strA0c = AnonymousClass001.A0c("_s", map);
                if (strA0c != null) {
                    str = strA0c;
                }
                long j2 = 0;
                try {
                    j2 = Long.parseLong(str);
                } catch (NumberFormatException unused) {
                }
                A04("z", j2 != 0 ? String.valueOf(j2) : String.valueOf(tmi.A01), sbA0k);
            }
            return sbA0k.toString();
        } catch (UnsupportedEncodingException e) {
            c56684SRn.A0K("Failed to encode name or value", e);
            return null;
        }
    }

    public static final HttpURLConnection A02(C56684SRn c56684SRn, URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain http connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setConnectTimeout(AnonymousClass001.A01(AbstractC58317T9i.A02.A00));
        httpURLConnection.setReadTimeout(AnonymousClass001.A01(AbstractC58317T9i.A03.A00));
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("User-Agent", c56684SRn.A01);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0017, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0018, code lost:
    
        r4.A0K("Error closing http connection input stream", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x001b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C56684SRn c56684SRn, HttpURLConnection httpURLConnection) throws IOException {
        C0FV c0fvA00 = C0F9.A00(httpURLConnection, -1939423162);
        try {
            do {
            } while (c0fvA00.read(new byte[1024]) > 0);
            c0fvA00.close();
        } catch (Throwable th) {
            try {
                c0fvA00.close();
                throw th;
            } catch (IOException e) {
                c56684SRn.A0K("Error closing http connection input stream", e);
                throw th;
            }
        }
    }

    public static void A04(String str, String str2, StringBuilder sb) {
        if (sb.length() != 0) {
            sb.append('&');
        }
        sb.append(URLEncoder.encode(str, "UTF-8"));
        sb.append('=');
        sb.append(URLEncoder.encode(str2, "UTF-8"));
    }

    public final boolean A0O() {
        C58400TDc.A00();
        A0N();
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((TVA) this).A00.A00.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return true;
            }
        } catch (SecurityException unused) {
        }
        TVA.A0F(this, "No network connectivity", 2);
        return false;
    }
}

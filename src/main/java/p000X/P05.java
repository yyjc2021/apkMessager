package p000X;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes10.dex */
public final class P05 extends C4GP {
    public int A00;
    public final C0Js A01;
    public final ExecutorService A02;

    public P05(int i) {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        this.A02 = Executors.newFixedThreadPool(3);
        this.A01 = realtimeSinceBootClock;
        this.A00 = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpURLConnection A00(Uri uri, P05 p05, int i) throws IOException {
        boolean z;
        boolean z2;
        Object[] objArrA1a;
        String str;
        Uri uri2 = C0CP.A00;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
            httpURLConnection.setConnectTimeout(p05.A00);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 200) {
                z = responseCode < 300;
            }
            if (z) {
                return httpURLConnection;
            }
            if (responseCode != 307 && responseCode != 308) {
                switch (responseCode) {
                    case MapboxConstants.ANIMATION_DURATION /* 300 */:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        z2 = false;
                        break;
                }
            } else {
                z2 = true;
            }
            if (!z2) {
                httpURLConnection.disconnect();
                throw AnonymousClass001.A0H(String.format("Image URL %s returned HTTP code %d", AnonymousClass001.A1a(uri.toString(), responseCode)));
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            Uri uri3 = headerField == null ? null : Uri.parse(headerField);
            String scheme = uri.getScheme();
            if (i <= 0) {
                if (i == 0) {
                    objArrA1a = new Object[]{uri.toString()};
                    str = "URL %s follows too many redirects";
                }
                throw AbstractC50864Ofz.A0n(str, Locale.getDefault(), objArrA1a);
            }
            if (uri3 != null && !AbstractC54002ao.A01(uri3.getScheme(), scheme)) {
                return A00(uri3, p05, i - 1);
            }
            objArrA1a = AnonymousClass001.A1a(uri.toString(), responseCode);
            str = "URL %s returned %d without a valid redirect";
            throw AbstractC50864Ofz.A0n(str, Locale.getDefault(), objArrA1a);
        } catch (MalformedURLException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ C4N3 A07(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        return new P08(interfaceC877346o, c4Hb);
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ Map A08(C4N3 c4n3, int i) {
        P08 p08 = (P08) c4n3;
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(p08.A01 - p08.A02));
        map.put("fetch_time", Long.toString(p08.A00 - p08.A01));
        map.put("total_time", Long.toString(p08.A00 - p08.A02));
        map.put(C18M.A00(458), Integer.toString(i));
        return map;
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ void A09(C4N3 c4n3, int i) {
        ((P08) c4n3).A00 = this.A01.now();
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ void A0A(C4N3 c4n3, InterfaceC55861RrF interfaceC55861RrF) {
        P08 p08 = (P08) c4n3;
        p08.A02 = this.A01.now();
        p08.A03.A5V(new P06(this, interfaceC55861RrF, this.A02.submit(new RTL(p08, this, interfaceC55861RrF))));
    }

    public P05() {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        this.A02 = Executors.newFixedThreadPool(3);
        this.A01 = realtimeSinceBootClock;
    }
}

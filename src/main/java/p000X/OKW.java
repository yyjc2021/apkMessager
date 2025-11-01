package p000X;

import android.net.Uri;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class OKW extends Thread {
    public static final String __redex_internal_original_name = "zza";
    public final /* synthetic */ Map A00;

    public OKW(Map map) {
        this.A00 = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.A00;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            builderBuildUpon.appendQueryParameter(strA0h, AnonymousClass001.A0c(strA0h, map));
        }
        String strA0U = AbstractC44811L6q.A0U(builderBuildUpon);
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) AbstractC44812L6r.A17(strA0U);
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode < 200 || responseCode >= 300) {
                        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(strA0U) + 65);
                        sbA0l.append("Received non-success response code ");
                        sbA0l.append(responseCode);
                        Log.w("HttpUrlPinger", C18P.A0n(" from pinging URL: ", strA0U, sbA0l));
                    }
                } finally {
                    httpURLConnection.disconnect();
                }
            } catch (IndexOutOfBoundsException e) {
                String message = e.getMessage();
                StringBuilder sbA0k = AbstractC44813L6s.A0k(C18O.A04(strA0U) + 32, C18O.A04(message));
                AnonymousClass001.A1F("Error while parsing ping URL: ", strA0U, ". ", sbA0k);
                Log.w("HttpUrlPinger", AnonymousClass001.A0e(message, sbA0k), e);
            }
        } catch (IOException | RuntimeException e2) {
            String message2 = e2.getMessage();
            StringBuilder sbA0k2 = AbstractC44813L6s.A0k(C18O.A04(strA0U) + 27, C18O.A04(message2));
            AnonymousClass001.A1F("Error while pinging URL: ", strA0U, ". ", sbA0k2);
            Log.w("HttpUrlPinger", AnonymousClass001.A0e(message2, sbA0k2), e2);
        }
    }
}

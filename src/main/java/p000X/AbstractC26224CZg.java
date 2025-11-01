package p000X;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;

/* renamed from: X.CZg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26224CZg {
    public static final boolean A00() throws IOException {
        HttpURLConnection httpURLConnectionA12 = AbstractC22362AkN.A12("https://connectivitycheck.gstatic.com/generate_204");
        httpURLConnectionA12.setConnectTimeout(5000);
        httpURLConnectionA12.setReadTimeout(5000);
        try {
            C24750yX.A0C(String.format("probe succeeded %s", Arrays.copyOf(new Object[]{String.valueOf(httpURLConnectionA12.getResponseCode())}, 1)));
            return true;
        } catch (Exception e) {
            C24750yX.A0C(String.format("probe failed %s", Arrays.copyOf(new Object[]{e.getMessage()}, 1)));
            return false;
        }
    }
}

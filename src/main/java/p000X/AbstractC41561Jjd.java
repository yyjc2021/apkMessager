package p000X;

import android.net.Uri;
import java.util.regex.Pattern;

/* renamed from: X.Jjd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41561Jjd {
    public static final Pattern A01 = AbstractC36436HSr.A0s("^([a-zA-Z0-9-]+\\.)*giphy\\.com$", 2);
    public static final Pattern A02 = AbstractC36436HSr.A0s("^([a-zA-Z0-9-]+\\.)*klipy\\.com$", 2);
    public static final Pattern A03 = AbstractC36436HSr.A0s("^([a-zA-Z0-9-]+\\.)*tenor\\.co$", 2);
    public static final Pattern A00 = AbstractC36436HSr.A0s("^([a-zA-Z0-9-]+\\.)*(fbcdn\\.net|facebook\\.com|fb\\.com)$", 2);

    public static final String A00(Uri uri) {
        String host;
        return (uri == null || (host = uri.getHost()) == null) ? "Unknown" : C18O.A1V(host, A01) ? "Giphy" : C18O.A1V(host, A02) ? "Klipy" : C18O.A1V(host, A03) ? "Tenor" : C18O.A1V(host, A00) ? C18M.A00(63) : "Unknown";
    }
}

package p000X;

import android.net.Uri;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public abstract class GST {
    public static final Pattern A00 = Pattern.compile("^/l/([a-zA-Z0-9_.-]*)(?:;|/)(.*)$");

    public static Uri A00(Uri uri) {
        Uri uriA02 = A02(uri, Integer.MAX_VALUE, true);
        return uriA02 != null ? !C53A.A04(uriA02) ? uriA02 : A03(uriA02, true) : uri;
    }

    public static Uri A01(Uri uri) {
        Uri uriA02 = A02(uri, Integer.MAX_VALUE, false);
        return !C53A.A04(uriA02) ? uriA02 : A03(uriA02, false);
    }

    public static Uri A02(Uri uri, int i, boolean z) {
        if (C53A.A04(uri)) {
            int i2 = 0;
            while (true) {
                Uri uriA03 = A03(uri, z);
                if (!C53A.A04(uriA03) || uri.equals(uriA03) || (i2 = i2 + 1) >= i) {
                    break;
                }
                uri = uriA03;
            }
        }
        return uri;
    }

    public static Uri A03(Uri uri, boolean z) {
        String queryParameter;
        if (uri.getPath().startsWith("/l/")) {
            Matcher matcher = A00.matcher(uri.getPath());
            if (matcher.matches()) {
                queryParameter = matcher.group(2);
            }
        }
        queryParameter = uri.getQueryParameter("u");
        if (queryParameter == null) {
            return uri;
        }
        Uri uri2 = Uri.parse(queryParameter);
        if (uri2.getScheme() == null) {
            uri2 = Uri.parse(AbstractC10760Rg.A0Z("http://", queryParameter));
        }
        String scheme = uri2.getScheme();
        return (!z || scheme == null || scheme.toLowerCase(Locale.ROOT).startsWith("http")) ? uri2 : uri;
    }

    public static boolean A04(Uri uri) {
        String path = uri.getPath();
        return path.equals("/l.php") || path.startsWith("/si/ajax/l/") || uri.getPath().startsWith("/l/");
    }
}

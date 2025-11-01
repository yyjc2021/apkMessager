package p000X;

import android.net.Uri;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes7.dex */
public abstract class GLV {
    public static Uri A00(Uri uri, String str) throws UnsupportedEncodingException {
        String queryParameter;
        if (A01(uri) && (queryParameter = uri.getQueryParameter("u")) != null) {
            uri = C0C4.A02(new AnonymousClass154(), queryParameter);
        }
        if (TextUtils.isEmpty(str)) {
            return uri;
        }
        try {
            str = URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            AbstractC19000nL.A04("HorizonLinkLauncher", "Failed to URL encode referer", e);
        }
        return AbstractC22356AkH.A0A(uri.buildUpon(), "r", str);
    }

    public static boolean A01(Uri uri) {
        if (C0CU.A06(uri)) {
            return true;
        }
        try {
            return !TextUtils.isEmpty(uri.getQueryParameter("u"));
        } catch (Exception e) {
            AbstractC19000nL.A04("HorizonLinkLauncher", "Failed to get query parameter from URI", e);
            return false;
        }
    }

    public static boolean A02(String str, String str2) {
        String host;
        String queryParameter;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uriA02 = Uri.parse(str2);
        if (A01(uriA02) && (queryParameter = uriA02.getQueryParameter("u")) != null) {
            uriA02 = C0C4.A02(new AnonymousClass154(), queryParameter);
        }
        if (uriA02 == null || (host = uriA02.getHost()) == null) {
            return false;
        }
        for (String str3 : str.split("[,; ]+")) {
            if (!TextUtils.isEmpty(str3) && host.equals(str3)) {
                return true;
            }
        }
        return false;
    }
}

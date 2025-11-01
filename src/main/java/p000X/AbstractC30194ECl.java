package p000X;

import android.net.Uri;

/* renamed from: X.ECl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30194ECl {
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Uri A00(String str) {
        boolean z;
        if (str == null) {
            return null;
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            return null;
        }
        if (uriA04.getHost() == null) {
            z = false;
        } else {
            String host = uriA04.getHost();
            if (host == null) {
                C24750yX.A0F(host);
            }
            String strA04 = C24750yX.A04(host);
            int length = strA04.length() - "m.me".length();
            if (strA04.endsWith("m.me") && (length == 0 || strA04.codePointAt(length - 1) == 46)) {
                z = true;
            }
        }
        if (z) {
            return uriA04;
        }
        String queryParameter = uriA04.getQueryParameter("target_url");
        if (queryParameter != null) {
            return Uri.parse(queryParameter);
        }
        return null;
    }
}

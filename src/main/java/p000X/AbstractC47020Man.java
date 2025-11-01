package p000X;

import android.net.Uri;
import android.webkit.URLUtil;

/* renamed from: X.Man, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47020Man {
    public static final String A00(String str) {
        Uri uriA01;
        String authority;
        if (str != null && str.length() != 0 && (uriA01 = NQ1.A01(str)) != null) {
            String strA03 = C24750yX.A03(NQ1.A00(uriA01, new AnonymousClass154()));
            if (URLUtil.isHttpsUrl(strA03)) {
                Uri uriA012 = NQ1.A01(strA03);
                if (uriA012 == null || (authority = uriA012.getAuthority()) == null) {
                    authority = "";
                }
                if (authority.length() != 0) {
                    return strA03;
                }
            }
        }
        return "";
    }
}

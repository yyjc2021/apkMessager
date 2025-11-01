package p000X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.CbZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26322CbZ {
    public static final String A00(Uri uri) {
        String str;
        if (uri != null) {
            List<String> pathSegments = uri.getPathSegments();
            String str2 = pathSegments != null ? (String) AbstractC12100Xa.A0a(pathSegments, 1) : null;
            List<String> pathSegments2 = uri.getPathSegments();
            if (pathSegments2 != null && (str = (String) AbstractC12100Xa.A0a(pathSegments2, 2)) != null && str2 != null) {
                return AbstractC10760Rg.A0b(str2, str, '/');
            }
            List<String> pathSegments3 = uri.getPathSegments();
            if (pathSegments3 != null) {
                return (String) AbstractC12100Xa.A0a(pathSegments3, 1);
            }
        }
        return null;
    }
}

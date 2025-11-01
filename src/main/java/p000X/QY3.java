package p000X;

import android.net.Uri;
import android.os.SystemClock;
import java.util.List;

/* loaded from: classes10.dex */
public final class QY3 {
    public static final QY3 A00 = new QY3();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[PHI: r1
      0x0041: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:15:0x003f, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00(Uri uri) {
        String strValueOf;
        String strValueOf2 = String.valueOf(SystemClock.elapsedRealtime());
        if (uri != null) {
            String strA03 = C24750yX.A03(uri);
            if (C24750yX.A0W("msys://com.facebook.orca", 1, strA03)) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() >= 2 && (strValueOf = C18N.A0w(pathSegments, 1)) != null) {
                    return strValueOf;
                }
            } else {
                strValueOf = String.valueOf(uri.getQueryParameter(C24750yX.A0W("msys://ae-media", 1, strA03) ? "sha256" : "content_token"));
                if (strValueOf.length() > 0) {
                }
            }
        }
        return strValueOf2;
    }
}

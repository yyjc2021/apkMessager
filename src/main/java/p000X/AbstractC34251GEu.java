package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.GEu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34251GEu {
    @NeverInline
    public static final String A00(String str) {
        return C24750yX.A03(ECI.A0B().authority("m.me").appendPath("j").appendPath(str).build());
    }

    public static final String A01(String str) {
        List<String> pathSegments;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        Object objA0a = (uriA04 == null || (pathSegments = uriA04.getPathSegments()) == null) ? null : AbstractC12100Xa.A0a(pathSegments, 0);
        if (!C24750yX.areEqual(objA0a, "j")) {
            if (C24750yX.areEqual(objA0a, "channel")) {
                return AbstractC18130li.A0H(str, "channel/", str);
            }
            return null;
        }
        List<String> pathSegments2 = uriA04.getPathSegments();
        if (pathSegments2 != null) {
            return (String) AbstractC12100Xa.A0a(pathSegments2, 1);
        }
        return null;
    }
}

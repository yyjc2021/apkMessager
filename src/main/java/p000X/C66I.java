package p000X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.66I, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C66I {
    public static final long A00(Uri uri) {
        C24750yX.A0G(uri, 0);
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.isEmpty()) {
            pathSegments = null;
        }
        if (pathSegments == null) {
            return -1L;
        }
        try {
            Object objA0U = AbstractC12100Xa.A0U(pathSegments);
            C24750yX.A0C(objA0U);
            return Long.parseLong((String) objA0U);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final boolean A01(Uri uri) {
        C24750yX.A0G(uri, 0);
        String host = uri.getHost();
        if (host != null) {
            return host.endsWith("tam-attachment");
        }
        return false;
    }
}

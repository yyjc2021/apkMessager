package p000X;

import android.net.Uri;

/* renamed from: X.FkC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33113FkC {
    public static final boolean A00(Uri uri) {
        String host = uri.getHost();
        return "instagram".equalsIgnoreCase(uri.getScheme()) || "instagram.com".equalsIgnoreCase(host) || "www.instagram.com".equalsIgnoreCase(host) || "aistudio.instagram.com".equalsIgnoreCase(uri.getHost());
    }
}

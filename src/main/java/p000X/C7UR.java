package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7UR, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UR {
    @NeverInline
    public static final boolean A00(Uri uri) {
        String host = uri.getHost();
        return "meta-ai".equalsIgnoreCase(uri.getScheme()) || "meta.ai".equalsIgnoreCase(host) || "www.meta.ai".equalsIgnoreCase(host);
    }
}

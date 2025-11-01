package p000X;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: X.6L4, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6L4 {
    public static boolean A00(Uri uri) {
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            return false;
        }
        return TextUtils.isEmpty(uri.getScheme()) || "file".equals(uri.getScheme()) || "content".equals(uri.getScheme()) || "android.resource".equals(uri.getScheme());
    }
}

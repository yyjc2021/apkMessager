package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9zR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C210169zR {
    @NeverInline
    public static final String A00(String str) {
        if (str.length() == 0) {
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
        String queryParameter = uriA04.getQueryParameter("directory_section_type");
        return (queryParameter == null || queryParameter.length() == 0) ? uriA04.getQueryParameter("profile_field_type") : queryParameter;
    }
}

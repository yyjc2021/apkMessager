package p000X;

import android.net.Uri;

/* loaded from: classes7.dex */
public abstract class FiH {
    public static final boolean A00(Uri uri) {
        String str;
        return (uri.getAuthority() == null || !C24750yX.areEqual(uri.getAuthority(), "business_extensions") || uri.getPathSegments() == null || uri.getPathSegments().size() != 1 || (str = uri.getPathSegments().get(0)) == null || str.length() == 0) ? false : true;
    }
}

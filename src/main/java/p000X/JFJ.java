package p000X;

import android.net.Uri;

/* loaded from: classes8.dex */
public abstract class JFJ {
    public static final Uri A00(Uri uri) {
        String query = uri.getQuery();
        Uri uriBuild = new Uri.Builder().scheme(uri.getScheme()).path(uri.getPath()).authority(uri.getAuthority()).query(query != null ? AbstractC10760Rg.A0b(query, "source=xma", '&') : "source=xma").fragment(uri.getFragment()).build();
        C24750yX.A0C(uriBuild);
        return uriBuild;
    }
}

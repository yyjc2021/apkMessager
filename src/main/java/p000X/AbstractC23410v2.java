package p000X;

import android.net.Uri;

/* renamed from: X.0v2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23410v2 {
    public static Uri A00(String... strArr) {
        Uri.Builder builderAuthority;
        Uri.Builder builderScheme = new Uri.Builder().scheme("https");
        if (builderScheme == null || (builderAuthority = builderScheme.authority("b-www.facebook.com")) == null) {
            return C0C4.A04("");
        }
        int i = 0;
        do {
            builderAuthority.appendPath(strArr[i]);
            i++;
        } while (i < 2);
        builderAuthority.appendPath("");
        return builderAuthority.build();
    }
}

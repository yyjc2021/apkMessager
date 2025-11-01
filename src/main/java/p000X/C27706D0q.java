package p000X;

import android.net.Uri;

/* renamed from: X.D0q, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27706D0q {
    public static final Uri A00(Uri uri) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        Uri uriBuild;
        if (uri != null && (builderBuildUpon = uri.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("caller_is_syncadapter", "true")) != null && (uriBuild = builderAppendQueryParameter.build()) != null) {
            return uriBuild;
        }
        Uri uri2 = Uri.EMPTY;
        C24750yX.A0D(uri2);
        return uri2;
    }
}

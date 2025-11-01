package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.content.pm.PackageManager;
import android.net.Uri;

/* loaded from: classes7.dex */
public final class GPa {
    public static final UriMatcher A02;
    public final C273418w A01 = AbstractC22354AkF.A09();
    public final C273418w A00 = AbstractC165607oQ.A0O();

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        A02 = uriMatcher;
        uriMatcher.addURI("portal.facebook.com", "/app", 1);
        uriMatcher.addURI("www.portal.facebook.com", "/app", 1);
    }

    public static final void A00(Context context, Uri uri, GPa gPa) {
        PackageManager packageManager = context.getPackageManager();
        Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage(AnonymousClass000.A00(218)) : null;
        Intent intentA0D = AbstractC93734aB.A0D(uri);
        C06I c06i = (C06I) C273418w.A0D(gPa.A01);
        (launchIntentForPackage != null ? c06i.A04() : c06i.A03()).A0B(context, intentA0D);
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.G7w */
/* loaded from: classes7.dex */
public final class C34120G7w {
    public final C273418w A00 = AbstractC22354AkF.A09();

    public final void A00(Context context, FbUserSession fbUserSession, String str) {
        boolean zA1a = AbstractC22361AkM.A1a(context, str, fbUserSession);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            throw AnonymousClass001.A0O();
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage("com.instagram.android");
        Intent intentA0C = AbstractC93734aB.A0C();
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("https://instagram.com/_u/", str));
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        Intent intentPutExtra = intentA0C.setData(uriA04).putExtra("com.instagram.url.extra.SHOULD_RETURN_TO_SENDING_ACTIVITY", zA1a);
        C24750yX.A0C(intentPutExtra);
        C06I c06i = (C06I) C273418w.A0D(this.A00);
        (launchIntentForPackage != null ? c06i.A04() : c06i.A03()).A0B(context, intentPutExtra);
        C5TV c5tv = (C5TV) C1C7.A02(null, fbUserSession, 49281);
        if (c5tv.A0R() && c5tv.A0J) {
            C5UK c5ukA01 = C5TV.A01(c5tv);
            C5UK.A08(C4SM.VIEW_PROFILE_ON_INSTAGRAM, c5ukA01, c5ukA01.A08, null, null);
        }
    }
}

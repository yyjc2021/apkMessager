package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;

/* loaded from: classes7.dex */
public final class G9U {
    public final C0M4 A01 = AbstractC22354AkF.A09();
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public final void A00(Context context, Uri uri) {
        Intent launchIntentForPackage;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage("com.instagram.android")) == null) {
            PackageManager packageManager2 = context.getPackageManager();
            launchIntentForPackage = packageManager2 != null ? packageManager2.getLaunchIntentForPackage("com.oculus.igvr") : null;
        }
        Intent intentA0D = AbstractC93734aB.A0D(uri);
        try {
            if (launchIntentForPackage == null) {
                ECK.A1K(context, intentA0D, this.A01);
            } else {
                intentA0D.setPackage(launchIntentForPackage.getPackage());
                ((C06I) this.A01.get()).A04().A0B(context, intentA0D);
            }
        } catch (Exception e) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36321069543474432L)) {
                C273418w.A06(this.A00).softReport("InstagramLinkLauncher", AnonymousClass001.A0Z(uri, "ActivityNotFoundException from Uri : ", AnonymousClass001.A0k()), e);
            }
        }
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;

/* loaded from: classes7.dex */
public final class G9V {
    public final C0M4 A01 = AbstractC22354AkF.A09();
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public final void A00(Context context, Uri uri) {
        PackageManager packageManager = context.getPackageManager();
        String strA00 = AnonymousClass000.A00(65);
        Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage(strA00) : null;
        Intent intentA0D = AbstractC93734aB.A0D(uri);
        try {
            if (launchIntentForPackage == null) {
                ECK.A1K(context, intentA0D, this.A01);
            } else {
                intentA0D.setPackage(strA00);
                ((C0FN) ((C06I) this.A01.get()).A04.get()).A0B(context, intentA0D);
            }
        } catch (Exception e) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36321069543474432L)) {
                C273418w.A06(this.A00).softReport("ThreadsLinkLauncher", AnonymousClass001.A0Z(uri, "ActivityNotFoundException from Uri : ", AnonymousClass001.A0k()), e);
            }
        }
    }
}

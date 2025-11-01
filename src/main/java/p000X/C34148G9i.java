package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.G9i */
/* loaded from: classes7.dex */
public final class C34148G9i {
    public final C0M4 A01 = AbstractC22354AkF.A09();
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public final void A00(Context context, Uri uri, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 2);
        PackageManager packageManager = context.getPackageManager();
        Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage("com.facebook.stella") : null;
        Intent intentA0D = AbstractC93734aB.A0D(uri);
        try {
            if (launchIntentForPackage == null) {
                ECK.A1K(context, intentA0D, this.A01);
            } else {
                intentA0D.setPackage("com.facebook.stella");
                ((C0FN) ((C06I) this.A01.get()).A04.get()).A0B(context, intentA0D);
            }
        } catch (Exception e) {
            if (C18N.A1X(C1CO.A08(), 36321069543474432L)) {
                C273418w.A06(this.A00).softReport("MetaAILinkLauncher", AnonymousClass001.A0Z(uri, "ActivityNotFoundException from Uri : ", AnonymousClass001.A0k()), e);
            }
        }
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/* renamed from: X.CfN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26539CfN {
    public static final C03R A00(Context context, AbstractC26202CYj abstractC26202CYj) {
        boolean zA0g;
        String str;
        PackageManager packageManager;
        Intent launchIntentForPackage;
        C24750yX.A0G(abstractC26202CYj, 1);
        if (context == null || (packageManager = context.getPackageManager()) == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage(abstractC26202CYj.A00())) == null) {
            zA0g = C18N.A0g();
            str = context == null ? "context is null" : "intent is null";
        } else {
            C09a.A00().A0B().A0B(context, launchIntentForPackage);
            zA0g = true;
            str = "";
        }
        return C18N.A17(zA0g, str);
    }
}

package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes7.dex */
public abstract class FhP {
    public static final boolean A00(Context context, Intent intent, String str) {
        ComponentName component = intent.getComponent();
        boolean z = true;
        if (component != null) {
            String packageName = component.getPackageName();
            C24750yX.A0C(packageName);
            if (packageName.equals(context.getPackageName())) {
                return true;
            }
        }
        Uri uriA02 = C0C4.A02(new AnonymousClass154(), str);
        if (uriA02 == null) {
            return false;
        }
        boolean booleanExtra = intent.getBooleanExtra("force_external_activity", false);
        boolean booleanExtra2 = intent.getBooleanExtra("force_external_activity_fb_url", false);
        if ((!C0CU.A03(uriA02) || C0CU.A06(uriA02) || booleanExtra2) && (!AbstractC17990lQ.A00(uriA02) || booleanExtra)) {
            z = false;
        }
        if (C24750yX.A0W("fbrpc://", 1, str)) {
            AbstractC22359AkK.A0m().markEvent(974205937, String.valueOf(z), 7);
        }
        return z;
    }
}

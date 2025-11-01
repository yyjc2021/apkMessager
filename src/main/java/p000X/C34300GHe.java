package p000X;

import android.app.Activity;
import android.content.Intent;

/* renamed from: X.GHe */
/* loaded from: classes7.dex */
public final class C34300GHe {
    public C48701NLn A00;

    public static final void A00(Activity activity, boolean z) {
        int i;
        Intent intentA08 = AnonymousClass001.A08("android.app.action.CONFIRM_DEVICE_CREDENTIAL");
        if (z) {
            intentA08.putExtra("android.app.extra.TITLE", activity.getString(2132020011));
            i = 2132020009;
        } else {
            intentA08.putExtra("android.app.extra.TITLE", activity.getString(2132020042));
            i = 2132020040;
        }
        intentA08.putExtra("android.app.extra.DESCRIPTION", activity.getString(i));
        intentA08.setPackage("com.android.settings");
        AbstractC10200Or.A07(activity, intentA08, 211);
    }
}

package p000X;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes7.dex */
public abstract class FhL {
    public static final void A00(Activity activity, FuH fuH, int i) {
        C24750yX.A0G(fuH, 2);
        Intent intentA08 = AnonymousClass001.A08("android.app.action.CONFIRM_DEVICE_CREDENTIAL");
        intentA08.putExtra("android.app.extra.TITLE", activity.getString(2132026329));
        intentA08.putExtra("android.app.extra.DESCRIPTION", activity.getString(2132026327));
        intentA08.setPackage("com.android.settings");
        AbstractC10200Or.A07(activity, intentA08, i);
    }
}

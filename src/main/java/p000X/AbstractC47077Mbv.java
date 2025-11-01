package p000X;

import android.app.Activity;
import android.content.Context;

/* renamed from: X.Mbv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47077Mbv {
    public static final boolean A00(Context context) {
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        C24750yX.A0G(activity, 0);
        return activity.getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_ENABLE_DARK_MODE", false);
    }
}

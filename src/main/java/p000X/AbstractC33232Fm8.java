package p000X;

import android.content.Context;
import android.content.Intent;

/* renamed from: X.Fm8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33232Fm8 {
    public static final Intent A00(Context context) {
        C24750yX.A0G(context, 0);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intentA03.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        return intentA03;
    }
}

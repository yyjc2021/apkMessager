package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.fxcal.cds.settings.FxCdsSettingsActivity;

/* renamed from: X.Me1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47193Me1 {
    public static final Intent A00(Context context, String str, String str2, String str3) {
        C24750yX.A0G(context, 0);
        Intent intentPutExtra = C18N.A0E(context, FxCdsSettingsActivity.class).putExtra("entrypoint", str).putExtra("deeplink_destination", str2).putExtra("deeplink_params_json", str3);
        C24750yX.A0C(intentPutExtra);
        intentPutExtra.addFlags(67108864);
        return intentPutExtra;
    }
}

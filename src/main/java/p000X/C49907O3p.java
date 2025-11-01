package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;

/* renamed from: X.O3p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49907O3p implements InterfaceC163287kC {

    /* renamed from: $t */
    public final int f2984$t;
    public final Object A00;
    public final Object A01;

    public C49907O3p(Object obj, Object obj2, int i) {
        this.f2984$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC163287kC
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws IntentSender.SendIntentException {
        Activity activity;
        IntentSender intentSender;
        int i;
        Intent intent;
        int i2;
        int i3;
        int i4;
        try {
            switch (this.f2984$t) {
                case 0:
                    AbstractC46769MPb abstractC46769MPb = (AbstractC46769MPb) obj;
                    C24750yX.A0G(abstractC46769MPb, 0);
                    LocationSettingsRequest locationSettingsRequest = AbstractC48522N8p.A00;
                    Context context = (Context) this.A00;
                    LocationSettingsStates locationSettingsStates = ((LocationSettingsResult) abstractC46769MPb.A00).A01;
                    C18O.A0M().A0I(context.getApplicationContext(), AnonymousClass001.A08((locationSettingsStates == null || !locationSettingsStates.A00) ? "com.facebook.orca.location.permission.ACTION_LOCATION_SETTING_DISABLED" : "com.facebook.orca.location.permission.ACTION_LOCATION_SETTING_ENABLED"));
                    return;
                case 1:
                    PendingIntent pendingIntent = (PendingIntent) obj;
                    if (pendingIntent != null) {
                        activity = (Activity) this.A01;
                        intentSender = pendingIntent.getIntentSender();
                        i = 0;
                        intent = null;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        break;
                    } else {
                        return;
                    }
                default:
                    PendingIntent pendingIntent2 = (PendingIntent) obj;
                    if (pendingIntent2 != null) {
                        activity = (Activity) this.A01;
                        intentSender = pendingIntent2.getIntentSender();
                        i2 = 0;
                        i = 1;
                        intent = null;
                        i3 = 0;
                        i4 = 0;
                        break;
                    } else {
                        return;
                    }
            }
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        } catch (IntentSender.SendIntentException unused) {
        }
    }
}

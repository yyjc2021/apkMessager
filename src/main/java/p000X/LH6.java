package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* loaded from: classes9.dex */
public abstract class LH6 extends BroadcastReceiver {
    static {
        C101804pE.A00("ConstraintProxy");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(-760694811);
        C101804pE.A01();
        Intent intentA0E = C18N.A0E(context, SystemAlarmService.class);
        intentA0E.setAction("ACTION_CONSTRAINTS_CHANGED");
        context.startService(intentA0E);
        C0DX.A0D(41641369, iA01, intent);
    }
}

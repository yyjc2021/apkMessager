package p000X;

import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;

/* renamed from: X.4qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102644qj extends AbstractC44829L7l {
    @Override // p000X.AbstractC44830L7m
    public /* bridge */ /* synthetic */ Object A00() {
        Intent intentRegisterReceiver = this.A01.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z = false;
        if (intentRegisterReceiver == null) {
            C101804pE.A01();
            Log.e(AbstractC156577Vr.A00, "getInitialState - null intent received");
        } else {
            float intExtra = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            if (intentRegisterReceiver.getIntExtra("status", -1) == 1 || intExtra > 0.15f) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.AbstractC44829L7l
    public IntentFilter A04() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // p000X.AbstractC44829L7l
    public void A05(Intent intent) {
        boolean z = false;
        if (intent.getAction() != null) {
            C101804pE.A01();
            intent.getAction();
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -1980154005) {
                    if (iHashCode != 490310653 || !action.equals("android.intent.action.BATTERY_LOW")) {
                        return;
                    }
                } else if (!action.equals("android.intent.action.BATTERY_OKAY")) {
                    return;
                } else {
                    z = true;
                }
                A03(Boolean.valueOf(z));
            }
        }
    }
}

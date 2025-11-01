package p000X;

import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;

/* renamed from: X.4qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102624qh extends AbstractC44829L7l {
    @Override // p000X.AbstractC44830L7m
    public /* bridge */ /* synthetic */ Object A00() {
        boolean z;
        Intent intentRegisterReceiver = this.A01.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            z = true;
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            if (intExtra != 2 && intExtra != 5) {
            }
            return Boolean.valueOf(z);
        }
        C101804pE.A01();
        Log.e(AbstractC156567Vq.A00, "getInitialState - null intent received");
        z = false;
        return Boolean.valueOf(z);
    }

    @Override // p000X.AbstractC44829L7l
    public IntentFilter A04() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    @Override // p000X.AbstractC44829L7l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Intent intent) {
        String str;
        boolean z;
        String str2;
        String action = intent.getAction();
        if (action != null) {
            C101804pE.A01();
            switch (action.hashCode()) {
                case -1886648615:
                    str = "android.intent.action.ACTION_POWER_DISCONNECTED";
                    if (!action.equals(str)) {
                        z = false;
                        A03(z);
                        break;
                    }
                    break;
                case -54942926:
                    str = "android.os.action.DISCHARGING";
                    if (!action.equals(str)) {
                    }
                    break;
                case 948344062:
                    str2 = "android.os.action.CHARGING";
                    if (!action.equals(str2)) {
                        z = true;
                        A03(z);
                        break;
                    }
                    break;
                case 1019184907:
                    str2 = "android.intent.action.ACTION_POWER_CONNECTED";
                    if (!action.equals(str2)) {
                    }
                    break;
            }
        }
    }
}

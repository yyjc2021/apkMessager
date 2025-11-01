package p000X;

import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: X.4qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102674qm extends AbstractC44829L7l {
    @Override // p000X.AbstractC44830L7m
    public /* bridge */ /* synthetic */ Object A00() {
        String action;
        int iHashCode;
        Intent intentRegisterReceiver = this.A01.registerReceiver(null, A04());
        boolean z = true;
        if (intentRegisterReceiver != null && intentRegisterReceiver.getAction() != null && ((action = intentRegisterReceiver.getAction()) == null || (iHashCode = action.hashCode()) == -1181163412 || iHashCode != -730838620 || !action.equals("android.intent.action.DEVICE_STORAGE_OK"))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.AbstractC44829L7l
    public IntentFilter A04() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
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
                if (iHashCode != -1181163412) {
                    if (iHashCode != -730838620 || !action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                        return;
                    } else {
                        z = true;
                    }
                } else if (!action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                    return;
                }
                A03(Boolean.valueOf(z));
            }
        }
    }
}

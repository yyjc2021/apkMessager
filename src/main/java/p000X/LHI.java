package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class LHI extends BroadcastReceiver {
    public boolean A00;
    public final boolean A01;
    public final /* synthetic */ MUj A02;

    public LHI(MUj mUj, boolean z) {
        this.A02 = mUj;
        this.A01 = z;
    }

    private final void A00(Bundle bundle, NEj nEj, int i) {
        if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") == null) {
            this.A02.A02.DNb(NH8.A00(nEj, 23, i));
            return;
        }
        try {
            this.A02.A02.DNb(PN9.A02(NN0.A00(), bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")));
        } catch (Throwable unused) {
            NQ8.A0A("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    public final synchronized void A01(Context context) {
        if (this.A00) {
            context.unregisterReceiver(this);
            this.A00 = false;
        } else {
            NQ8.A0A("BillingBroadcastManager", "Receiver is not registered.");
        }
    }

    public final synchronized void A02(Context context, IntentFilter intentFilter) {
        if (!this.A00) {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.A01 ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.A00 = true;
        }
    }

    public final synchronized void A03(Context context, IntentFilter intentFilter) {
        if (!this.A00) {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.A01 ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
            }
            this.A00 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-941535246);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            NQ8.A0A("BillingBroadcastManager", "Bundle is null.");
            MUj mUj = this.A02;
            OZV ozv = mUj.A02;
            NEj nEj = AbstractC47632Mlb.A0C;
            ozv.DNb(NH8.A00(nEj, 11, 1));
            InterfaceC50436OSp interfaceC50436OSp = mUj.A01;
            if (interfaceC50436OSp != null) {
                interfaceC50436OSp.CNS(nEj, null);
                i = -87115321;
            } else {
                i = 665703255;
            }
        } else {
            NEj nEjA04 = NQ8.A04(intent, "BillingBroadcastManager");
            String action = intent.getAction();
            int i2 = true != AbstractC57752iI.A00(extras.getString("INTENT_SOURCE"), "LAUNCH_BILLING_FLOW") ? 1 : 2;
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED") || action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                ArrayList arrayListA08 = NQ8.A08(extras);
                if (nEjA04.A00 == 0) {
                    this.A02.A02.DNv(NH8.A01(i2));
                } else {
                    A00(extras, nEjA04, i2);
                }
                this.A02.A01.CNS(nEjA04, arrayListA08);
                i = 665147977;
            } else if (action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                if (nEjA04.A00 != 0) {
                    A00(extras, nEjA04, i2);
                    this.A02.A01.CNS(nEjA04, MD9.A00());
                    i = 1338589671;
                } else {
                    MUj mUj2 = this.A02;
                    NQ8.A0A("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                    OZV ozv2 = mUj2.A02;
                    NEj nEj2 = AbstractC47632Mlb.A0C;
                    ozv2.DNb(NH8.A00(nEj2, 77, i2));
                    mUj2.A01.CNS(nEj2, MD9.A00());
                    i = 1312271043;
                }
            }
        }
        C0DX.A0D(i, iA01, intent);
    }
}

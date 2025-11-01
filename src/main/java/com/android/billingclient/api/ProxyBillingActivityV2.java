package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.IntentSenderRequest;
import p000X.AbstractC10740Re;
import p000X.AbstractC10790Rk;
import p000X.C0DX;
import p000X.C0S5;
import p000X.C24750yX;
import p000X.C48851Nc8;
import p000X.NQ8;
import p000X.Nc7;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class ProxyBillingActivityV2 extends ComponentActivity {
    public ResultReceiver A00;
    public ResultReceiver A01;
    public AbstractC10740Re A02;
    public AbstractC10740Re A03;

    /* JADX WARN: Removed duplicated region for block: B:18:0x00de  */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        int i;
        int iA00 = C0DX.A00(1286759594);
        super.onCreate(bundle);
        AbstractC10790Rk c0s5 = new C0S5();
        Nc7 nc7 = new Nc7();
        nc7.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = registerForActivityResult(c0s5, nc7);
        AbstractC10790Rk c0s52 = new C0S5();
        C48851Nc8 c48851Nc8 = new C48851Nc8();
        c48851Nc8.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = registerForActivityResult(c0s52, c48851Nc8);
        if (bundle == null) {
            NQ8.A09("ProxyBillingActivityV2", "Launching Play Store billing dialog");
            boolean zHasExtra = getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            Intent intent = getIntent();
            if (zHasExtra) {
                PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
                this.A00 = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
                AbstractC10740Re abstractC10740Re = this.A02;
                C24750yX.A0G(pendingIntent, 1);
                IntentSender intentSender = pendingIntent.getIntentSender();
                C24750yX.A0C(intentSender);
                abstractC10740Re.A01(new IntentSenderRequest(null, intentSender, 0, 0));
                i = -863450788;
            } else if (intent.hasExtra("external_payment_dialog_pending_intent")) {
                PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
                this.A01 = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
                AbstractC10740Re abstractC10740Re2 = this.A03;
                C24750yX.A0G(pendingIntent2, 1);
                IntentSender intentSender2 = pendingIntent2.getIntentSender();
                C24750yX.A0C(intentSender2);
                abstractC10740Re2.A01(new IntentSenderRequest(null, intentSender2, 0, 0));
                i = -1290233678;
            } else {
                i = 1305111881;
            }
        } else if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
            this.A00 = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            i = 963749339;
        } else if (bundle.containsKey("external_payment_dialog_result_receiver")) {
            this.A01 = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            i = -2097673036;
        }
        C0DX.A07(i, iA00);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.A00;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.A01;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
    }
}

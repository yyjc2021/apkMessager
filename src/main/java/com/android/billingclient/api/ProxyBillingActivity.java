package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import p000X.AbstractC10760Rg;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.NEj;
import p000X.NH8;
import p000X.NQ8;

/* loaded from: classes9.dex */
public class ProxyBillingActivity extends Activity {
    public ResultReceiver A00;
    public ResultReceiver A01;
    public boolean A02;
    public boolean A03;

    private Intent A00() {
        Intent intentA08 = AnonymousClass001.A08("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentA08.setPackage(getApplicationContext().getPackageName());
        return intentA08;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r0 r4
      0x001b: PHI (r0v19 android.os.ResultReceiver) = (r0v5 android.os.ResultReceiver), (r0v23 android.os.ResultReceiver) binds: [B:21:0x004f, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x001b: PHI (r4v9 int) = (r4v1 int), (r4v10 int) binds: [B:21:0x004f, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        int iA00;
        ResultReceiver resultReceiver;
        Intent intentA00;
        super.onActivityResult(i, i2, intent);
        if (i == 100 || i == 110) {
            iA00 = NQ8.A04(intent, "ProxyBillingActivity").A00;
            if (i2 != -1) {
                NQ8.A0A("ProxyBillingActivity", AbstractC10760Rg.A0C(i2, iA00, "Activity finished with resultCode ", " and billing's responseCode: "));
                resultReceiver = this.A01;
                if (resultReceiver == null) {
                    if (intent != null) {
                        if (intent.getExtras() != null) {
                            String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                            if (string != null) {
                                intentA00 = AnonymousClass001.A08("com.android.vending.billing.ALTERNATIVE_BILLING");
                                intentA00.setPackage(getApplicationContext().getPackageName());
                                intentA00.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                            } else {
                                intentA00 = A00();
                                intentA00.putExtras(intent.getExtras());
                            }
                        } else {
                            intentA00 = A00();
                            NQ8.A0A("ProxyBillingActivity", "Got null bundle!");
                            intentA00.putExtra("RESPONSE_CODE", 6);
                            intentA00.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                            intentA00.putExtra("FAILURE_LOGGING_PAYLOAD", NH8.A00(NEj.A00("An internal error occurred.", 6), 22, 2).A0H());
                        }
                        intentA00.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    } else {
                        intentA00 = A00();
                    }
                    if (i == 110) {
                        intentA00.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                    }
                    sendBroadcast(intentA00);
                } else {
                    resultReceiver.send(iA00, intent != null ? intent.getExtras() : null);
                }
            } else if (iA00 != 0) {
                i2 = -1;
                NQ8.A0A("ProxyBillingActivity", AbstractC10760Rg.A0C(i2, iA00, "Activity finished with resultCode ", " and billing's responseCode: "));
                resultReceiver = this.A01;
                if (resultReceiver == null) {
                }
            } else {
                iA00 = 0;
                resultReceiver = this.A01;
                if (resultReceiver == null) {
                }
            }
        } else if (i == 101) {
            iA00 = NQ8.A00(intent);
            resultReceiver = this.A00;
            if (resultReceiver != null) {
            }
        } else {
            NQ8.A0A("ProxyBillingActivity", AbstractC10760Rg.A0i("Got onActivityResult with wrong requestCode: ", "; skipping...", i));
        }
        this.A03 = false;
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws IntentSender.SendIntentException {
        int i;
        PendingIntent pendingIntent;
        int i2;
        int iA00 = C0DX.A00(-1052723710);
        super.onCreate(bundle);
        if (bundle == null) {
            NQ8.A09("ProxyBillingActivity", "Launching Play Store billing flow");
            boolean zHasExtra = getIntent().hasExtra("BUY_INTENT");
            Intent intent = getIntent();
            if (zHasExtra) {
                pendingIntent = (PendingIntent) intent.getParcelableExtra("BUY_INTENT");
                if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                    this.A02 = true;
                    i2 = 110;
                } else {
                    i2 = 100;
                }
                try {
                    this.A03 = true;
                    startIntentSenderForResult(pendingIntent.getIntentSender(), i2, AbstractC76803hP.A03(), 0, 0, 0);
                    i = 1476260409;
                } catch (IntentSender.SendIntentException e) {
                    NQ8.A0B("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e);
                    ResultReceiver resultReceiver = this.A01;
                    if (resultReceiver != null) {
                        resultReceiver.send(6, null);
                    } else {
                        ResultReceiver resultReceiver2 = this.A00;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(0, null);
                        } else {
                            Intent intentA00 = A00();
                            if (this.A02) {
                                intentA00.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                            }
                            intentA00.putExtra("RESPONSE_CODE", 6);
                            intentA00.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                            sendBroadcast(intentA00);
                        }
                    }
                    this.A03 = false;
                    finish();
                    i = 2129764559;
                }
            } else {
                boolean zHasExtra2 = intent.hasExtra("SUBS_MANAGEMENT_INTENT");
                Intent intent2 = getIntent();
                if (zHasExtra2) {
                    pendingIntent = (PendingIntent) intent2.getParcelableExtra("SUBS_MANAGEMENT_INTENT");
                    this.A01 = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
                } else if (intent2.hasExtra("IN_APP_MESSAGE_INTENT")) {
                    pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
                    this.A00 = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
                    i2 = 101;
                    this.A03 = true;
                    startIntentSenderForResult(pendingIntent.getIntentSender(), i2, AbstractC76803hP.A03(), 0, 0, 0);
                    i = 1476260409;
                } else {
                    pendingIntent = null;
                }
                i2 = 100;
                this.A03 = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i2, AbstractC76803hP.A03(), 0, 0, 0);
                i = 1476260409;
            }
        } else {
            NQ8.A09("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.A03 = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("result_receiver")) {
                this.A01 = (ResultReceiver) bundle.getParcelable("result_receiver");
            } else if (bundle.containsKey("in_app_message_result_receiver")) {
                this.A00 = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.A02 = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            i = 164295875;
        }
        C0DX.A07(i, iA00);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int i;
        int iA00 = C0DX.A00(-354970116);
        super.onDestroy();
        if (isFinishing() && this.A03) {
            Intent intentA00 = A00();
            intentA00.putExtra("RESPONSE_CODE", 1);
            intentA00.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            sendBroadcast(intentA00);
            i = -1791009161;
        } else {
            i = 447854104;
        }
        C0DX.A07(i, iA00);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.A01;
        if (resultReceiver != null) {
            bundle.putParcelable("result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.A00;
        if (resultReceiver2 != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver2);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.A03);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.A02);
    }
}

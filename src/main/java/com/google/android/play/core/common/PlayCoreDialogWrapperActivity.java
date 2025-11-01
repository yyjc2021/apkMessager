package com.google.android.play.core.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import p000X.AbstractC22355AkG;
import p000X.AbstractC76803hP;
import p000X.C0DX;
import p000X.C18N;

/* loaded from: classes9.dex */
public class PlayCoreDialogWrapperActivity extends Activity {
    public ResultReceiver A00;

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ResultReceiver resultReceiver;
        Bundle bundleA0G;
        int i3;
        super.onActivityResult(i, i2, intent);
        if (i == 0 && (resultReceiver = this.A00) != null) {
            if (i2 == -1) {
                bundleA0G = C18N.A0G();
                i3 = 1;
            } else if (i2 == 0) {
                bundleA0G = C18N.A0G();
                i3 = 2;
            }
            resultReceiver.send(i3, bundleA0G);
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws IntentSender.SendIntentException {
        Intent intentA03;
        int i;
        int iA00 = C0DX.A00(-924004523);
        int intExtra = getIntent().getIntExtra("window_flags", 0);
        if (intExtra != 0) {
            AbstractC22355AkG.A0B(this).setSystemUiVisibility(intExtra);
            intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("window_flags", intExtra);
        } else {
            intentA03 = null;
        }
        super.onCreate(bundle);
        if (bundle == null) {
            this.A00 = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                ResultReceiver resultReceiver = this.A00;
                if (resultReceiver != null) {
                    resultReceiver.send(3, C18N.A0G());
                }
                finish();
                i = -255307588;
            } else {
                try {
                    startIntentSenderForResult(((PendingIntent) extras.get("confirmation_intent")).getIntentSender(), 0, intentA03, 0, 0, 0);
                    i = -1123026840;
                } catch (IntentSender.SendIntentException unused) {
                    ResultReceiver resultReceiver2 = this.A00;
                    if (resultReceiver2 != null) {
                        resultReceiver2.send(3, C18N.A0G());
                    }
                    finish();
                    i = -458680952;
                }
            }
        } else {
            this.A00 = (ResultReceiver) bundle.getParcelable("result_receiver");
            i = -1465725522;
        }
        C0DX.A07(i, iA00);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("result_receiver", this.A00);
    }
}

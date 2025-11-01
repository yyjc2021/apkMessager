package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import p000X.AbstractC58317T9i;
import p000X.C0DX;
import p000X.C1ZW;
import p000X.C56675SRe;
import p000X.C56681SRk;
import p000X.C58400TDc;
import p000X.O9G;
import p000X.TRs;
import p000X.TVA;
import p000X.Tw7;

/* loaded from: classes11.dex */
public final class CampaignTrackingReceiver extends BroadcastReceiver {
    public static Boolean A00;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-920075324);
        TRs tRsA00 = TRs.A00(context);
        C56681SRk c56681SRk = tRsA00.A0C;
        TRs.A01(c56681SRk);
        if (intent == null) {
            TVA.A0F(c56681SRk, "CampaignTrackingReceiver received null intent", 5);
            i = 1054259635;
        } else {
            String stringExtra = intent.getStringExtra("referrer");
            String action = intent.getAction();
            c56681SRk.A0H("CampaignTrackingReceiver received", action);
            if (!"com.android.vending.INSTALL_REFERRER".equals(action) || TextUtils.isEmpty(stringExtra)) {
                TVA.A0F(c56681SRk, "CampaignTrackingReceiver received unexpected intent without referrer extra", 5);
                i = -299093981;
            } else {
                Number number = (Number) AbstractC58317T9i.A0T.A00;
                int iIntValue = number.intValue();
                int length = stringExtra.length();
                if (length > iIntValue) {
                    c56681SRk.A0L("Campaign data exceed the maximum supported size and will be clipped. size, limit", Integer.valueOf(length), number);
                    stringExtra = stringExtra.substring(0, iIntValue);
                }
                BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
                AsyncBroadcastReceiverObserver.goAsync(this, pendingResultGoAsync);
                C56675SRe c56675SRe = tRsA00.A06;
                TRs.A01(c56675SRe);
                O9G o9g = new O9G(pendingResultGoAsync);
                C1ZW.A06(stringExtra, "campaign param can't be empty");
                C58400TDc c58400TDcA0A = TVA.A0A(c56675SRe);
                c58400TDcA0A.A02.submit(new Tw7(c56675SRe, o9g, stringExtra));
                i = 1583887658;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }
}

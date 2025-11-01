package com.facebook.push.fbnslite;

import android.content.Context;
import android.content.Intent;
import p000X.C0DX;

/* loaded from: classes9.dex */
public class FbnsLiteRtcPushNotificationReceiver extends FbnsLiteCallbackReceiver {
    @Override // com.facebook.push.fbnslite.FbnsLiteCallbackReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(1594866723);
        super.onReceive(context, intent);
        C0DX.A0D(-35874463, iA01, intent);
    }
}

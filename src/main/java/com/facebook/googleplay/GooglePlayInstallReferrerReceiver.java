package com.facebook.googleplay;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000X.AbstractC76803hP;
import p000X.AbstractServiceC21140rA;
import p000X.C0DX;

/* loaded from: classes7.dex */
public class GooglePlayInstallReferrerReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(1843743446);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtras(intent);
        intentA03.setClass(context, GooglePlayInstallRefererService.class);
        AbstractServiceC21140rA.A01(context, intentA03, GooglePlayInstallRefererService.class);
        C0DX.A0D(-1721655410, iA01, intent);
    }
}

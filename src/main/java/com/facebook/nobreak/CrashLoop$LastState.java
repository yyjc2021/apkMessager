package com.facebook.nobreak;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class CrashLoop$LastState extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(1170860296);
        C24750yX.A0I(context, intent);
        C0DX.A0D(1429700000, iA01, intent);
    }
}

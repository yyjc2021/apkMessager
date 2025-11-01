package com.facebook.rti.orca;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0PV;

/* loaded from: classes.dex */
public class FbnsLiteBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String strA0Z;
        String packageName;
        String strA05;
        String str;
        int i;
        int iA01 = C0DX.A01(-377315342);
        if (intent == null) {
            i = 1749805353;
        } else {
            if (AnonymousClass001.A1W("android.intent.action.USER_PRESENT", intent)) {
                strA0Z = "USER_PRESENT";
            } else if (AnonymousClass001.A1W("android.net.conn.CONNECTIVITY_CHANGE", intent)) {
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                if (networkInfo != null) {
                    strA0Z = AbstractC10760Rg.A0Z(networkInfo.getTypeName().toUpperCase(), networkInfo.isConnected() ? "-1" : "-0");
                } else {
                    strA0Z = "NET_NULL";
                }
            } else {
                if (AnonymousClass001.A1W("com.facebook.rti.mqtt.intent.ACTION_WAKEUP", intent)) {
                    strA0Z = "GCM_WAKEUP";
                    packageName = context.getPackageName();
                    strA05 = FbnsServiceDelegate.A05(packageName);
                    str = "Orca.FORCE_KICK";
                    C0PV.A02(context, null, strA05, strA0Z, packageName, str, false);
                }
                i = 1381417081;
            }
            packageName = context.getPackageName();
            strA05 = FbnsServiceDelegate.A05(packageName);
            str = "Orca.START";
            C0PV.A02(context, null, strA05, strA0Z, packageName, str, false);
            i = 1381417081;
        }
        C0DX.A0D(i, iA01, intent);
    }
}

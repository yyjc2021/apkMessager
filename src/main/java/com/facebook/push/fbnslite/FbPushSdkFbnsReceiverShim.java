package com.facebook.push.fbnslite;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import p000X.AbstractC90014Hw;
import p000X.C0DX;
import p000X.C126065wW;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class FbPushSdkFbnsReceiverShim extends BroadcastReceiver {
    public FbPushSdkFbnsReceiverShim(int i) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        BroadcastReceiver fbnsLiteCallbackReceiver;
        int iA01 = C0DX.A01(-1848231419);
        C24750yX.A0G(intent, 1);
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance != null) {
            qPLInstance.markerStart(875309620, AbstractC90014Hw.A00(intent));
            qPLInstance.markerAnnotate(875309620, AbstractC90014Hw.A00(intent), "provider", "FBNS");
        }
        int iA012 = C0DX.A01(1799408930);
        if (C24750yX.areEqual(intent.getAction(), "com.facebook.rti.fbns.intent.RECEIVE") && C24750yX.areEqual(intent.getStringExtra("receive_type"), "message")) {
            QuickPerformanceLogger qPLInstance2 = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance2 != null) {
                qPLInstance2.markerPoint(875309620, AbstractC90014Hw.A00(intent), "using_push_sdk_receiver");
            }
            fbnsLiteCallbackReceiver = new C126065wW();
        } else {
            QuickPerformanceLogger qPLInstance3 = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance3 != null) {
                qPLInstance3.markerPoint(875309620, AbstractC90014Hw.A00(intent), "using_legacy_receiver");
            }
            fbnsLiteCallbackReceiver = new FbnsLiteCallbackReceiver();
        }
        fbnsLiteCallbackReceiver.onReceive(context, intent);
        C0DX.A0D(268427157, iA012, intent);
        C0DX.A0D(445782457, iA01, intent);
    }

    public FbPushSdkFbnsReceiverShim() {
    }
}

package androidx.work.impl.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.RunnableC102864rC;

/* loaded from: classes4.dex */
public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {
    static {
        C101804pE.A00("ForceStopRunnable$Rcvr");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(10042950);
        if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            C101804pE.A01();
            RunnableC102864rC.A00(context);
        }
        C0DX.A0D(-1794513049, iA01, intent);
    }
}

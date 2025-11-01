package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.facebook.location.platform.api.Location;
import p000X.AbstractC10760Rg;
import p000X.AbstractC57718Sts;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C57206Sio;
import p000X.C59369Tn5;
import p000X.RunnableC59723TwJ;
import p000X.SU6;
import p000X.TKU;

/* loaded from: classes11.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(208650009);
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter(Location.EXTRAS);
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        C59369Tn5.A01(context);
        if (queryParameter == null) {
            throw AnonymousClass001.A0R("Null backendName");
        }
        SU6 su6 = (SU6) TKU.A00.get(iIntValue);
        if (su6 == null) {
            throw AbstractC10760Rg.A03("Unknown Priority for value ", iIntValue);
        }
        byte[] bArrDecode = queryParameter2 != null ? Base64.decode(queryParameter2, 0) : null;
        C57206Sio c57206Sio = C59369Tn5.A00().A01;
        c57206Sio.A08.execute(new RunnableC59723TwJ(AbstractC57718Sts.A00(su6, queryParameter, bArrDecode), c57206Sio, new Runnable() { // from class: X.Tsq
            public static final String __redex_internal_original_name = "AlarmManagerSchedulerBroadcastReceiver$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
            }
        }, i));
        C0DX.A0D(-990001787, iA01, intent);
    }
}

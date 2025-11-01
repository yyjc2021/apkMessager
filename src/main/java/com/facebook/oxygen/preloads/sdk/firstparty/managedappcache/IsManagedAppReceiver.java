package com.facebook.oxygen.preloads.sdk.firstparty.managedappcache;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.common.base.Preconditions;
import p000X.C0DX;
import p000X.C18N;

/* loaded from: classes2.dex */
public class IsManagedAppReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-149583057);
        if (intent == null) {
            i = 2081470689;
        } else {
            String action = intent.getAction();
            Preconditions.checkNotNull(action);
            if (action.equals("com.facebook.oxygen.preloads.sdk.firstparty.managedappcache.IS_MANAGED_APP_CHANGED")) {
                C18N.A0E(context, IsManagedAppCacheJobService.class).setAction(action);
                Object systemService = context.getApplicationContext().getSystemService("jobscheduler");
                JobInfo jobInfoBuild = new JobInfo.Builder(1517668458, new ComponentName(context, (Class<?>) IsManagedAppCacheJobService.class)).setOverrideDeadline(0L).build();
                Preconditions.checkNotNull(systemService);
                ((JobScheduler) systemService).enqueue(jobInfoBuild, new JobWorkItem(intent));
                i = -1954695994;
            } else {
                i = -877942130;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }
}

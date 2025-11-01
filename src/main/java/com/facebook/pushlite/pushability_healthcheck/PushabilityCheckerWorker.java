package com.facebook.pushlite.pushability_healthcheck;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import p000X.C18P;

/* loaded from: classes9.dex */
public final class PushabilityCheckerWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushabilityCheckerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
    }
}

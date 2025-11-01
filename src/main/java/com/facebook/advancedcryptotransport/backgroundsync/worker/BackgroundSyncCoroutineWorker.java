package com.facebook.advancedcryptotransport.backgroundsync.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.RemoteCoroutineWorker;
import p000X.AbstractC36436HSr;
import p000X.C18P;
import p000X.C273418w;

/* loaded from: classes9.dex */
public final class BackgroundSyncCoroutineWorker extends RemoteCoroutineWorker {
    public final C273418w A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundSyncCoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A00 = AbstractC36436HSr.A0f(context);
    }
}

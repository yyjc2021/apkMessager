package p000X;

import android.content.Context;
import android.net.Network;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.L7w */
/* loaded from: classes9.dex */
public abstract class AbstractC44838L7w {
    public Context mAppContext;
    public final AtomicInteger mStopReason = new AtomicInteger(-256);
    public boolean mUsed;
    public WorkerParameters mWorkerParams;

    public AbstractC44838L7w(Context appContext, WorkerParameters workerParams) {
        if (appContext == null) {
            throw AnonymousClass001.A0L("Application Context is null");
        }
        if (workerParams == null) {
            throw AnonymousClass001.A0L("WorkerParameters is null");
        }
        this.mAppContext = appContext;
        this.mWorkerParams = workerParams;
    }

    public static String A00(FbUserSession fbUserSession, C0M4 c0m4) {
        return ((FBCask) c0m4.get()).A01(fbUserSession, 866422773).getCanonicalPath();
    }

    public static /* synthetic */ Object lambda$getForegroundInfoAsync$0(C102984rc c102984rc) {
        c102984rc.A01(AnonymousClass001.A0P("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
        return "default failing getForegroundInfoAsync";
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.A0A;
    }

    public ListenableFuture getForegroundInfoAsync() {
        return AbstractC102974rb.A00(new C48867NcO(0));
    }

    public final UUID getId() {
        return this.mWorkerParams.A09;
    }

    public final C101854pJ getInputData() {
        return this.mWorkerParams.A02;
    }

    public final Network getNetwork() {
        return this.mWorkerParams.A06.A00;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.A01;
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set getTags() {
        return this.mWorkerParams.A08;
    }

    public InterfaceC161337gx getTaskExecutor() {
        return this.mWorkerParams.A07;
    }

    public final List getTriggeredContentAuthorities() {
        return this.mWorkerParams.A06.A01;
    }

    public final List getTriggeredContentUris() {
        return this.mWorkerParams.A06.A02;
    }

    public L7v getWorkerFactory() {
        return this.mWorkerParams.A05;
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final ListenableFuture setForegroundAsync(C48402N2u foregroundInfo) {
        WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.A03.CzG(this.mAppContext, foregroundInfo, workerParameters.A09);
    }

    public ListenableFuture setProgressAsync(C101854pJ data) {
        WorkerParameters workerParameters = this.mWorkerParams;
        return workerParameters.A04.DIt(this.mAppContext, data, workerParameters.A09);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ListenableFuture startWork();

    public final void stop(int reason) {
        if (this.mStopReason.compareAndSet(-256, reason)) {
            onStopped();
        }
    }
}

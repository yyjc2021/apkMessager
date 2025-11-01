package com.facebook.papaya.client.engine.batch;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.papaya.client.transport.batch.ITransport;
import com.facebook.papaya.log.Log;
import com.facebook.papaya.log.LogSink;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaBatchFederatedAnalyticsWorker;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC36436HSr;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C0K8;
import p000X.C101914pP;
import p000X.C111405Ki;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C47287Mfa;
import p000X.C48609NCd;
import p000X.C48c;
import p000X.ECH;
import p000X.EnumC118635iH;
import p000X.InterfaceC90234Iy;
import p000X.MWH;

/* loaded from: classes9.dex */
public abstract class FederatedAnalyticsWorker extends Worker {
    public static final long DEFAULT_FREQUENCY_IN_HOURS = 0;
    public static final String FEDERATED_ANALYTICS_JOB_FREQUENCY_KEY = "background_job_frequency";
    public static final String FEDERATED_ANALYTICS_JOB_SCHEDULED_KEY = "background_job_scheduled";
    public static final String TAG = "FederatedAnalyticsBatchWorker";
    public static final String WORK_NAME = "federated_analytics_batch_background_work";
    public final C273418w viewerContextManager$delegate;
    public static final /* synthetic */ C0K8[] $$delegatedProperties = AbstractC44812L6r.A1b(FederatedAnalyticsWorker.class, "viewerContextManager", "getViewerContextManager()Lcom/facebook/auth/viewercontext/ViewerContextManager;");
    public static final C47287Mfa Companion = new C47287Mfa();
    public static final Object LOCK = AnonymousClass001.A0S();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FederatedAnalyticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.viewerContextManager$delegate = AbstractC36436HSr.A0f(context);
    }

    private final void addLogSinks(ImmutableMap immutableMap) {
        if (immutableMap != null) {
            Iterator itA15 = ECH.A15(immutableMap);
            while (itA15.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                String strA0j = AnonymousClass001.A0j(entryA13);
                EnumC118635iH enumC118635iH = EnumC118635iH.VERBOSE;
                Log.nativeAddLogSink(strA0j, enumC118635iH.value, (LogSink) entryA13.getValue());
            }
        }
    }

    private final void cancelWork(FbUserSession fbUserSession) {
        synchronized (LOCK) {
            Context context = this.mAppContext;
            C24750yX.A0C(context);
            C101914pP c101914pPA00 = C101914pP.A00(context);
            C24750yX.A0C(c101914pPA00);
            c101914pPA00.A05(WORK_NAME);
            C48609NCd sharedPreferences = getSharedPreferences();
            C48c c48cA0V = C18P.A0V(sharedPreferences.A00);
            C28051Cd c28051Cd = C48609NCd.A01;
            C18N.A1I(c48cA0V, C18N.A0S(c28051Cd, "background_job_scheduled"), false);
            C48c c48cA0V2 = C18P.A0V(sharedPreferences.A00);
            c48cA0V2.CkB(C18N.A0S(c28051Cd, "background_job_frequency"), 0L);
            c48cA0V2.commit();
        }
    }

    private final InterfaceC90234Iy getViewerContextManager() {
        return (InterfaceC90234Iy) C273418w.A0D(this.viewerContextManager$delegate);
    }

    private final void removeLogSinks(ImmutableMap immutableMap) {
        if (immutableMap != null) {
            Iterator itA15 = ECH.A15(immutableMap);
            while (itA15.hasNext()) {
                Log.nativeRemoveLogSink(AnonymousClass001.A0j(AnonymousClass001.A13(itA15)));
            }
        }
    }

    @Override // androidx.work.Worker
    public MWH doWork() {
        onWorkStart();
        FbUserSession fbUserSession = C19p.A07;
        cancelWork(C1BN.A06(getViewerContextManager()));
        ((MessengerPapayaBatchFederatedAnalyticsWorker) this).mQPLLogger.A01();
        return new C111405Ki();
    }

    public abstract ImmutableSet getClientTags(FbUserSession fbUserSession);

    public abstract ImmutableMap getExecutorFactories(FbUserSession fbUserSession);

    public abstract String getExecutorName(FbUserSession fbUserSession);

    public abstract String getLocalDataDirectoryPath(FbUserSession fbUserSession);

    public abstract ImmutableMap getLogSinks();

    public abstract String getPopulationName();

    public abstract ScheduledExecutorService getScheduledExecutorService();

    public abstract String getSharedDataDirectoryPath();

    public abstract C48609NCd getSharedPreferences();

    public abstract ITransport getTransport(FbUserSession fbUserSession);

    public abstract boolean isFederatedAnalyticsEnabled(FbUserSession fbUserSession);

    public abstract void onWorkComplete(boolean z, Throwable th);

    public abstract void onWorkStart();
}

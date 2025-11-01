package com.facebook.papaya.p085fb.messenger;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.papaya.client.PapayaJNI;
import com.facebook.papaya.client.platform.PlatformResourceChecker;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C118175hA;
import p000X.C118685iS;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C29931Lm;
import p000X.C59122Tia;
import p000X.InterfaceC60147UAr;
import p000X.RunnableC59668Tuy;

/* loaded from: classes4.dex */
public class MessengerPapayaExecutionJobService extends JobService {
    public C0M4 A00;
    public C118685iS A01;
    public InterfaceC60147UAr A02;
    public ExecutorService A03;

    public MessengerPapayaExecutionJobService(int i) {
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.papaya.fb.messenger.MessengerPapayaExecutionJobService) */
    public static synchronized ExecutorService A00(MessengerPapayaExecutionJobService messengerPapayaExecutionJobService) {
        ExecutorService executorServiceNewSingleThreadExecutor;
        synchronized (messengerPapayaExecutionJobService) {
            executorServiceNewSingleThreadExecutor = messengerPapayaExecutionJobService.A03;
            if (executorServiceNewSingleThreadExecutor == null) {
                executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                messengerPapayaExecutionJobService.A03 = executorServiceNewSingleThreadExecutor;
            }
        }
        return executorServiceNewSingleThreadExecutor;
    }

    public static void A01(JobParameters jobParameters, MessengerPapayaExecutionJobService messengerPapayaExecutionJobService, Throwable th) {
        if (th != null) {
            C18960nH.A08(MessengerPapayaExecutionJobService.class, "Failed to run papaya", th, C18N.A1Z());
        }
        InterfaceC60147UAr interfaceC60147UAr = messengerPapayaExecutionJobService.A02;
        if (interfaceC60147UAr != null) {
            interfaceC60147UAr.C5m(th);
        }
        messengerPapayaExecutionJobService.jobFinished(jobParameters, false);
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1915368007);
        int iA04 = C0DX.A04(1575337986);
        int iA002 = AbstractC07770Ce.A00(this, -2038292478);
        int iA042 = C0DX.A04(1604463720);
        super.onCreate();
        InterfaceC60147UAr interfaceC60147UAr = this.A02;
        if (interfaceC60147UAr != null) {
            interfaceC60147UAr.onLog("Execution job created");
        }
        C0DX.A0A(1840481080, iA042);
        AbstractC07770Ce.A02(1635578595, iA002);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(AbstractC93754aD.A0N(this), 49300);
        this.A00 = c29931LmA0L;
        if (((C118175hA) c29931LmA0L.get()).A0D != null) {
            C0M4 c0m4 = this.A00;
            Preconditions.checkNotNull(c0m4);
            this.A02 = new C59122Tia(((C118175hA) c0m4.get()).A0D, this);
        }
        C0DX.A0A(2086325745, iA04);
        AbstractC07770Ce.A02(-933228609, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(724985562);
        super.onDestroy();
        InterfaceC60147UAr interfaceC60147UAr = this.A02;
        if (interfaceC60147UAr != null) {
            interfaceC60147UAr.onLog("Execution job destroyed");
        }
        InterfaceC60147UAr interfaceC60147UAr2 = this.A02;
        if (interfaceC60147UAr2 != null) {
            interfaceC60147UAr2.onDestroy();
        }
        C0DX.A0A(-1091795650, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.job.JobService
    public synchronized boolean onStartJob(JobParameters jobParameters) {
        InterfaceC60147UAr interfaceC60147UAr = this.A02;
        if (interfaceC60147UAr != null) {
            interfaceC60147UAr.onLog("Started job service");
        }
        C0M4 c0m4 = this.A00;
        Preconditions.checkNotNull(c0m4);
        if (!C18N.A1X(C1CO.A09(c0m4), 36316890542059378L)) {
            return false;
        }
        A00(this).execute(new RunnableC59668Tuy(jobParameters, this));
        return true;
    }

    @Override // android.app.job.JobService
    public synchronized boolean onStopJob(JobParameters jobParameters) {
        InterfaceC60147UAr interfaceC60147UAr = this.A02;
        if (interfaceC60147UAr != null) {
            interfaceC60147UAr.onLog("Execution job stopped");
        }
        InterfaceC60147UAr interfaceC60147UAr2 = this.A02;
        if (interfaceC60147UAr2 != null) {
            interfaceC60147UAr2.CWw(PlatformResourceChecker.hasUnmeteredConnectivity(this) ? "unmetered" : PlatformResourceChecker.hasNetworkConnectivity(this) ? XplatRemoteAsset.UNKNOWN : "none", PlatformResourceChecker.isDeviceIdle(this), PlatformResourceChecker.hasExternalPower(this));
        }
        final C118685iS c118685iS = this.A01;
        if (c118685iS != null) {
            final SettableFuture settableFutureA0f = C18N.A0f();
            c118685iS.A04.execute(new Runnable() { // from class: X.RRA
                public static final String __redex_internal_original_name = "Papaya$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    C118685iS c118685iS2 = c118685iS;
                    SettableFuture settableFuture = settableFutureA0f;
                    c118685iS2.A00.A00();
                    PapayaJNI.stop();
                    settableFuture.set(null);
                }
            });
        }
        return false;
    }

    public MessengerPapayaExecutionJobService() {
    }
}

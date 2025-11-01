package com.facebook.common.jobscheduler.compat;

import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.facebook.bugreporter.core.scheduler.LollipopBugReportService;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.errorreporting.memory.service.jobschedulercompat.fbsvc.DumperUploadService;
import com.facebook.common.jobscheduler.compat.JobServiceCompat;
import com.facebook.conditionalworker.LollipopConditionalWorkerService;
import com.facebook.graphql.executor.offlinemutations.OfflineMutationsRetryJobService;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import com.facebook.profilo.upload.TraceUploadRetryJob;
import com.facebook.push.adm.AdmWorkLollipopService;
import com.facebook.push.fcm.GetFcmTokenRegistrarLollipopService;
import com.facebook.push.registration.FacebookPushServerFinishNotifiedLollipopService;
import com.facebook.push.registration.FacebookPushServerRegistrarLollipopService;
import com.facebook.push.registration.PushNegativeFeedbackLollipopService;
import com.facebook.pushlite.PushLiteLollipopJobService;
import java.util.concurrent.Executor;
import p000X.AbstractC07770Ce;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0v3;
import p000X.C117915gd;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C44857L8t;
import p000X.C4N4;
import p000X.C5HD;
import p000X.C80863p3;
import p000X.C80883pH;
import p000X.C89884He;
import p000X.InterfaceC50450OTf;
import p000X.L89;
import p000X.LX1;
import p000X.LX2;
import p000X.LX3;
import p000X.LX4;
import p000X.MYR;
import p000X.SAI;

/* loaded from: classes3.dex */
public abstract class JobServiceCompat extends JobService {
    private MYR A00() {
        C4N4 c4n4;
        C4N4 c4n42;
        if (this instanceof FacebookPushServerFinishNotifiedLollipopService) {
            FacebookPushServerFinishNotifiedLollipopService facebookPushServerFinishNotifiedLollipopService = (FacebookPushServerFinishNotifiedLollipopService) this;
            synchronized (this) {
                C4N4 c4n43 = facebookPushServerFinishNotifiedLollipopService.A00;
                c4n42 = c4n43;
                if (c4n43 == null) {
                    C5HD c5hd = (C5HD) C272118f.A01(49263);
                    facebookPushServerFinishNotifiedLollipopService.A00 = c5hd;
                    c4n42 = c5hd;
                }
            }
            return c4n42;
        }
        if (this instanceof DumperUploadService) {
            final DumperUploadService dumperUploadService = (DumperUploadService) this;
            final FBMemoryManager fBMemoryManager = (FBMemoryManager) AbstractC272018e.A05(32838);
            if (C0v3.A0B != null) {
                return new C117915gd((Executor) C272118f.A01(16414), new Runnable() { // from class: X.5gc
                    public static final String __redex_internal_original_name = "DumperUploadService$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        fBMemoryManager.A01();
                    }
                });
            }
            synchronized (FBMemoryManager.class) {
                FBMemoryManager.A0J = true;
            }
            return new MYR() { // from class: X.4Pa
                @Override // p000X.MYR
                public boolean A01(int i) {
                    return true;
                }

                @Override // p000X.MYR
                public boolean A02(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
                    return false;
                }
            };
        }
        if (this instanceof LollipopConditionalWorkerService) {
            LollipopConditionalWorkerService lollipopConditionalWorkerService = (LollipopConditionalWorkerService) this;
            L89 l89 = lollipopConditionalWorkerService.A00;
            if (l89 != null) {
                return l89;
            }
            L89 l892 = (L89) C272118f.A01(131080);
            lollipopConditionalWorkerService.A00 = l892;
            return l892;
        }
        if (this instanceof PushNegativeFeedbackLollipopService) {
            PushNegativeFeedbackLollipopService pushNegativeFeedbackLollipopService = (PushNegativeFeedbackLollipopService) this;
            synchronized (this) {
                C4N4 c4n44 = pushNegativeFeedbackLollipopService.A00;
                c4n4 = c4n44;
                if (c4n44 == null) {
                    C89884He c89884He = (C89884He) C272118f.A01(32953);
                    pushNegativeFeedbackLollipopService.A00 = c89884He;
                    c4n4 = c89884He;
                }
            }
            return c4n4;
        }
        if (this instanceof GetFcmTokenRegistrarLollipopService) {
            GetFcmTokenRegistrarLollipopService getFcmTokenRegistrarLollipopService = (GetFcmTokenRegistrarLollipopService) this;
            synchronized (this) {
                C4N4 c4n45 = getFcmTokenRegistrarLollipopService.A00;
                c4n42 = c4n45;
                if (c4n45 == null) {
                    C44857L8t c44857L8t = (C44857L8t) C272118f.A01(131155);
                    getFcmTokenRegistrarLollipopService.A00 = c44857L8t;
                    c4n42 = c44857L8t;
                    if (c44857L8t == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                }
            }
        } else {
            if (this instanceof PushLiteLollipopJobService) {
                return SAI.A03;
            }
            if (this instanceof TraceUploadRetryJob) {
                final TraceUploadRetryJob traceUploadRetryJob = (TraceUploadRetryJob) this;
                return new MYR() { // from class: X.4Pb
                    @Override // p000X.MYR
                    public boolean A01(int i) {
                        return false;
                    }

                    @Override // p000X.MYR
                    public boolean A02(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
                        if (C01l.A06()) {
                            ((Executor) C272118f.A01(16422)).execute(new Runnable() { // from class: X.4Xj
                                public static final String __redex_internal_original_name = "TraceUploadRetryJob$1$1";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C01l.A00().A08();
                                }
                            });
                        }
                        return false;
                    }
                };
            }
            if (this instanceof FacebookPushServerRegistrarLollipopService) {
                FacebookPushServerRegistrarLollipopService facebookPushServerRegistrarLollipopService = (FacebookPushServerRegistrarLollipopService) this;
                synchronized (this) {
                    C4N4 c4n46 = facebookPushServerRegistrarLollipopService.A00;
                    c4n4 = c4n46;
                    if (c4n46 == null) {
                        LX3 lx3 = (LX3) C272118f.A01(131981);
                        facebookPushServerRegistrarLollipopService.A00 = lx3;
                        c4n4 = lx3;
                    }
                }
            } else if (this instanceof AdmWorkLollipopService) {
                AdmWorkLollipopService admWorkLollipopService = (AdmWorkLollipopService) this;
                synchronized (this) {
                    C4N4 c4n47 = admWorkLollipopService.A00;
                    c4n4 = c4n47;
                    if (c4n47 == null) {
                        LX4 lx4 = (LX4) C272118f.A01(131980);
                        admWorkLollipopService.A00 = lx4;
                        c4n4 = lx4;
                    }
                }
            } else {
                if (!(this instanceof OfflineMutationsRetryJobService)) {
                    LollipopBugReportService lollipopBugReportService = (LollipopBugReportService) this;
                    LX2 lx2 = lollipopBugReportService.A00;
                    if (lx2 == null) {
                        lx2 = (LX2) C272118f.A01(131587);
                    }
                    if (lollipopBugReportService.A00 != null) {
                        return lx2;
                    }
                    lollipopBugReportService.A00 = lx2;
                    return lx2;
                }
                OfflineMutationsRetryJobService offlineMutationsRetryJobService = (OfflineMutationsRetryJobService) this;
                synchronized (this) {
                    C4N4 c4n48 = offlineMutationsRetryJobService.A00;
                    c4n4 = c4n48;
                    if (c4n48 == null) {
                        LX1 lx1 = (LX1) C272118f.A01(131321);
                        offlineMutationsRetryJobService.A00 = lx1;
                        c4n4 = lx1;
                    }
                }
            }
        }
        return c4n4;
        return c4n42;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, -1247149497);
        int iA04 = C0DX.A04(925118995);
        A00();
        C0DX.A0A(901688396, iA04);
        AbstractC07770Ce.A03(2098813214, iA01);
        return 2;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(final JobParameters jobParameters) {
        PersistableBundle extras = jobParameters.getExtras();
        boolean z = false;
        if (extras == null) {
            C18960nH.A0E("JobServiceCompat", AbstractC44809L6o.A00(88));
        } else {
            if (BuildConstants.A01() == extras.getInt("__VERSION_CODE", 0)) {
                z = true;
            }
        }
        boolean zA02 = false;
        if (z) {
            int jobId = jobParameters.getJobId();
            try {
                C80863p3 c80863p3A00 = C80863p3.A00(this, 0);
                Class<?> cls = getClass();
                Class cls2 = (Class) c80863p3A00.A02.get(jobId);
                if (cls2 != null) {
                    if (cls2.equals(cls)) {
                        zA02 = A00().A02(new Bundle(jobParameters.getExtras()), new InterfaceC50450OTf(jobParameters, this, this) { // from class: X.5HE
                            public final JobParameters A00;
                            public final Context A01;
                            public final /* synthetic */ JobServiceCompat A02;

                            {
                                this.A02 = this;
                                this.A00 = jobParameters;
                                this.A01 = this;
                            }

                            @Override // p000X.InterfaceC50450OTf
                            public void CAi(boolean z2) {
                                JobServiceCompat jobServiceCompat = this.A02;
                                JobParameters jobParameters2 = this.A00;
                                jobServiceCompat.jobFinished(jobParameters2, z2);
                                if (z2) {
                                    return;
                                }
                                C80883pH c80883pHA00 = C80883pH.A00(this.A01);
                                synchronized (c80883pHA00) {
                                    c80883pHA00.A00.put(jobParameters2.getJobId(), false);
                                }
                            }
                        }, jobParameters.getJobId());
                        if (!zA02) {
                            C80883pH c80883pHA00 = C80883pH.A00(this);
                            synchronized (c80883pHA00) {
                                c80883pHA00.A00.put(jobParameters.getJobId(), false);
                            }
                            return zA02;
                        }
                    }
                }
            } catch (RuntimeException unused) {
                C18960nH.A0N("JobServiceCompat", "Runtime error getting service info, cancelling: %d", AnonymousClass001.A1Z(jobId));
            }
            ((JobScheduler) getSystemService("jobscheduler")).cancel(jobParameters.getJobId());
            return false;
        }
        jobParameters.getJobId();
        return zA02;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zA01 = A00().A01(jobParameters.getJobId());
        if (zA01) {
            return zA01;
        }
        C80883pH c80883pHA00 = C80883pH.A00(this);
        synchronized (c80883pHA00) {
            c80883pHA00.A00.put(jobParameters.getJobId(), false);
        }
        return zA01;
    }
}

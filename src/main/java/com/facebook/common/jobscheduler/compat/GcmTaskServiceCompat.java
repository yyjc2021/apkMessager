package com.facebook.common.jobscheduler.compat;

import android.app.AlarmManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.bugreporter.core.scheduler.GCMBugReportService;
import com.facebook.common.gcmcompat.OneoffTask;
import com.facebook.conditionalworker.GooglePlayConditionalWorkerService;
import com.facebook.graphql.executor.offlinemutations.OfflineMutationsRetryGCMTaskService;
import com.facebook.inject.FbInjector;
import com.facebook.push.adm.AdmWorkGCMService;
import com.facebook.push.fcm.GetFcmTokenRegistrarGCMService;
import com.facebook.push.registration.FacebookPushServerFinishNotifiedGCMService;
import com.facebook.push.registration.FacebookPushServerRegistrarGCMService;
import com.facebook.push.registration.PushNegativeFeedbackGCMService;
import com.facebook.pushlite.PushLiteGCMJobService;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC47125Mcl;
import p000X.AbstractServiceC44860L8y;
import p000X.AnonymousClass001;
import p000X.C072409y;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C44857L8t;
import p000X.ECH;
import p000X.MLT;
import p000X.MYR;
import p000X.NNC;
import p000X.SAI;

/* loaded from: classes9.dex */
public abstract class GcmTaskServiceCompat extends AbstractServiceC44860L8y {
    public static GoogleApiAvailability A00;
    public static final long A01;
    public static final long A02;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        A02 = timeUnit.toMillis(5L);
        A01 = timeUnit.toMillis(2L);
        A00 = GoogleApiAvailability.A00;
    }

    public MYR A00() {
        Object objA0D;
        MYR myr;
        if (this instanceof PushLiteGCMJobService) {
            return SAI.A03;
        }
        if (this instanceof PushNegativeFeedbackGCMService) {
            synchronized (this) {
                if (FbInjector.A02 == null) {
                    FbInjector.setApplication(getApplication());
                }
                myr = (MYR) C272118f.A01(32953);
            }
            return myr;
        }
        if (this instanceof FacebookPushServerRegistrarGCMService) {
            synchronized (this) {
                if (FbInjector.A02 == null) {
                    FbInjector.setApplication(getApplication());
                }
                myr = (MYR) C272118f.A01(131981);
            }
        } else if (this instanceof FacebookPushServerFinishNotifiedGCMService) {
            FacebookPushServerFinishNotifiedGCMService facebookPushServerFinishNotifiedGCMService = (FacebookPushServerFinishNotifiedGCMService) this;
            synchronized (this) {
                myr = facebookPushServerFinishNotifiedGCMService.A00;
            }
        } else if (this instanceof GetFcmTokenRegistrarGCMService) {
            GetFcmTokenRegistrarGCMService getFcmTokenRegistrarGCMService = (GetFcmTokenRegistrarGCMService) this;
            synchronized (this) {
                C44857L8t c44857L8t = getFcmTokenRegistrarGCMService.A00;
                myr = c44857L8t;
                if (c44857L8t == null) {
                    C44857L8t c44857L8t2 = (C44857L8t) C272118f.A01(131155);
                    getFcmTokenRegistrarGCMService.A00 = c44857L8t2;
                    myr = c44857L8t2;
                    if (c44857L8t2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                }
            }
        } else {
            if (!(this instanceof AdmWorkGCMService)) {
                if (this instanceof OfflineMutationsRetryGCMTaskService) {
                    objA0D = C272118f.A01(131321);
                } else if (this instanceof GooglePlayConditionalWorkerService) {
                    C0M4 c0m4 = ((GooglePlayConditionalWorkerService) this).A00;
                    c0m4.get();
                    objA0D = c0m4.get();
                } else {
                    objA0D = C273418w.A0D(((GCMBugReportService) this).A00);
                }
                return (MYR) objA0D;
            }
            AdmWorkGCMService admWorkGCMService = (AdmWorkGCMService) this;
            synchronized (this) {
                C0M4 c0m42 = admWorkGCMService.A00;
                c0m42.get();
                myr = (MYR) c0m42.get();
            }
        }
        return myr;
    }

    @Override // p000X.AbstractServiceC44860L8y, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) throws MLT {
        int iOnStartCommand;
        int i3;
        int i4;
        int iA01 = AbstractC07770Ce.A01(this, 2000333845);
        int iA04 = C0DX.A04(-1344329694);
        try {
            if (intent == null) {
                MLT mlt = new MLT("Received a null intent, did you ever return START_STICKY?");
                C0DX.A0A(852979966, iA04);
                AbstractC07770Ce.A03(1283764449, iA01);
                throw mlt;
            }
            String action = intent.getAction();
            if (action == null) {
                C0DX.A0A(609333806, iA04);
                i4 = -1133190647;
            } else {
                if (!action.startsWith("com.facebook.common.jobscheduler.compat.GcmTaskServiceCompat.gms.TRY_SCHEDULE-")) {
                    if (action.startsWith("com.google")) {
                        iOnStartCommand = super.onStartCommand(intent, i, i2);
                        C0DX.A0A(-1764068050, iA04);
                        i3 = -1716326680;
                    } else {
                        A00();
                        iOnStartCommand = 2;
                        C0DX.A0A(-1014263248, iA04);
                        i3 = 1912722048;
                    }
                    AbstractC07770Ce.A03(i3, iA01);
                    return iOnStartCommand;
                }
                Bundle extras = intent.getExtras();
                if (extras.getString("job_tag", null) == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Invalid job_tag: ");
                    throw new MLT(AnonymousClass001.A0b(extras.get("job_tag"), sbA0k));
                }
                OneoffTask oneoffTask = (OneoffTask) extras.getParcelable("task");
                if (oneoffTask == null) {
                    throw new MLT("Missing task");
                }
                int i5 = extras.getInt("num_failures", -1);
                if (i5 <= 0) {
                    throw new MLT(AbstractC10760Rg.A0V("invalid num_failures: ", i5));
                }
                int iA00 = AbstractC44810L6p.A00(this, A00);
                if (iA00 == 0) {
                    try {
                        NNC.A01(this).A03(oneoffTask);
                    } catch (IllegalArgumentException e) {
                        AbstractC47125Mcl.A00(new ComponentName(this, oneoffTask.A04), this, e);
                    }
                } else if (i5 >= 3) {
                    String str = oneoffTask.A05;
                    AtomicBoolean atomicBoolean = GooglePlayServicesUtil.A02;
                    C18960nH.A0P("GcmTaskServiceCompat", "Job %s was not scheduled because Google Play Services became consistentlyunavailable after initial check: %s", str, ConnectionResult.A00(iA00));
                } else {
                    AtomicBoolean atomicBoolean2 = GooglePlayServicesUtil.A02;
                    int i6 = i5 + 1;
                    try {
                        String str2 = oneoffTask.A05;
                        Intent intent2 = C18N.A0E(this, Class.forName(oneoffTask.A04)).setAction(AbstractC10760Rg.A0Z("com.facebook.common.jobscheduler.compat.GcmTaskServiceCompat.gms.TRY_SCHEDULE-", str2)).setPackage(getPackageName());
                        Bundle bundleA04 = ECH.A04("job_tag", str2);
                        bundleA04.putParcelable("task", oneoffTask);
                        bundleA04.putInt("num_failures", i6);
                        intent2.putExtras(bundleA04);
                        long jElapsedRealtime = SystemClock.elapsedRealtime() + A02;
                        AlarmManager alarmManager = (AlarmManager) getSystemService("alarm");
                        C072409y c072409y = new C072409y();
                        c072409y.A0C(intent2);
                        c072409y.A08();
                        alarmManager.set(2, jElapsedRealtime, c072409y.A03(this, 0, 134217728));
                    } catch (ClassNotFoundException e2) {
                        throw AnonymousClass001.A0U(e2);
                    }
                }
                C0DX.A0A(-647072025, iA04);
                i4 = -701478998;
            }
            AbstractC07770Ce.A03(i4, iA01);
            return 2;
        } catch (MLT e3) {
            C18960nH.A0H("GcmTaskServiceCompat", "Unexpected service start parameters", e3);
            C0DX.A0A(258257326, iA04);
            AbstractC07770Ce.A03(1752497614, iA01);
            return 2;
        }
    }
}

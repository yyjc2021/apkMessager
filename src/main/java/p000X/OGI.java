package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.facebook.analytics2.logger.GooglePlayUploadService;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.gcmcompat.OneoffTask;
import com.facebook.common.jobscheduler.compat.GcmTaskServiceCompat;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OGI implements Runnable {
    public static final String __redex_internal_original_name = "GcmTaskService$Job";
    public final Bundle A00;
    public final InterfaceC50448OTd A01;
    public final String A02;
    public final /* synthetic */ AbstractServiceC44860L8y A03;

    public OGI(Bundle bundle, AbstractServiceC44860L8y abstractServiceC44860L8y, InterfaceC50448OTd interfaceC50448OTd, String str) {
        this.A03 = abstractServiceC44860L8y;
        this.A02 = str;
        this.A01 = interfaceC50448OTd;
        this.A00 = bundle;
    }

    private void A00(int i) {
        String str;
        AbstractServiceC44860L8y abstractServiceC44860L8y = this.A03;
        synchronized (abstractServiceC44860L8y.A03) {
            try {
                try {
                    this.A01.Bcr(i);
                    str = this.A02;
                } catch (RemoteException e) {
                    str = this.A02;
                    C18960nH.A0N("GcmTaskService", "Error reporting result of operation to scheduler for %s", str, e);
                }
                AbstractServiceC44860L8y.A02(abstractServiceC44860L8y, str);
            } catch (Throwable th) {
                AbstractServiceC44860L8y.A02(abstractServiceC44860L8y, this.A02);
                throw th;
            }
        }
    }

    public void A01() {
        ExecutorService executorServiceNewFixedThreadPool;
        try {
            AbstractServiceC44860L8y abstractServiceC44860L8y = this.A03;
            synchronized (abstractServiceC44860L8y) {
                executorServiceNewFixedThreadPool = abstractServiceC44860L8y.A01;
                if (executorServiceNewFixedThreadPool == null) {
                    executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new L9A());
                    abstractServiceC44860L8y.A01 = executorServiceNewFixedThreadPool;
                }
            }
            executorServiceNewFixedThreadPool.execute(this);
        } catch (RejectedExecutionException e) {
            C18960nH.A0H("GcmTaskService", "Executor is shutdown. onDestroy was called but main looper had an unprocessed start task message. The task will be retried with backoff delay.", e);
            A00(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws MLR, TimeoutException {
        int i;
        boolean zA01;
        long jUptimeMillis;
        AbstractServiceC44860L8y abstractServiceC44860L8y = this.A03;
        String str = this.A02;
        Bundle bundle = this.A00;
        MQG mqg = new MQG();
        mqg.A01 = str;
        mqg.A00 = bundle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (abstractServiceC44860L8y instanceof GcmTaskServiceCompat) {
            GcmTaskServiceCompat gcmTaskServiceCompat = (GcmTaskServiceCompat) abstractServiceC44860L8y;
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            C80863p3 c80863p3A00 = C80863p3.A00(gcmTaskServiceCompat, 1);
            int i2 = str.matches("[0-9]+") ? Integer.parseInt(str) : 0;
            Class<?> cls = gcmTaskServiceCompat.getClass();
            Object obj = c80863p3A00.A02.get(i2);
            if (obj == null || !obj.equals(cls)) {
                C18960nH.A0N("GcmTaskServiceCompat", "Invalid GCM task id, cancelling: %s", str);
                try {
                    NNC nncA01 = NNC.A01(gcmTaskServiceCompat);
                    Context context = nncA01.A00;
                    ComponentName componentName = new ComponentName(context, cls);
                    OneoffTask.A01(str);
                    NNC.A02(nncA01, componentName.getClassName());
                    Intent intentA00 = NNC.A00(componentName, nncA01, "CANCEL_TASK");
                    if (intentA00 != null) {
                        intentA00.putExtra(FalcoACSProvider.TAG, str);
                        intentA00.putExtra("component", componentName);
                        context.sendBroadcast(intentA00);
                    }
                } catch (IllegalArgumentException e) {
                    AbstractC47125Mcl.A00(new ComponentName(gcmTaskServiceCompat, cls), gcmTaskServiceCompat, e);
                }
                Intent intent = C18N.A0E(gcmTaskServiceCompat, cls).setAction(AbstractC10760Rg.A0Z("com.facebook.common.jobscheduler.compat.GcmTaskServiceCompat.gms.TRY_SCHEDULE-", str)).setPackage(gcmTaskServiceCompat.getPackageName());
                C072409y c072409y = new C072409y();
                c072409y.A0C(intent);
                c072409y.A08();
                PendingIntent pendingIntentA03 = c072409y.A03(gcmTaskServiceCompat, 0, Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
                if (pendingIntentA03 != null) {
                    ((AlarmManager) gcmTaskServiceCompat.getSystemService("alarm")).cancel(pendingIntentA03);
                }
            } else {
                C49199Njd c49199Njd = new C49199Njd();
                Bundle bundle2 = mqg.A00;
                if (bundle2 == null) {
                    bundle2 = Bundle.EMPTY;
                }
                if (gcmTaskServiceCompat.A00().A02(bundle2, c49199Njd, i2)) {
                    try {
                        jUptimeMillis = GcmTaskServiceCompat.A01 - (SystemClock.uptimeMillis() - jUptimeMillis2);
                        while (true) {
                            try {
                                break;
                            } catch (InterruptedException unused) {
                                jUptimeMillis = (SystemClock.uptimeMillis() + jUptimeMillis) - SystemClock.uptimeMillis();
                            }
                        }
                    } catch (TimeoutException unused2) {
                        zA01 = gcmTaskServiceCompat.A00().A01(i2);
                    }
                    if (!c49199Njd.A00.await(jUptimeMillis, TimeUnit.MILLISECONDS)) {
                        throw new TimeoutException();
                    }
                    zA01 = c49199Njd.A01;
                    i = 1;
                    if (!zA01) {
                    }
                }
            }
            i = 0;
        } else {
            GooglePlayUploadService googlePlayUploadService = (GooglePlayUploadService) abstractServiceC44860L8y;
            try {
                if (bundle == null) {
                    C18960nH.A0E("GooglePlayUploadService", "Job with no build ID, cancelling job");
                } else {
                    int i3 = bundle.getInt("__VERSION_CODE", 0);
                    int iA01 = BuildConstants.A01();
                    if (iA01 != i3) {
                        C18960nH.A0N("GooglePlayUploadService", "Job with old build ID: %d, cancelling job, expected: %d", Integer.valueOf(i3), Integer.valueOf(iA01));
                    } else {
                        long jUptimeMillis3 = SystemClock.uptimeMillis();
                        try {
                            int iA012 = AbstractC93734aB.A01(2, mqg.A01.split("-", 3));
                            AnonymousClass405 anonymousClass405 = new AnonymousClass405(bundle);
                            String string = bundle.getString("action");
                            C48988NeZ c48988NeZ = new C48988NeZ();
                            googlePlayUploadService.A00.A05(anonymousClass405, c48988NeZ, string, iA012, 1);
                            try {
                                long jUptimeMillis4 = GooglePlayUploadService.A03 - (SystemClock.uptimeMillis() - jUptimeMillis3);
                                while (true) {
                                    try {
                                        break;
                                    } catch (InterruptedException unused3) {
                                        jUptimeMillis4 = (SystemClock.uptimeMillis() + jUptimeMillis4) - SystemClock.uptimeMillis();
                                    }
                                }
                                if (!c48988NeZ.A00.await(jUptimeMillis4, TimeUnit.MILLISECONDS)) {
                                    throw new TimeoutException();
                                }
                                i = c48988NeZ.A01;
                            } catch (TimeoutException unused4) {
                                googlePlayUploadService.A00.A04(iA012);
                                i = 1;
                            }
                        } catch (RuntimeException e2) {
                            throw new MLR(e2.getMessage());
                        }
                    }
                }
                i = 2;
            } catch (MLR | NumberFormatException e3) {
                C18960nH.A0I("GooglePlayUploadService", "Misunderstood job extras: %s", e3);
                i = 2;
            }
        }
        A00(i);
    }
}

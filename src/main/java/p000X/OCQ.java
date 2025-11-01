package p000X;

import android.app.job.JobParameters;
import android.content.ContentResolver;
import android.content.pm.PackageManager;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.facebook.voltron.download.scheduledinstaller.OxygenScheduledInstallerJobService;
import java.util.List;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OCQ implements Runnable {
    public static final String __redex_internal_original_name = "OxygenScheduledInstallerJobService$onStartJob$1";
    public final /* synthetic */ JobParameters A00;
    public final /* synthetic */ OxygenScheduledInstallerJobService A01;

    public OCQ(JobParameters jobParameters, OxygenScheduledInstallerJobService oxygenScheduledInstallerJobService) {
        this.A01 = oxygenScheduledInstallerJobService;
        this.A00 = jobParameters;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0044  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        HandlerThread handlerThread;
        OxygenScheduledInstallerJobService oxygenScheduledInstallerJobService = this.A01;
        JobParameters jobParameters = this.A00;
        C056302e c056302e = oxygenScheduledInstallerJobService.A01;
        if (c056302e == null) {
            C24750yX.A0O("lightSharedPreferencesFactory");
            throw C0RU.createAndThrow();
        }
        List listA00 = OxygenScheduledInstallerJobService.A00(c056302e, oxygenScheduledInstallerJobService);
        boolean z = false;
        boolean z2 = listA00.isEmpty() ? false : true;
        PackageManager packageManager = oxygenScheduledInstallerJobService.getPackageManager();
        C24750yX.A0C(packageManager);
        if (!C59992nu.A02(oxygenScheduledInstallerJobService, packageManager)) {
            z2 = false;
        }
        boolean zIsOverrideDeadlineExpired = jobParameters.isOverrideDeadlineExpired();
        if (zIsOverrideDeadlineExpired) {
            z2 = false;
        }
        if (!C3MC.A01(AbstractC22353AkE.A08(oxygenScheduledInstallerJobService))) {
            z = z2;
            if (!z2) {
            }
            if (z) {
                return;
            }
            try {
                C49670Nte c49670Nte = new C49670Nte();
                C60342oW c60342oW = new C60342oW();
                c60342oW.A00 = c49670Nte;
                ContentResolver contentResolver = oxygenScheduledInstallerJobService.getContentResolver();
                synchronized (oxygenScheduledInstallerJobService) {
                    try {
                        HandlerThread handlerThread2 = oxygenScheduledInstallerJobService.A00;
                        if (handlerThread2 == null || handlerThread2.getLooper() == null) {
                            HandlerThread handlerThread3 = new HandlerThread("OxygenSessionStateThread");
                            AbstractC11190Tg.A00(handlerThread3);
                            oxygenScheduledInstallerJobService.A00 = handlerThread3;
                            handlerThread3.start();
                        }
                        handlerThread = oxygenScheduledInstallerJobService.A00;
                        if (handlerThread == null) {
                            C24750yX.A0O("oxygenHandlerThread");
                            throw C0RU.createAndThrow();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C59992nu c59992nu = new C59992nu(contentResolver, oxygenScheduledInstallerJobService, AbstractC36437HSs.A0W(handlerThread), c60342oW);
                long jA03 = c59992nu.A03(listA00, true);
                C675534o c675534o = oxygenScheduledInstallerJobService.A02;
                if (c675534o == null) {
                    c675534o = new C675534o();
                    ((AbstractC49669Ntd) c675534o).A00 = c59992nu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c675534o.A00 = oxygenScheduledInstallerJobService;
                    c675534o.A01 = c59992nu;
                    c675534o.A02 = AnonymousClass001.A0w();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    oxygenScheduledInstallerJobService.A02 = c675534o;
                }
                c59992nu.A04(c675534o);
                C60932pX c60932pX = new C60932pX();
                C60942pY c60942pY = c60932pX.A00;
                ExecutorService executorService = oxygenScheduledInstallerJobService.A03;
                if (executorService == null) {
                    C24750yX.A0O("backgroundExecutorService");
                    throw C0RU.createAndThrow();
                }
                c60942pY.A06(new C49835O0n(jobParameters, oxygenScheduledInstallerJobService, 3), executorService);
                synchronized (c675534o) {
                    try {
                        c675534o.A02.put(Long.valueOf(jA03), c60932pX);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            } catch (DeadObjectException e) {
                C18960nH.A0Q("OxygenScheduledInstallerJobService", e, "DeadObjectException calling constructModulesApi");
                return;
            } catch (UnsupportedOperationException e2) {
                e = e2;
                str = "UnsupportedOperationException calling constructModulesApi - ModulesApi is probably disabled";
                C18960nH.A0Q("OxygenScheduledInstallerJobService", e, str);
                return;
            } catch (Throwable th3) {
                e = th3;
                str = "Exception calling constructModulesApi - don't know specific error";
                C18960nH.A0Q("OxygenScheduledInstallerJobService", e, str);
                return;
            }
        }
        zIsOverrideDeadlineExpired = false;
        oxygenScheduledInstallerJobService.jobFinished(jobParameters, zIsOverrideDeadlineExpired);
        if (z) {
        }
    }
}

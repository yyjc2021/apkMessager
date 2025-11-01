package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.orca.R;
import com.facebook.profilo.upload.TraceUploadRetryJob;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1UI */
/* loaded from: classes2.dex */
public final class C1UI implements InterfaceC24860yi, CallerContextable {
    public static final long A0A;
    public static final long A0B;
    public static final String __redex_internal_original_name = "BackgroundUploadServiceImpl";
    public int A00;
    public long A01;
    public ArrayList A02;
    public ExecutorService A03 = null;
    public final C1UK A04;
    public final C1UN A05;
    public final C1UM A06;
    public final C4J0 A07;
    public final Set A08;
    public final ExecutorService A09;

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        A0B = timeUnit.convert(1L, TimeUnit.MINUTES);
        A0A = timeUnit.convert(6L, TimeUnit.HOURS);
    }

    public C1UI() {
        C4J0 c4j0 = (C4J0) AbstractC272018e.A08(null, null, 65986);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        C1UK c1uk = (C1UK) C272118f.A01(65733);
        C1UM c1um = (C1UM) C272118f.A01(16632);
        C1UN c1un = (C1UN) AbstractC272018e.A08(null, null, 66315);
        this.A07 = c4j0;
        this.A09 = executorService;
        this.A04 = c1uk;
        this.A06 = c1um;
        this.A05 = c1un;
        this.A08 = new HashSet(10);
        this.A02 = new ArrayList(2);
    }

    private synchronized void A00(final C0Kt c0Kt, List list, final boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final File file = (File) it.next();
            Set set = this.A08;
            synchronized (set) {
                try {
                    if (!set.contains(file)) {
                        if (file.exists()) {
                            ExecutorService executorService = this.A03;
                            if (executorService == null) {
                                throw AnonymousClass001.A0P("Upload executor was never set, call setUploadExecutorService first");
                            }
                            executorService.execute(new Runnable() { // from class: X.3Zm
                                public static final String __redex_internal_original_name = "BackgroundUploadServiceImpl$2";

                                /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public void run() {
                                    final int i;
                                    ExecutorService executorService2;
                                    Runnable runnable;
                                    final File file2 = file;
                                    if (file2.exists()) {
                                        final C1UI c1ui = this;
                                        String str = C1UI.__redex_internal_original_name;
                                        Set set2 = c1ui.A08;
                                        synchronized (set2) {
                                            set2.add(file2);
                                        }
                                        final C0Kt c0Kt2 = c0Kt;
                                        if (!z) {
                                            C4J0 c4j0 = c1ui.A07;
                                            if (c4j0.BcG() == C0RG.A01) {
                                                if (!file2.delete()) {
                                                    C18960nH.A0E("BackgroundUploadServiceImpl", AbstractC10760Rg.A0Z("Could not delete file ", file2.getPath()));
                                                }
                                                i = 4;
                                                c1ui.A09.execute(new Runnable() { // from class: X.3Zn
                                                    public static final String __redex_internal_original_name = "BackgroundUploadServiceImpl$4";

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        c0Kt2.Ccd(file2, i);
                                                    }
                                                });
                                            } else if (c4j0.BRF()) {
                                                C863740i c863740i = new C863740i();
                                                c863740i.A01 = RequestPriority.CAN_WAIT;
                                                try {
                                                    if (AnonymousClass001.A1U(c1ui.A04.A05(CallerContext.A06(C1UI.class), c1ui.A06, c863740i, file2))) {
                                                        executorService2 = c1ui.A09;
                                                        runnable = new Runnable() { // from class: X.3ZL
                                                            public static final String __redex_internal_original_name = "BackgroundUploadServiceImpl$3";

                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                c0Kt2.Cck(file2);
                                                            }
                                                        };
                                                    } else {
                                                        c1ui.A02.add(file2.getName());
                                                        C01Z.A01().A04(file2.getName(), "BackgroundUploadServiceImpl", "Upload failed for trace %s");
                                                        final int i2 = 1;
                                                        executorService2 = c1ui.A09;
                                                        runnable = new Runnable() { // from class: X.3Zn
                                                            public static final String __redex_internal_original_name = "BackgroundUploadServiceImpl$4";

                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                c0Kt2.Ccd(file2, i2);
                                                            }
                                                        };
                                                    }
                                                    executorService2.execute(runnable);
                                                } catch (Exception e) {
                                                    C01Z.A01().A02(file2.getName(), Boolean.valueOf(file2.exists()), e.getMessage() != null ? e.getMessage() : "", "BackgroundUploadServiceImpl", "Upload failed for trace %s (still exists? - %b) with error = %s");
                                                    c1ui.A02.add(file2.getName());
                                                    i = 5;
                                                }
                                            } else {
                                                final int i3 = 2;
                                                c1ui.A09.execute(new Runnable() { // from class: X.3Zn
                                                    public static final String __redex_internal_original_name = "BackgroundUploadServiceImpl$4";

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        c0Kt2.Ccd(file2, i3);
                                                    }
                                                });
                                                c1ui.A02.add(file2.getName());
                                            }
                                        }
                                        synchronized (set2) {
                                            set2.remove(file2);
                                        }
                                    }
                                }
                            });
                        } else {
                            continue;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p000X.InterfaceC24860yi
    public void DJm(C0Kt c0Kt, List list, List list2) {
        A00(c0Kt, list2, true);
        A00(c0Kt, list, false);
        ExecutorService executorService = this.A03;
        if (executorService == null) {
            throw AnonymousClass001.A0P("Upload executor was never set, call setUploadExecutorService first");
        }
        executorService.execute(new Runnable() { // from class: X.1Uw
            public static final String __redex_internal_original_name = "BackgroundUploadServiceImpl$1";

            public C1Uw() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1UI c1ui = this.A00;
                String str = C1UI.__redex_internal_original_name;
                ArrayList arrayList = c1ui.A02;
                if (arrayList.isEmpty()) {
                    return;
                }
                Set set = c1ui.A08;
                synchronized (set) {
                    if (set.isEmpty()) {
                        long jMin = C1UI.A0B;
                        Collections.sort(arrayList);
                        int iHashCode = arrayList.hashCode();
                        if (c1ui.A00 == iHashCode) {
                            jMin = Math.min(c1ui.A01 * 2, C1UI.A0A);
                        }
                        Context context = c1ui.A05.A00;
                        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                        if (jobScheduler == null) {
                            C01Z.A01().A05("JsUploadRetrySchedulerImpl", "Unable to schedule: JobScheduler is not supported.");
                        } else {
                            C01Z.A01().A03(jobScheduler.schedule(new JobInfo.Builder(R.id.jobscheduler_profilo_upload_retry, new ComponentName(context, (Class<?>) TraceUploadRetryJob.class)).setRequiredNetworkType(1).setMinimumLatency(jMin).build()) == 0 ? "failure" : "success", Long.valueOf(jMin), "JsUploadRetrySchedulerImpl", "Scheduled upload retry job with res = %s and min delay = %d ms");
                        }
                        c1ui.A01 = jMin;
                        c1ui.A00 = iHashCode;
                        arrayList.clear();
                    }
                }
            }
        });
    }
}

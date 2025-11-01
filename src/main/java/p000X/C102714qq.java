package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.util.Log;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* renamed from: X.4qq */
/* loaded from: classes4.dex */
public final class C102714qq implements InterfaceC164087lY {
    public static final String A05 = C101804pE.A00("SystemJobScheduler");
    public final JobScheduler A00;
    public final Context A01;
    public final C101944pS A02;
    public final WorkDatabase A03;
    public final C102734qs A04;

    public C102714qq(Context context, C101944pS workDatabase, WorkDatabase configuration) {
        JobScheduler jobSchedulerA00 = AbstractC102724qr.A00(context);
        C102734qs c102734qs = new C102734qs(context, workDatabase.A01);
        this.A01 = context;
        this.A00 = jobSchedulerA00;
        this.A04 = c102734qs;
        this.A03 = configuration;
        this.A02 = workDatabase;
    }

    public static ArrayList A00(JobScheduler context, Context jobScheduler) {
        List<JobInfo> allPendingJobs;
        C24750yX.A0G(context, 0);
        try {
            allPendingJobs = context.getAllPendingJobs();
            C24750yX.A0C(allPendingJobs);
        } catch (Throwable th) {
            String str = AbstractC102724qr.A00;
            C101804pE.A01();
            Log.e(str, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(jobScheduler, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static void A01(JobScheduler jobScheduler, int id) {
        try {
            jobScheduler.cancel(id);
        } catch (Throwable th) {
            C101804pE.A01();
            Log.e(A05, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", AnonymousClass001.A1Z(id)), th);
        }
    }

    public static void A02(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            AbstractC102724qr.A00(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList arrayListA00 = A00(jobScheduler, context);
        if (arrayListA00 == null || arrayListA00.isEmpty()) {
            return;
        }
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            A01(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private void A03(C101824pG workSpec, int jobId) {
        JobInfo jobInfoA00 = this.A04.A00(workSpec, jobId);
        C101804pE.A01();
        String str = A05;
        String str2 = workSpec.A0N;
        try {
            if (this.A00.schedule(jobInfoA00) == 0) {
                C101804pE.A01();
                Log.w(str, AbstractC10760Rg.A0Z("Unable to schedule work ID ", str2));
                if (workSpec.A0K && workSpec.A0G == C0RG.A00) {
                    workSpec.A0K = false;
                    C101804pE.A01();
                    A03(workSpec, jobId);
                }
            }
        } catch (IllegalStateException e) {
            String strA01 = AbstractC102724qr.A01(this.A01, this.A03);
            C101804pE.A01();
            Log.e(str, strA01);
            throw new IllegalStateException(strA01, e);
        } catch (Throwable th) {
            C101804pE.A01();
            Log.e(str, AnonymousClass001.A0Z(workSpec, "Unable to schedule ", AnonymousClass001.A0k()), th);
        }
    }

    @Override // p000X.InterfaceC164087lY
    public void ADu(String workSpecId) {
        Context context = this.A01;
        JobScheduler jobScheduler = this.A00;
        ArrayList arrayListA00 = A00(jobScheduler, context);
        if (arrayListA00 != null) {
            ArrayList arrayList = new ArrayList(2);
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                PersistableBundle extras = jobInfo.getExtras();
                if (extras != null) {
                    try {
                        if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                            extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0);
                            String string = extras.getString("EXTRA_WORK_SPEC_ID");
                            C24750yX.A0G(string, 1);
                            if (workSpecId.equals(string)) {
                                arrayList.add(Integer.valueOf(jobInfo.getId()));
                            }
                        }
                    } catch (NullPointerException unused) {
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                A01(jobScheduler, ((Number) it2.next()).intValue());
            }
            DBUtil__DBUtil_androidKt.A02(((C102914rH) this.A03.A0J()).A01, new L7X(workSpecId, 3), false, true);
        }
    }

    @Override // p000X.InterfaceC164087lY
    public boolean BRX() {
        return true;
    }

    @Override // p000X.InterfaceC164087lY
    public void Ctt(C101824pG... workSpecs) {
        int iIntValue;
        WorkDatabase workDatabase = this.A03;
        final C103654sz c103654sz = new C103654sz(workDatabase);
        for (C101824pG c101824pG : workSpecs) {
            workDatabase.A0A();
            try {
                InterfaceC102504qV interfaceC102504qVA0M = workDatabase.A0M();
                String str = c101824pG.A0N;
                C101824pG c101824pGBP0 = interfaceC102504qVA0M.BP0(str);
                if (c101824pGBP0 == null) {
                    C101804pE.A01();
                    Log.w(A05, AbstractC10760Rg.A0k("Skipping scheduling ", str, " because it's no longer in the DB"));
                } else if (c101824pGBP0.A0E != EnumC101844pI.ENQUEUED) {
                    C101804pE.A01();
                    Log.w(A05, AbstractC10760Rg.A0k("Skipping scheduling ", str, " because it is no longer enqueued"));
                } else {
                    C103674t1 c103674t1A00 = AbstractC103664t0.A00(c101824pG);
                    C103684t2 c103684t2BHX = workDatabase.A0J().BHX(c103674t1A00);
                    if (c103684t2BHX != null) {
                        iIntValue = c103684t2BHX.A01;
                    } else {
                        Object objA05 = c103654sz.A00.A05(new Callable() { // from class: X.4t3
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                int i = 0;
                                WorkDatabase workDatabase2 = c103654sz.A00;
                                int iA00 = C4t4.A00(workDatabase2, "next_job_scheduler_id");
                                if (0 <= iA00) {
                                    i = iA00;
                                } else {
                                    workDatabase2.A0I().BUI(new C103704t5("next_job_scheduler_id", 1L));
                                }
                                return Integer.valueOf(i);
                            }
                        });
                        C24750yX.A0C(objA05);
                        iIntValue = ((Number) objA05).intValue();
                        C103684t2 c103684t2 = new C103684t2(c103674t1A00.A01, c103674t1A00.A00, iIntValue);
                        C102914rH c102914rH = (C102914rH) workDatabase.A0J();
                        DBUtil__DBUtil_androidKt.A02(c102914rH.A01, new C44819L7a(c102914rH, c103684t2, 4), false, true);
                    }
                    A03(c101824pG, iIntValue);
                }
                workDatabase.A0B();
                C79B.A01(workDatabase);
            } catch (Throwable th) {
                C79B.A01(workDatabase);
                throw th;
            }
        }
    }
}

package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import android.util.Log;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC1519579c;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.C101914pP;
import p000X.C102044pc;
import p000X.C102684qn;
import p000X.C102754qv;
import p000X.C102774qx;
import p000X.C103674t1;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C5KP;
import p000X.C5KQ;
import p000X.C5KR;
import p000X.InterfaceC161337gx;
import p000X.InterfaceC161897hr;
import p000X.OSg;
import p000X.OZY;

/* loaded from: classes4.dex */
public class SystemJobService extends JobService implements OSg {
    public static final String A04 = C101804pE.A00("SystemJobService");
    public InterfaceC161897hr A00;
    public C101914pP A01;
    public final Map A03 = new HashMap();
    public final OZY A02 = new C102774qx();

    public static void A00(String methodName) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0k(C18M.A00(687), methodName, C18M.A00(625)));
        }
    }

    @Override // p000X.OSg
    public void C3u(C103674t1 id, boolean needsReschedule) {
        A00("onExecuted");
        C101804pE.A01();
        JobParameters jobParameters = (JobParameters) this.A03.remove(id);
        this.A02.Cnx(id);
        if (jobParameters != null) {
            jobFinished(jobParameters, needsReschedule);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 314533705);
        int iA04 = C0DX.A04(798936809);
        super.onCreate();
        try {
            C101914pP c101914pPA00 = C101914pP.A00(getApplicationContext());
            this.A01 = c101914pPA00;
            C102684qn c102684qn = c101914pPA00.A03;
            this.A00 = new C102754qv(c102684qn, c101914pPA00.A06);
            c102684qn.A01(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                IllegalStateException illegalStateException = new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
                C0DX.A0A(-1228448829, iA04);
                AbstractC07770Ce.A02(-1210785322, iA00);
                throw illegalStateException;
            }
            C101804pE.A01();
            Log.w(A04, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
        C0DX.A0A(1192924338, iA04);
        AbstractC07770Ce.A02(509370196, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-1556002774);
        super.onDestroy();
        C101914pP c101914pP = this.A01;
        if (c101914pP != null) {
            c101914pP.A03.A02(this);
        }
        C0DX.A0A(2143181020, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters params) {
        A00("onStartJob");
        if (this.A01 != null) {
            try {
                PersistableBundle extras = params.getExtras();
                if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    C103674t1 c103674t1 = new C103674t1(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
                    Map map = this.A03;
                    boolean zContainsKey = map.containsKey(c103674t1);
                    C101804pE.A01();
                    if (!zContainsKey) {
                        map.put(c103674t1, params);
                        C5KP c5kp = new C5KP();
                        if (params.getTriggeredContentUris() != null) {
                            c5kp.A02 = Arrays.asList(params.getTriggeredContentUris());
                        }
                        if (params.getTriggeredContentAuthorities() != null) {
                            c5kp.A01 = Arrays.asList(params.getTriggeredContentAuthorities());
                        }
                        c5kp.A00 = params.getNetwork();
                        InterfaceC161897hr interfaceC161897hr = this.A00;
                        C5KQ c5kqDFN = this.A02.DFN(c103674t1);
                        C102754qv c102754qv = (C102754qv) interfaceC161897hr;
                        C24750yX.A0G(c5kqDFN, 0);
                        InterfaceC161337gx interfaceC161337gx = c102754qv.A01;
                        ((C102044pc) interfaceC161337gx).A01.execute(new C5KR(c5kp, c5kqDFN, c102754qv));
                        return true;
                    }
                }
            } catch (NullPointerException unused) {
            }
            C101804pE.A01();
            Log.e(A04, "WorkSpec id not found!");
            return false;
        }
        C101804pE.A01();
        jobFinished(params, true);
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters params) {
        boolean zContains;
        A00("onStopJob");
        if (this.A01 == null) {
            C101804pE.A01();
            return true;
        }
        try {
            PersistableBundle extras = params.getExtras();
            if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                C103674t1 c103674t1 = new C103674t1(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
                C101804pE.A01();
                this.A03.remove(c103674t1);
                C5KQ c5kqCnx = this.A02.Cnx(c103674t1);
                if (c5kqCnx != null) {
                    this.A00.DDV(c5kqCnx, Build.VERSION.SDK_INT >= 31 ? AbstractC1519579c.A00(params) : -512);
                }
                C102684qn c102684qn = this.A01.A03;
                String str = c103674t1.A01;
                synchronized (c102684qn.A09) {
                    zContains = c102684qn.A07.contains(str);
                }
                return !zContains;
            }
        } catch (NullPointerException unused) {
        }
        C101804pE.A01();
        Log.e(A04, "WorkSpec id not found!");
        return false;
    }
}

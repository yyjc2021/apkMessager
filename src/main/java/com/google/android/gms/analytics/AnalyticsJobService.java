package com.google.android.gms.analytics;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.C0DX;
import p000X.C56675SRe;
import p000X.C56681SRk;
import p000X.C58400TDc;
import p000X.C59377TnH;
import p000X.RunnableC59577Tsk;
import p000X.RunnableC59679TvM;
import p000X.S2x;
import p000X.TMD;
import p000X.TRs;
import p000X.TVA;
import p000X.U8r;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class AnalyticsJobService extends JobService implements U8r {
    public TMD A00;

    private final TMD A00() {
        TMD tmd = this.A00;
        if (tmd != null) {
            return tmd;
        }
        TMD tmd2 = new TMD();
        tmd2.A00 = this;
        tmd2.A01 = new S2x();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tmd2;
        return tmd2;
    }

    @Override // p000X.U8r
    public final void DNd(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    @Override // android.app.Service
    public final void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 79434226);
        int iA04 = C0DX.A04(1600208358);
        super.onCreate();
        TVA.A0F(TMD.A00(A00()), "Local AnalyticsService is starting up", 2);
        C0DX.A0A(-1285130075, iA04);
        AbstractC07770Ce.A02(-1526480451, iA00);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        int iA04 = C0DX.A04(-1496486914);
        TVA.A0F(TMD.A00(A00()), "Local AnalyticsService is shutting down", 2);
        super.onDestroy();
        C0DX.A0A(-1074823759, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, -742697436);
        int iA04 = C0DX.A04(-238538585);
        int iA02 = A00().A02(intent, i2);
        C0DX.A0A(1147937697, iA04);
        AbstractC07770Ce.A03(-1922901297, iA01);
        return iA02;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        TMD tmdA00 = A00();
        C56681SRk c56681SRkA00 = TMD.A00(tmdA00);
        String string = jobParameters.getExtras().getString("action");
        c56681SRkA00.A0H("Local AnalyticsJobService called. action", string);
        if (!"com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(string)) {
            return true;
        }
        RunnableC59577Tsk runnableC59577Tsk = new RunnableC59577Tsk();
        runnableC59577Tsk.A02 = tmdA00;
        runnableC59577Tsk.A01 = c56681SRkA00;
        runnableC59577Tsk.A00 = jobParameters;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C56675SRe c56675SRe = TRs.A00(tmdA00.A00).A06;
        TRs.A01(c56675SRe);
        C59377TnH c59377TnH = new C59377TnH(tmdA00, runnableC59577Tsk);
        c56675SRe.A0N();
        C58400TDc c58400TDcA0A = TVA.A0A(c56675SRe);
        c58400TDcA0A.A02.submit(new RunnableC59679TvM(c56675SRe, c59377TnH));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}

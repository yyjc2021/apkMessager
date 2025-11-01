package com.facebook.analytics2.logger.legacy.uploader;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.RemoteException;
import com.facebook.analytics2.logger.legacy.uploader.LollipopUploadService;
import com.facebook.common.build.BuildConstants;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass405;
import p000X.C0DX;
import p000X.C0OO;
import p000X.C157057Xu;
import p000X.C18960nH;
import p000X.C80383oE;
import p000X.InterfaceC93254Yl;
import p000X.MLR;

/* loaded from: classes3.dex */
public class LollipopUploadService extends JobService {
    public C80383oE A00;

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1518969629);
        int iA04 = C0DX.A04(1318666777);
        this.A00 = C80383oE.A00(this);
        C0DX.A0A(1169257248, iA04);
        AbstractC07770Ce.A02(-774739361, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-2137746405);
        this.A00 = null;
        super.onDestroy();
        C0DX.A0A(1150396897, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws MLR, RemoteException {
        int iA01 = AbstractC07770Ce.A01(this, -2051245152);
        int iA04 = C0DX.A04(948061333);
        try {
            C80383oE c80383oE = this.A00;
            C0OO.A00(c80383oE);
            int iA03 = c80383oE.A03(intent, new C157057Xu(this, i2), 0);
            C0DX.A0A(25277150, iA04);
            AbstractC07770Ce.A03(-851936540, iA01);
            return iA03;
        } catch (RuntimeException e) {
            C18960nH.A0I("PostLolliopUploadService", "Invalid service intent: %s", e);
            C0DX.A0A(-468707303, iA04);
            AbstractC07770Ce.A03(-1833833334, iA01);
            return 2;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        PersistableBundle extras = jobParameters.getExtras();
        boolean z = false;
        if (extras == null) {
            C18960nH.A0E("PostLolliopUploadService", AbstractC44809L6o.A00(88));
        } else {
            try {
                if (BuildConstants.A01() == extras.getInt("__VERSION_CODE", 0)) {
                    z = true;
                }
            } catch (Exception e) {
                C18960nH.A0Q("PostLolliopUploadService", e, AbstractC44809L6o.A00(216));
            }
        }
        boolean z2 = false;
        if (!z) {
            jobParameters.getJobId();
            return false;
        }
        try {
            C80383oE c80383oEA00 = this.A00;
            if (c80383oEA00 == null) {
                c80383oEA00 = C80383oE.A00(this);
                this.A00 = c80383oEA00;
            }
            int jobId = jobParameters.getJobId();
            c80383oEA00.A05(new AnonymousClass405(new Bundle(jobParameters.getExtras())), new InterfaceC93254Yl(jobParameters, this) { // from class: X.407
                public final JobParameters A00;
                public final /* synthetic */ LollipopUploadService A01;

                {
                    this.A01 = this;
                    this.A00 = jobParameters;
                }

                @Override // p000X.InterfaceC93254Yl
                public void Ceb(boolean z3) {
                    JobParameters jobParameters2 = this.A00;
                    jobParameters2.getJobId();
                    this.A01.jobFinished(jobParameters2, z3);
                }
            }, jobParameters.getExtras().getString("action"), jobId, 0);
            z2 = true;
            return true;
        } catch (MLR e2) {
            C18960nH.A0I("PostLolliopUploadService", AbstractC44809L6o.A00(251), e2);
            return z2;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        C80383oE c80383oE = this.A00;
        if (c80383oE == null) {
            return true;
        }
        c80383oE.A04(jobParameters.getJobId());
        return true;
    }
}

package com.facebook.analytics2.logger.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.RemoteException;
import com.facebook.analytics2.logger.legacy.uploader.LollipopUpload;
import com.facebook.common.build.BuildConstants;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass405;
import p000X.C0DX;
import p000X.C0OO;
import p000X.C157057Xu;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C48990Neb;
import p000X.C80383oE;
import p000X.MLR;
import p000X.ORI;

/* loaded from: classes9.dex */
public final class LollipopUploadSafeService extends JobService implements ORI {
    public LollipopUpload A00;

    @Override // android.app.Service
    public void onCreate() throws IllegalAccessException, InstantiationException {
        int iA00 = AbstractC07770Ce.A00(this, -1174714972);
        int iA04 = C0DX.A04(-1140422133);
        try {
            Object objNewInstance = Class.forName("com.facebook.analytics2.logger.legacy.uploader.LollipopUpload").newInstance();
            C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.analytics2.logger.service.ILollipopUpload");
            LollipopUpload lollipopUpload = (LollipopUpload) objNewInstance;
            this.A00 = lollipopUpload;
            C24750yX.A0F(lollipopUpload);
            lollipopUpload.A00 = C80383oE.A00(this);
        } catch (Exception e) {
            C18960nH.A0M("LollipopUploadSafeService", "LollipopUpload failed to be created, className %s", e, "com.facebook.analytics2.logger.legacy.uploader.LollipopUpload");
        }
        C0DX.A0A(-2064716903, iA04);
        AbstractC07770Ce.A02(1878151090, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(2115989313);
        super.onDestroy();
        LollipopUpload lollipopUpload = this.A00;
        if (lollipopUpload != null) {
            lollipopUpload.A00 = null;
        }
        this.A00 = null;
        C0DX.A0A(-1362703904, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws MLR, RemoteException {
        int iA01 = AbstractC07770Ce.A01(this, -1465034373);
        int iA04 = C0DX.A04(-2147350927);
        LollipopUpload lollipopUpload = this.A00;
        if (lollipopUpload == null) {
            C0DX.A0A(-742844753, iA04);
            AbstractC07770Ce.A03(133377669, iA01);
            return 1;
        }
        C80383oE c80383oE = lollipopUpload.A00;
        C0OO.A00(c80383oE);
        int iA03 = c80383oE.A03(intent, new C157057Xu(this, i2), 0);
        C0DX.A0A(-193123129, iA04);
        AbstractC07770Ce.A03(861333969, iA01);
        return iA03;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        boolean z = false;
        C24750yX.A0G(jobParameters, 0);
        LollipopUpload lollipopUpload = this.A00;
        if (lollipopUpload != null) {
            PersistableBundle extras = jobParameters.getExtras();
            String strA00 = AbstractC76793hO.A00(332);
            if (extras == null) {
                C18960nH.A0E(strA00, "Job with no build ID, cancelling job");
            } else {
                try {
                    if (BuildConstants.A01() == extras.getInt("__VERSION_CODE", 0)) {
                        try {
                            C80383oE c80383oE = lollipopUpload.A00;
                            C0OO.A00(c80383oE);
                            int jobId = jobParameters.getJobId();
                            c80383oE.A05(new AnonymousClass405(new Bundle(jobParameters.getExtras())), new C48990Neb(jobParameters, lollipopUpload, this), jobParameters.getExtras().getString("action"), jobId, 0);
                            z = true;
                            return true;
                        } catch (MLR e) {
                            C18960nH.A0I(strA00, "Misunderstood job service extras: %s", e);
                            return z;
                        }
                    }
                } catch (Exception e2) {
                    C18960nH.A0Q(strA00, e2, "Corrupt bundle, cancelling job");
                }
            }
            jobParameters.getJobId();
        }
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        C80383oE c80383oE;
        C24750yX.A0G(jobParameters, 0);
        LollipopUpload lollipopUpload = this.A00;
        if (lollipopUpload == null || (c80383oE = lollipopUpload.A00) == null) {
            return true;
        }
        c80383oE.A04(jobParameters.getJobId());
        return true;
    }
}

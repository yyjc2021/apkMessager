package com.facebook.analytics2.logger.legacy.uploader;

import android.app.job.JobParameters;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.facebook.common.build.BuildConstants;
import p000X.AbstractJobServiceC12560aI;
import p000X.AnonymousClass405;
import p000X.C0OO;
import p000X.C0XN;
import p000X.C157057Xu;
import p000X.C18960nH;
import p000X.C48989Nea;
import p000X.C80383oE;
import p000X.MLR;

/* loaded from: classes9.dex */
public class LollipopUploadServiceDelegate extends C0XN {
    public C80383oE A00;

    public LollipopUploadServiceDelegate(AbstractJobServiceC12560aI abstractJobServiceC12560aI) {
        super(abstractJobServiceC12560aI);
    }

    @Override // p000X.C0XN
    public int A00(Intent intent, int i) {
        C80383oE c80383oE = this.A00;
        C0OO.A00(c80383oE);
        return c80383oE.A03(intent, new C157057Xu(this.A02, i), 0);
    }

    @Override // p000X.C0XN
    public void A01() {
        super.A01();
        this.A00 = null;
    }

    @Override // p000X.C0XN
    public void A02() {
        this.A00 = C80383oE.A00(this.A02);
    }

    @Override // p000X.C0XN
    public void A03(JobParameters jobParameters) {
        C80383oE c80383oE = this.A00;
        if (c80383oE != null) {
            c80383oE.A04(jobParameters.getJobId());
        }
    }

    @Override // p000X.C0XN
    public boolean A04(JobParameters jobParameters) {
        PersistableBundle extras = jobParameters.getExtras();
        boolean z = false;
        if (extras == null) {
            C18960nH.A0E("LollipopUploadServiceDel", "Job with no build ID, cancelling job");
        } else {
            try {
                if (BuildConstants.A01() == extras.getInt("__VERSION_CODE", 0)) {
                    z = true;
                }
            } catch (Exception e) {
                C18960nH.A0Q("LollipopUploadServiceDel", e, "Corrupt bundle, cancelling job");
            }
        }
        boolean z2 = false;
        if (!z) {
            jobParameters.getJobId();
            return false;
        }
        try {
            C80383oE c80383oE = this.A00;
            C0OO.A00(c80383oE);
            int jobId = jobParameters.getJobId();
            c80383oE.A05(new AnonymousClass405(new Bundle(jobParameters.getExtras())), new C48989Nea(jobParameters, this), jobParameters.getExtras().getString("action"), jobId, 0);
            z2 = true;
            return true;
        } catch (MLR e2) {
            C18960nH.A0I("LollipopUploadServiceDel", "Misunderstood job service extras: %s", e2);
            return z2;
        }
    }
}

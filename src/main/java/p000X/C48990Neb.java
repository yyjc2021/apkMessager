package p000X;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.facebook.analytics2.logger.legacy.uploader.LollipopUpload;

/* renamed from: X.Neb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48990Neb implements InterfaceC93254Yl {
    public final JobParameters A00;
    public final ORI A01;
    public final /* synthetic */ LollipopUpload A02;

    public C48990Neb(JobParameters jobParameters, LollipopUpload lollipopUpload, ORI ori) {
        this.A02 = lollipopUpload;
        this.A00 = jobParameters;
        this.A01 = ori;
    }

    @Override // p000X.InterfaceC93254Yl
    public void Ceb(boolean z) {
        JobParameters jobParameters = this.A00;
        jobParameters.getJobId();
        ((JobService) this.A01).jobFinished(jobParameters, z);
    }
}

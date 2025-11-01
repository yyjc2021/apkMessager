package p000X;

import android.app.job.JobParameters;
import com.facebook.analytics2.logger.legacy.uploader.LollipopUploadServiceDelegate;

/* renamed from: X.Nea */
/* loaded from: classes9.dex */
public final class C48989Nea implements InterfaceC93254Yl {
    public final JobParameters A00;
    public final /* synthetic */ LollipopUploadServiceDelegate A01;

    public C48989Nea(JobParameters jobParameters, LollipopUploadServiceDelegate lollipopUploadServiceDelegate) {
        this.A01 = lollipopUploadServiceDelegate;
        this.A00 = jobParameters;
    }

    @Override // p000X.InterfaceC93254Yl
    public void Ceb(boolean z) {
        JobParameters jobParameters = this.A00;
        jobParameters.getJobId();
        this.A01.A02.jobFinished(jobParameters, z);
    }
}

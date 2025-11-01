package p000X;

import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;

/* renamed from: X.GlV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35155GlV implements HP3 {
    public final /* synthetic */ C34445GSt A00;
    public final /* synthetic */ FLF A01;

    public C35155GlV(C34445GSt c34445GSt, FLF flf) {
        this.A00 = c34445GSt;
        this.A01 = flf;
    }

    @Override // p000X.HP3
    public void CXp(FeedbackSubmissionResult feedbackSubmissionResult) {
        this.A00.A0D.A03("report_completed");
    }

    @Override // p000X.HP3
    public void onFailure(Throwable th) {
        C34445GSt.A04(this.A00, this.A01, th);
    }
}

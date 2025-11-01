package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;

/* renamed from: X.GlX */
/* loaded from: classes7.dex */
public final class C35157GlX implements HP3 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GQK A01;
    public final /* synthetic */ FLV A02;
    public final /* synthetic */ String A03;

    public C35157GlX(FbUserSession fbUserSession, GQK gqk, FLV flv, String str) {
        this.A01 = gqk;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A02 = flv;
    }

    @Override // p000X.HP3
    public void CXp(FeedbackSubmissionResult feedbackSubmissionResult) {
        GQK gqk = this.A01;
        gqk.A06.A03("report_completed");
        GQK.A02(gqk, feedbackSubmissionResult);
    }

    @Override // p000X.HP3
    public void onFailure(Throwable th) {
        GQK.A01(this.A01, this.A02, this.A03, th);
    }
}

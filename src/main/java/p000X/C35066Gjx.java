package p000X;

import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.Gjx */
/* loaded from: classes7.dex */
public final class C35066Gjx implements U9U {
    public final /* synthetic */ C32827Fcu A00;
    public final /* synthetic */ FeedbackReportFragment A01;
    public final /* synthetic */ User A02;

    public C35066Gjx(C32827Fcu c32827Fcu, FeedbackReportFragment feedbackReportFragment, User user) {
        this.A01 = feedbackReportFragment;
        this.A00 = c32827Fcu;
        this.A02 = user;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
    }

    @Override // p000X.U9U
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        this.A01.A1c(user);
        C32827Fcu c32827Fcu = this.A00;
        C34447GSv c34447GSv = c32827Fcu.A0C;
        ThreadKey threadKey = c32827Fcu.A0A;
        String strA1H = ECF.A1H(this.A02);
        FNA fna = FNA.A0C;
        ThreadSummary threadSummary = c32827Fcu.A0B;
        c34447GSv.A0C(GR6.A01(threadSummary), threadKey, fna, c32827Fcu.A0F.A01(c32827Fcu.A01, threadKey), threadSummary != null ? threadSummary.A1Y : null, strA1H);
    }
}

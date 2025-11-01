package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gw5 implements S2B {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GSA A01;
    public final /* synthetic */ FeedbackPage A02;
    public final /* synthetic */ boolean A03;

    public Gw5(FbUserSession fbUserSession, GSA gsa, FeedbackPage feedbackPage, boolean z) {
        this.A03 = z;
        this.A01 = gsa;
        this.A00 = fbUserSession;
        this.A02 = feedbackPage;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        GSA gsa;
        if (this.A03 || (gsa = this.A01) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A02.A00;
        C24750yX.A0C(immutableList);
        GSA.A01(fbUserSession, gsa, immutableList, false);
    }
}

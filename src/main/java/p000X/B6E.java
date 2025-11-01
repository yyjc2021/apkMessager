package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;

/* loaded from: classes6.dex */
public final class B6E extends MYP {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ AiBotFeedbackParams A02;
    public final /* synthetic */ boolean A03;

    public B6E(Context context, ThreadKey threadKey, AiBotFeedbackParams aiBotFeedbackParams, boolean z) {
        this.A00 = context;
        this.A02 = aiBotFeedbackParams;
        this.A01 = threadKey;
        this.A03 = z;
    }

    @Override // p000X.MYP
    public void A00() {
        AbstractC26578Cg3.A00(this.A00, this.A01, this.A02.A02, this.A03);
    }

    @Override // p000X.MYP
    public void A01(Throwable th) {
    }
}

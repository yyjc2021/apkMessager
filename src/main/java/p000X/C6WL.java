package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6WL */
/* loaded from: classes4.dex */
public final class C6WL extends AbstractC1518678r {
    public Context A00;
    public InterfaceC76673fl A01;
    public ThreadSummary A02;

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025197;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "BUYER_INITIATED_PAYMENT";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        if (this.A02 != null) {
            C180178dc c180178dc = (C180178dc) C28231Dh.A01(this.A00, 66622);
            ThreadSummary threadSummary = this.A02;
            c180178dc.A00(context, threadSummary.A0i, threadSummary);
        }
    }
}

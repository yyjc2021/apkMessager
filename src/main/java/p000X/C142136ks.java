package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6ks */
/* loaded from: classes4.dex */
public final class C142136ks {
    public final FbUserSession A00;
    public final C2NJ A01;

    public C142136ks(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A01 = (C2NJ) C1C7.A04(fbUserSession, 16774);
    }

    @NeverInline
    public boolean A00(ThreadSummary threadSummary) {
        ThreadSummary threadSummaryA05 = ((C36611i3) C1C7.A04(this.A00, 16671)).A05(threadSummary.A0i);
        if (threadSummaryA05 != null) {
            threadSummary = threadSummaryA05;
        }
        return C2P5.A0H(threadSummary);
    }
}

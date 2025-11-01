package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Fdh */
/* loaded from: classes7.dex */
public final class C32869Fdh {
    public C1Ae A00;
    public C273418w A01;

    public final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 2);
        return threadKey != null && ((C183858kx) C273418w.A0D(this.A01)).A00(fbUserSession, threadKey, threadSummary);
    }
}

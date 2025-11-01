package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F61 extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C101054ni A02;
    public GSS A03;
    public C34589Gc0 A04;
    public GQV A05;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "approval_queue_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A01, threadSummaryA0o);
            C34589Gc0.A00(threadSummaryA0o.A0i, this.A04);
        }
    }
}

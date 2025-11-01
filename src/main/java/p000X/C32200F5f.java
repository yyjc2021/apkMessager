package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.F5f */
/* loaded from: classes7.dex */
public final class C32200F5f extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "new_friend_bump_thread_summary");
        if (threadSummaryA0o != null) {
            F6Z.A0G(threadSummaryA0o, this.A00);
        }
    }
}

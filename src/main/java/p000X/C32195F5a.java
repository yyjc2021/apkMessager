package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.F5a */
/* loaded from: classes7.dex */
public final class C32195F5a extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "threadSummary");
        if (threadSummaryA0o != null) {
            F6Z.A0G(threadSummaryA0o, this.A00);
        }
    }
}

package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6A extends F6Z {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C101054ni A03;
    public C100654n3 A04;
    public C34589Gc0 A05;
    public GQV A06;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "approval_mode_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A00, threadSummaryA0o);
            C34589Gc0.A00(threadSummaryA0o.A0i, this.A05);
        }
    }
}

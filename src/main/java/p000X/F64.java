package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F64 extends F6Z {
    public InterfaceC17960lN A00;
    public C0M4 A01;
    public C101054ni A02;
    public C100654n3 A03;
    public C34589Gc0 A04;
    public GQV A05;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "joinable_mode_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A01, threadSummaryA0o);
            C34589Gc0.A00(threadSummaryA0o.A0i, this.A04);
        }
    }
}

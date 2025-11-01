package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F5E extends AbstractC35722Gzq {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "extra_updated_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A00, threadSummaryA0o);
            AbstractC35722Gzq.A0V(this.A03, threadSummaryA0o);
        }
    }
}

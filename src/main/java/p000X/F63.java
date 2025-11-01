package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F63 extends F6Z {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C101144ns A05;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "group_description_thread_summary");
        if (threadSummaryA0o != null) {
            this.A05.A03.A0c(threadSummaryA0o);
            AbstractC35722Gzq.A0V(this.A03, threadSummaryA0o);
        }
    }
}

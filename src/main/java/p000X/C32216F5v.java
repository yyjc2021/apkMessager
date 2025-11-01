package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.F5v */
/* loaded from: classes7.dex */
public final class C32216F5v extends F6Z {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C101144ns A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "muted_mentions_thread_summary");
        if (threadSummaryA0o != null) {
            this.A04.A03.A0c(threadSummaryA0o);
            AbstractC35722Gzq.A0V(this.A01, threadSummaryA0o);
        }
    }
}

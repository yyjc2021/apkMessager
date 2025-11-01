package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.F5o */
/* loaded from: classes7.dex */
public final class C32209F5o extends F6Z {
    public C0M4 A00;
    public C101054ni A01;
    public C100654n3 A02;
    public C34589Gc0 A03;
    public GQV A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "removed_admin_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A00, threadSummaryA0o);
            C34589Gc0.A00(threadSummaryA0o.A0i, this.A03);
        }
    }
}

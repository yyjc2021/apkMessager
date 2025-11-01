package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.F5q */
/* loaded from: classes7.dex */
public final class C32211F5q extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public GQV A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "threadSummary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A01, threadSummaryA0o);
            AbstractC35722Gzq.A0V(this.A03, threadSummaryA0o);
        }
    }
}

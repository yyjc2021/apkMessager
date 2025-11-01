package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6G extends F6Z {
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C0M4 A02;
    public C83353tw A03;
    public C100654n3 A04;
    public C34682Gda A05;
    public C34589Gc0 A06;
    public C34444GSs A07;
    public GQV A08;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            C0M4 c0m4 = this.A02;
            ECF.A0g(c0m4).A0B(newMessageResultA0a, c34199GCc.A00);
            ThreadSummary threadSummary = newMessageResultA0a.A03;
            if (threadSummary != null) {
                ECK.A1T(c0m4, threadSummary);
            }
            ThreadKey threadKey = newMessageResultA0a.A01.A0V;
            if (threadKey != null) {
                C34589Gc0.A00(threadKey, this.A06);
            }
        }
    }
}

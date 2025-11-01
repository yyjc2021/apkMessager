package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6M extends F6Z {
    public Context A00;
    public FbUserSession A01;
    public C49Y A02;
    public InterfaceC17960lN A03;
    public C02P A04;
    public C0M4 A05;
    public C0M4 A06;
    public C101144ns A07;
    public C101054ni A08;
    public C100654n3 A09;
    public C34589Gc0 A0A;
    public GQV A0B;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, AbstractC76793hO.A00(89));
        if (threadSummaryA0o != null) {
            this.A07.A03.A0c(threadSummaryA0o);
            C34589Gc0.A00(threadSummaryA0o.A0i, this.A0A);
        }
    }
}

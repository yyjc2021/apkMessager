package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6J extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public GQd A08;
    public C34444GSs A09;
    public GQV A0A;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        C34682Gda c34682GdaA0N = ECJ.A0N(this.A07);
        C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
        c34682GdaA0N.A08(newMessageResultA0a, (H5C) C32394FEw.A00(c32394FEw, 2), c34199GCc.A00);
        if (AbstractC35722Gzq.A0X(this.A02)) {
            ECF.A0e(this.A05).A0I(null, ECF.A0o(bundle, "threadSummary"), c32394FEw.setField_);
        }
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "isAllUnreadMessageMissedCallXmaThreadSummary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A01, threadSummaryA0o);
        }
    }
}

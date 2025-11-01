package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6B extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "ads_conversion_update_thread_summary");
        H5B h5b = (H5B) C32393FEv.A00((C32393FEv) c34199GCc.A02, 73);
        if (threadSummaryA0o == null || h5b.isEligible == null) {
            return;
        }
        ECK.A1T(this.A01, threadSummaryA0o);
        AbstractC35722Gzq.A0V(this.A05, threadSummaryA0o);
        C1OF.A02(AnonymousClass001.A08("quickbanner_broadcast"), ECF.A0e(this.A06));
    }
}

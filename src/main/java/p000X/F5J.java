package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* loaded from: classes7.dex */
public final class F5J extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C34370GKg A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C101054ni A08;
    public C82823sl A09;
    public C34589Gc0 A0A;
    public FTG A0B;
    public GQV A0C;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "threadSummary");
        if (threadSummaryA0o != null) {
            long jLongValue = ((C35810H3a) C32394FEw.A00((C32394FEw) c34199GCc.A02, 25)).deliveredWatermarkTimestampMs.longValue();
            ECF.A0g(this.A04).A03.A0d(threadSummaryA0o);
            FbTraceNode fbTraceNode = (FbTraceNode) bundle.getParcelable("fbTraceNode");
            Map map = this.A0A.A04;
            ThreadKey threadKey = threadSummaryA0o.A0i;
            map.put(threadKey, C1OF.A00(fbTraceNode, EnumC114065Wr.DELIVERY_RECEIPT, threadKey, jLongValue, threadSummaryA0o.A0L));
        }
    }
}

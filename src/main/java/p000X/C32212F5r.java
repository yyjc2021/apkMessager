package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.F5r */
/* loaded from: classes7.dex */
public final class C32212F5r extends F6Z {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C101144ns A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35783H1z c35783H1z = (C35783H1z) C32393FEv.A00((C32393FEv) c34199GCc.A02, 17);
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "montage_participants_update_thread_summary");
        if (threadSummaryA0o != null) {
            C101144ns c101144ns = this.A04;
            c101144ns.A03.A0c(threadSummaryA0o);
            if (C0DB.A00(c35783H1z.participantsAdded)) {
                c101144ns.A0D(GG5.A01(c35783H1z.participantsAdded));
            }
            AbstractC35722Gzq.A0V(this.A02, threadSummaryA0o);
        }
    }
}

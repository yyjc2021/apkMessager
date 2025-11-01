package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;

/* loaded from: classes7.dex */
public final class F5S extends AbstractC35722Gzq {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;

    public static boolean A00(ThreadKey threadKey, F5S f5s) {
        ThreadCriteria threadCriteriaA00 = ThreadCriteria.A02.A00(threadKey);
        if (((GQd) f5s.A00.get()).A04(threadCriteriaA00) == null) {
            C101054ni c101054niA0G = ECJ.A0G(f5s.A01);
            if (threadCriteriaA00.A00() == null) {
                throw AnonymousClass001.A0L("No threadkey specified.");
            }
            if (c101054niA0G.A0G(threadCriteriaA00.A00(), 0).A05 == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
    }
}

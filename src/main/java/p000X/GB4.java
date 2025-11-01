package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class GB4 {
    public final C273418w A04 = C273518x.A00(131142);
    public final C273418w A03 = ECG.A0N();
    public final C273418w A01 = C273518x.A00(68618);
    public final C273418w A02 = C273518x.A00(67605);
    public final C273418w A00 = C273318u.A00(67868);
    public final C273418w A05 = ECG.A0J();

    public final boolean A00(ThreadSummary threadSummary) {
        GroupThreadData groupThreadDataAqk;
        ThreadKey threadKey = threadSummary.A0i;
        if ((!threadKey.A1L() && !threadKey.A1P() && !ThreadKey.A0a(threadKey) && !threadKey.A11()) || C2P5.A0F(threadSummary) || ((C4IH) C273418w.A0D(this.A02)).A03(C5T5.A02(threadSummary))) {
            return false;
        }
        if (C273418w.A0K(this.A04) && (groupThreadDataAqk = threadSummary.Aqk()) != null && groupThreadDataAqk.A08 != null) {
            return ECI.A1a(this.A03, threadSummary);
        }
        if (C2TH.A04(threadSummary)) {
            C273418w.A0G(this.A00);
            boolean zA00 = C52952Xu.A00(threadSummary);
            if (!ECI.A1a(this.A03, threadSummary) || zA00) {
                return false;
            }
        }
        return true;
    }
}

package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class GCC {
    public final C273418w A00 = C273518x.A00(100097);
    public final C273418w A01 = AbstractC165607oQ.A0N();

    public final void A00(Context context, ThreadKey threadKey, boolean z) {
        C28061Ce c28061CeA03;
        C24750yX.A0G(context, 1);
        if (A01(threadKey)) {
            C0M4 c0m4 = this.A00.A00;
            boolean zA07 = ((C41201r9) c0m4.get()).A07(threadKey);
            C41201r9 c41201r9 = (C41201r9) c0m4.get();
            boolean z2 = !zA07;
            if (C41201r9.A04() && (c28061CeA03 = C41201r9.A03(threadKey, c41201r9)) != null) {
                C18P.A14(c41201r9.A00.A00, c28061CeA03, z2);
            }
            int i = zA07 ? 2132030586 : 2132030588;
            String str = threadKey.A1W() ? "Self" : ThreadKey.A0q(threadKey) ? "One-to-one" : threadKey.A06 == C2M9.A0S ? "Discoverable Social Channel" : threadKey.A1J() ? "Discoverable Broadcast Channel" : threadKey.A1V() ? "Pending Group" : threadKey.A1U() ? "Optimistic" : threadKey.A1M() ? "Group" : threadKey.A17() ? "CC Channel" : "Unknown";
            C152387Av c152387Av = new C152387Av();
            c152387Av.A01 = i;
            c152387Av.A04 = new Object[]{str};
            ((C133746Pz) C28231Dh.A01(context, 49494)).A01(c152387Av);
            if (z) {
                ((C1289265n) C28231Dh.A01(context, 68269)).A06(threadKey, "internal only platypus toggle");
            }
        }
    }

    @NeverInline
    public final boolean A01(ThreadKey threadKey) {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        if (!threadKey.A1S()) {
            return false;
        }
        c0m4A0I.get();
        return C41201r9.A04();
    }
}

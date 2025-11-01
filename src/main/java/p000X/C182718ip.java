package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.8ip */
/* loaded from: classes5.dex */
public final class C182718ip {
    public final C180958fI A00 = (C180958fI) AbstractC272018e.A05(101073);

    public final EnumC198489Zf A00(ThreadSummary threadSummary, User user) {
        if (user != null && !user.A0D()) {
            C2LD c2ld = user.A0g;
            if (c2ld == C2LD.A0K) {
                return EnumC198489Zf.A06;
            }
            if (c2ld == C2LD.A09) {
                return EnumC198489Zf.A08;
            }
        }
        if (this.A00.A03()) {
            if (user == null || user.A0D()) {
                return null;
            }
            if (threadSummary == null ? user.A0r.A00(0) : user.A0r.A00(1)) {
                return null;
            }
        } else {
            if (threadSummary == null) {
                return null;
            }
            C2MO c2moAdv = threadSummary.Adv();
            if (c2moAdv != C2MO.A0A) {
                if (c2moAdv == C2MO.A02) {
                    return EnumC198489Zf.A0K;
                }
                return null;
            }
        }
        return EnumC198489Zf.A05;
    }
}

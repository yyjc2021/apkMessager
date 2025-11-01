package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.8VD */
/* loaded from: classes5.dex */
public final class C8VD {
    public final C273418w A00 = C273318u.A00(67775);
    public final C273418w A01 = C273518x.A00(67425);

    public static final boolean A00(C8VD c8vd, ThreadSummary threadSummary, User user) {
        if (((C54182bI) c8vd.A01.A00.get()).A00(threadSummary.A0i)) {
            C1CR c1cr = user.A0X;
            if (c1cr != C1CR.A03 && c1cr != C1CR.A08) {
                return false;
            }
        } else if (user.A2E || user.A0E()) {
            return false;
        }
        return !((C182648ig) c8vd.A00.A00.get()).A00(threadSummary, user);
    }
}

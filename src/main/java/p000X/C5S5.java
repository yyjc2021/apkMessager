package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.5S5 */
/* loaded from: classes4.dex */
public final class C5S5 {
    public static final C5S5 A00 = new C5S5();

    public static final boolean A00(User user) {
        Capabilities capabilities;
        if (user == null || (capabilities = user.A0r) == null) {
            return false;
        }
        return capabilities.A00(66);
    }

    public final boolean A01(ThreadSummary threadSummary, User user) {
        C24750yX.A0G(threadSummary, 0);
        return A00(user) && ((C34152G9p) C271918d.A00(98352).get()).A00(threadSummary, user);
    }
}

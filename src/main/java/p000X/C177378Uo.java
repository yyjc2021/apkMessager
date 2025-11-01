package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8Uo */
/* loaded from: classes5.dex */
public final class C177378Uo {
    public final C273418w A00 = C273518x.A00(68618);

    public final boolean A00(ThreadKey threadKey, ThreadSummary threadSummary, User user, boolean z) {
        ImmutableList immutableList;
        Capabilities capabilities;
        if (ThreadKey.A0k(threadKey) || threadKey.A1L() || threadKey.A1P() || ThreadKey.A0a(threadKey)) {
            return true;
        }
        if (ThreadKey.A0b(threadKey) && (((capabilities = threadSummary.A13) != null && !capabilities.A00(223)) || !z)) {
            C271918d c271918d = new C271918d(100163);
            if (!z || !((C113355Tl) c271918d.get()).A0A(threadSummary) || !C18N.A1X(C273418w.A08(this.A00), 36318990788475744L)) {
                return true;
            }
        }
        return (!ThreadKey.A0q(threadKey) || user == null || (user.A0D() && (immutableList = user.A0t) != null && immutableList.contains(FL3.COMMERCE_NUX_ENABLED))) ? false : true;
    }
}

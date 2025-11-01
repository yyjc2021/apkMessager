package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class Ff2 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final boolean A00(ThreadSummary threadSummary) {
        FbUserSession fbUserSession = this.A00;
        if (threadSummary == null || ((AnonymousClass402) C273418w.A0D(this.A04)).A01(threadSummary).contains(EnumC84593wU.A0O) || C2P5.A0G(threadSummary)) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        if (!((ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey) || ThreadKey.A0a(threadKey) || ThreadKey.A0b(threadKey)) ? C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00) : ThreadKey.A0q(threadKey))) {
            return false;
        }
        if (C2P5.A0A(threadSummary)) {
            if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36310460974367096L)) {
                return false;
            }
        }
        return !((C4IH) C273418w.A0D(this.A02)).A03(C5T5.A02(threadSummary));
    }
}

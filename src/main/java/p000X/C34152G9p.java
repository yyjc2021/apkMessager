package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.G9p */
/* loaded from: classes7.dex */
public final class C34152G9p {
    public final C273418w A01 = C273318u.A00(101073);
    public final C273418w A00 = AbstractC93734aB.A0c();

    public boolean A00(ThreadSummary threadSummary, User user) {
        ThreadKey threadKeyA0O;
        EnumC28011By enumC28011By;
        ImmutableList immutableList;
        return C273418w.A0D(this.A00) == C02P.A0Q && ((threadKeyA0O = ECI.A0O(threadSummary)) == null || !(threadKeyA0O.A1L() || threadKeyA0O.A1P())) && ((threadSummary == null || (((enumC28011By = threadSummary.A0c) == null || enumC28011By != EnumC28011By.A0E) && !C2P5.A0G(threadSummary) && ((immutableList = threadSummary.A1B) == null || immutableList.size() != 1))) && user != null && !user.A0D() && user.A0A() && user.A02() == C2MA.NOT_BLOCKED && ((threadKeyA0O == null || threadKeyA0O.A12() || ((ThreadKey.A0k(threadKeyA0O) || ThreadKey.A0q(threadKeyA0O)) && !threadKeyA0O.A1X())) && ((C180958fI) C273418w.A0D(this.A01)).A02()));
    }
}

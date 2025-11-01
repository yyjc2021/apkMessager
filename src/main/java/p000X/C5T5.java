package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.5T5 */
/* loaded from: classes4.dex */
public abstract class C5T5 {
    public static final UserKey A00(ThreadSummary threadSummary, UserKey userKey) {
        C24750yX.A0G(userKey, 1);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey == null) {
            return null;
        }
        if (ThreadKey.A0q(threadKey) || threadKey.A13()) {
            return AbstractC93744aC.A0P(threadKey.A02);
        }
        if (ThreadKey.A0W(threadKey) || threadKey.A1O()) {
            ImmutableList immutableList = threadSummary.A1B;
            if (immutableList.size() == 1) {
                return userKey;
            }
            C4GG it = immutableList.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                UserKey userKey2 = ((ThreadParticipant) it.next()).A05.A0G;
                if (!userKey.equals(userKey2)) {
                    return userKey2;
                }
            }
        }
        if (!ThreadKey.A0u(threadKey)) {
            return null;
        }
        ImmutableList immutableList2 = threadSummary.A1B;
        if (immutableList2.size() != 2) {
            return null;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList2);
        while (c4ggA0e.hasNext()) {
            c4ggA0e.next();
        }
        return null;
    }

    public static final ImmutableList A01(ThreadSummary threadSummary) {
        ImmutableList immutableList;
        if (threadSummary == null || (immutableList = threadSummary.A1B) == null) {
            C18960nH.A0E("ThreadSummaryUtil", "Cannot getAllMemberIds due to null threadSummary");
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            if (threadParticipant != null) {
                UserKey userKey = threadParticipant.A05.A0G;
                C24750yX.A0B(userKey);
                String str = userKey.f3830id;
                if (str != null) {
                    builder.add((Object) str);
                }
            }
        }
        return builder.build();
    }

    public static final Integer A02(ThreadSummary threadSummary) {
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey.A1H() || threadKey.A18() || C2TH.A04(threadSummary)) {
                return C0RG.A01;
            }
        }
        return C0RG.A00;
    }

    public static final boolean A03(ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return false;
        }
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            C24750yX.A0F(threadParticipant);
            if (C2NN.A03(threadParticipant)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A04(ThreadSummary threadSummary, String str) {
        C57312hV c57312hVA04 = C2P5.A04(threadSummary);
        if (c57312hVA04.isEmpty()) {
            return false;
        }
        Iterator<ThreadParticipant> it = c57312hVA04.iterator();
        while (it.hasNext()) {
            if (C24750yX.areEqual(C2NN.A02(it.next()), str)) {
                return true;
            }
        }
        return false;
    }
}

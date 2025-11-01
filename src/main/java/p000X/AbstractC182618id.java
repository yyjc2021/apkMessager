package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: X.8id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC182618id {
    public static final ImmutableList A00(ThreadSummary threadSummary) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (ThreadKey.A0q(threadKey)) {
            linkedHashSet.add(UserKey.A00(Long.valueOf(threadKey.A02)));
        }
        C4GG it = threadSummary.A1B.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            UserKey userKey = ((ThreadParticipant) it.next()).A05.A0G;
            C24750yX.A0B(userKey);
            linkedHashSet.add(userKey);
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            builder.add(it2.next());
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}

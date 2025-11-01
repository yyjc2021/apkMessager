package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsrow.ThreadSettingsMarketplaceViewProfileRow;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.N5z */
/* loaded from: classes9.dex */
public abstract class AbstractC48459N5z {
    public static final String A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        Object next;
        ParticipantInfo participantInfo;
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!C24750yX.areEqual(((ThreadParticipant) next).A05.A0G.f3830id, ((FbUserSessionImpl) fbUserSession).A02)) {
                break;
            }
        }
        ThreadParticipant threadParticipant = (ThreadParticipant) next;
        if (threadParticipant == null || (participantInfo = threadParticipant.A05) == null) {
            return null;
        }
        return participantInfo.A0G.f3830id;
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadSummary != null && threadSummary.A1B.size() > 1) {
            long j = ThreadSettingsMarketplaceViewProfileRow.A04;
            if (A00(fbUserSession, threadSummary) != null) {
                ThreadKey threadKey = threadSummary.A0i;
                C24750yX.A0C(threadKey);
                if (threadKey.A1P() && C18N.A1X(C1CO.A08(), 36319136811531245L)) {
                    return true;
                }
            }
        }
        return false;
    }
}

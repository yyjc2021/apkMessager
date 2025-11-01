package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202889jq {
    public static final ParticipantInfo A00(ThreadSummary threadSummary) {
        ImmutableList immutableList;
        ThreadParticipant threadParticipant;
        if (threadSummary == null || (immutableList = threadSummary.A1B) == null || (threadParticipant = (ThreadParticipant) AbstractC12100Xa.A0V(AbstractC68863Dj.A00(immutableList))) == null) {
            return null;
        }
        return threadParticipant.A05;
    }
}

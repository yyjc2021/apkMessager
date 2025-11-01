package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.google.common.base.Function;

/* loaded from: classes5.dex */
public final class AO5 implements Function {
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ThreadParticipant threadParticipant = (ThreadParticipant) obj;
        C24750yX.A0G(threadParticipant, 0);
        ParticipantInfo participantInfo = threadParticipant.A05;
        C24750yX.A0C(participantInfo);
        return participantInfo;
    }
}

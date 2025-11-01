package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import java.util.Comparator;

/* renamed from: X.AVp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21669AVp implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ThreadParticipant threadParticipant = (ThreadParticipant) obj;
        ThreadParticipant threadParticipant2 = (ThreadParticipant) obj2;
        C24750yX.A0I(threadParticipant, threadParticipant2);
        int iA01 = C24750yX.A01(threadParticipant.A02, threadParticipant2.A02);
        return iA01 == 0 ? ParticipantInfo.A0S.compare(threadParticipant.A05, threadParticipant2.A05) : iA01;
    }
}

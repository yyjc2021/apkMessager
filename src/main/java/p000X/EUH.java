package p000X;

import com.facebook.assistant.stella.ipc.common.model.StellaContactGroupParticipant;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;

/* loaded from: classes7.dex */
public final class EUH extends StellaContactGroupParticipant {
    public final /* synthetic */ C2NK A00;
    public final /* synthetic */ ThreadParticipant A01;
    public final /* synthetic */ F4u A02;

    public EUH(C2NK c2nk, ThreadParticipant threadParticipant, F4u f4u) {
        this.A02 = f4u;
        this.A01 = threadParticipant;
        this.A00 = c2nk;
        ParticipantInfo participantInfo = threadParticipant.A05;
        this.name = c2nk.A00(participantInfo);
        this.f3499id = participantInfo.A0G.f3830id;
    }
}

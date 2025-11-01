package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DP2 implements InterfaceC36376HQb {
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ CZQ A01;
    public final /* synthetic */ String A02;

    @NeverInline
    public DP2(ThreadSummary threadSummary, CZQ czq, String str) {
        this.A01 = czq;
        this.A00 = threadSummary;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzi() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzm() {
        ((EN0) C273418w.A0D(this.A01.A03)).A04(EnumC28011By.A0N, AbstractC22352AkD.A0b(this.A00), this.A02, 8);
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzo() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzu() {
        String strA15;
        ParticipantInfo participantInfo;
        GQQ gqq = (GQQ) C273418w.A0D(this.A01.A01);
        EnumC28011By enumC28011By = EnumC28011By.A0N;
        ThreadSummary threadSummary = this.A00;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
        if (threadParticipantA02 == null || (participantInfo = threadParticipantA02.A05) == null || (strA15 = participantInfo.A0G.f3830id) == null) {
            strA15 = AbstractC93734aB.A15(threadKeyA0b);
        }
        gqq.A02(enumC28011By, threadKeyA0b, "thread", strA15);
    }
}

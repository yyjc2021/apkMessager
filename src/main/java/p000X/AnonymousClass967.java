package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.threadview.events.OnNewLoaderResult;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.967, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass967 implements InterfaceC30531Og {
    public boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final InterfaceC163717ku A03;

    @NeverInline
    public AnonymousClass967(InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC163717ku, 1);
        this.A03 = interfaceC163717ku;
        this.A02 = AbstractC165607oQ.A0J();
        this.A01 = C273518x.A00(68126);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        ThreadSummary threadSummary;
        Capabilities capabilities;
        String str2;
        ImmutableList immutableList;
        ThreadParticipant threadParticipant;
        ParticipantInfo participantInfo;
        SecretString secretString;
        String str3;
        ThreadParticipant threadParticipant2;
        ParticipantInfo participantInfo2;
        SecretString secretString2;
        String str4;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            this.A00 = false;
            return;
        }
        OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
        C24750yX.A0G(onNewLoaderResult, 0);
        if (this.A00 || (threadSummary = onNewLoaderResult.A00.A03) == null || !C2TH.A09(threadSummary) || (capabilities = threadSummary.A13) == null || capabilities.A00(254) != zA0Q || !C18N.A1X(AbstractC165637oT.A0d(), 36318990788016986L) || (str2 = threadSummary.A1s) == null || (immutableList = threadSummary.A1B) == null || (threadParticipant = (ThreadParticipant) AbstractC12100Xa.A0V(AbstractC68863Dj.A00(immutableList))) == null || (participantInfo = threadParticipant.A05) == null || (secretString = participantInfo.A0A) == null || (str3 = secretString.A00) == null || (threadParticipant2 = (ThreadParticipant) AbstractC12100Xa.A0V(AbstractC68863Dj.A00(immutableList))) == null || (participantInfo2 = threadParticipant2.A05) == null || (secretString2 = participantInfo2.A0C) == null || (str4 = secretString2.A00) == null) {
            return;
        }
        long j = threadSummary.A0i.A04;
        ((C118315hS) C273418w.A0D(this.A01)).A0I(C0RG.A0Y, j, false);
        C273418w.A0E(this.A02).execute(new AV9(this, str3, str2, str4, j));
        this.A00 = zA0Q;
    }
}

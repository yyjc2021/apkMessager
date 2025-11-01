package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.9wu */
/* loaded from: classes5.dex */
public final class C209159wu {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ ReactionsSet A02;
    public final /* synthetic */ C6UQ A03;
    public final /* synthetic */ C179028bG A04;
    public final /* synthetic */ InterfaceC22329Ajq A05;
    public final /* synthetic */ Capabilities A06;

    public C209159wu(Message message, ThreadSummary threadSummary, ReactionsSet reactionsSet, C6UQ c6uq, C179028bG c179028bG, InterfaceC22329Ajq interfaceC22329Ajq, Capabilities capabilities) {
        this.A03 = c6uq;
        this.A02 = reactionsSet;
        this.A01 = threadSummary;
        this.A00 = message;
        this.A06 = capabilities;
        this.A05 = interfaceC22329Ajq;
        this.A04 = c179028bG;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(String str) {
        Integer num;
        ReactionsSet reactionsSet = this.A02;
        if (reactionsSet.A01(str)) {
            return;
        }
        ThreadSummary threadSummary = this.A01;
        if (threadSummary != null) {
            C6UQ c6uq = this.A03;
            ImmutableSet immutableSet = C6UQ.A0V;
            c6uq.A0E.get();
            num = C113245Sz.A00(threadSummary.A0U, this.A00.A0V, this.A06, Boolean.valueOf(threadSummary.A2W)) ? C0RG.A00 : null;
        }
        C6UQ c6uq2 = this.A03;
        ImmutableSet immutableSet2 = C6UQ.A0V;
        MY7 my7 = (MY7) c6uq2.A09.get();
        FbUserSession fbUserSession = c6uq2.A00;
        Context context = c6uq2.A0K.getContext();
        Message message = this.A00;
        my7.A00(context, fbUserSession, message.A0V, threadSummary, this.A06, num, str, message.A1f, message.A05);
        C181488gO c181488gO = (C181488gO) this.A05;
        c181488gO.A06.A00();
        String strA0h = reactionsSet.A00() ? null : AnonymousClass001.A0h(reactionsSet.A00.iterator());
        ThreadSummary threadSummary2 = c6uq2.A0Q.AiQ().A03;
        Integer numValueOf = threadSummary2 != null ? Integer.valueOf(threadSummary2.A1B.size()) : null;
        C8VR c8vr = (C8VR) C1C7.A04(fbUserSession, 163904);
        ParticipantInfo participantInfo = message.A0L;
        Preconditions.checkNotNull(participantInfo);
        c8vr.A01(message, numValueOf, "double_tap", "reaction", strA0h, str, participantInfo.A0G.f3830id);
        C179028bG c179028bG = this.A04;
        InterfaceC22171Agz interfaceC22171Agz = (InterfaceC22171Agz) ((C8Uz) C273418w.A0D(c179028bG.A08)).A00.get("double_tap_nux");
        if (interfaceC22171Agz != null) {
            interfaceC22171Agz.BgH(c179028bG.A00, c181488gO);
        }
    }
}

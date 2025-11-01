package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Cww */
/* loaded from: classes6.dex */
public final class C27540Cww {
    public final C273418w A00;
    public final C273418w A01 = C273318u.A00(100080);
    public final C273418w A02;
    public final Context A03;

    public C27540Cww() {
        Context contextA0D = C18N.A0D();
        this.A03 = contextA0D;
        this.A02 = C27791Ba.A00(contextA0D, 68269);
        this.A00 = C273518x.A00(82827);
    }

    public final void A00(FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, EnumC28011By enumC28011By, ThreadKey threadKey, ThreadSummary threadSummary) {
        ThreadParticipant threadParticipantA02;
        ParticipantInfo participantInfo;
        String str;
        Capabilities capabilities;
        boolean zA0V = C24750yX.A0V(fbUserSession, threadKey);
        C24750yX.A0G(interfaceC875145m, 5);
        ((C65712yJ) C273418w.A0D(this.A00)).A04();
        if (threadSummary != null && (capabilities = threadSummary.A13) != null && capabilities.A00(105) == zA0V) {
            C7I c7i = new C7I();
            c7i.A04 = threadSummary;
            interfaceC875145m.DA5(c7i, "group_invite_fragment");
            return;
        }
        String strA00 = C3EG.A00(enumC28011By);
        String strA15 = AbstractC93734aB.A15(threadKey);
        if (threadSummary != null && (threadParticipantA02 = C2P5.A02(threadSummary)) != null && (participantInfo = threadParticipantA02.A05) != null && (str = participantInfo.A0G.f3830id) != null) {
            strA15 = str;
        }
        ((GQQ) C273418w.A0D(this.A01)).A03(enumC28011By, threadKey, strA00, strA15);
        ((C1289265n) C273418w.A0D(this.A02)).A06(threadKey, "message_requests");
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* loaded from: classes5.dex */
public final class A0Q {
    public final C273418w A00 = C273518x.A00(32873);

    public static final void A00(FbUserSession fbUserSession, A0Q a0q, Message message, ThreadSummary threadSummary, String str, String str2) {
        String str3;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "message_action");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            AbstractC93734aB.A1M(c62112rgA0A, str2);
            c62112rgA0A.A7f("message_type", ((C82883ss) C273418w.A0D(a0q.A00)).A01(fbUserSession, message));
            c62112rgA0A.A7f("thread_type", ThreadKey.A0q(message.A0V) ? "1v1" : "group");
            String str4 = message.A1f;
            if (str4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c62112rgA0A.A7f("mid", str4);
            c62112rgA0A.A7f("reaction", "NULL");
            c62112rgA0A.A7f("reaction_prior", "NULL");
            ThreadKey threadKey = threadSummary.A0i;
            c62112rgA0A.A6X("threadid", AbstractC165617oR.A0j(threadKey));
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo == null || (str3 = participantInfo.A0G.f3830id) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c62112rgA0A.A7f("recipient_id", str3);
            c62112rgA0A.A6X("groupsize", C18N.A0l(threadSummary.A1B.size()));
            c62112rgA0A.A6Z("extra", threadKey.A17() ? C18O.A0x("is_community_chats", ConstantsKt.CAMERA_ID_BACK) : null);
            c62112rgA0A.Beo();
        }
    }
}

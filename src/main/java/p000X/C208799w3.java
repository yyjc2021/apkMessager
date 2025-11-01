package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;

/* renamed from: X.9w3 */
/* loaded from: classes5.dex */
public final class C208799w3 {
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public final void A00(Message message, Exception exc) {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        if (message != null) {
            c2l6A0v.A0r("message_id", message.A1f);
            c2l6A0v.A0r("offline_threading_id", message.A1q);
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo != null) {
                c2l6A0v.A0r("sender_id", participantInfo.A0G.f3830id);
            }
            Object obj = message.A09;
            if (obj != null) {
                c2l6A0v.A0r("attachment_id", ((HT4) obj).A0m());
            }
        }
        C273418w.A06(this.A00).DBS("android_messenger_message_item_view_create_story_attachment_view", c2l6A0v.toString(), exc);
    }
}

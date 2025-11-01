package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.6df */
/* loaded from: classes4.dex */
public final class C138236df {
    public C273418w A00;

    public static final void A00(C83W c83w, EnumC125845w6 enumC125845w6, Pif pif, Message message, C138236df c138236df) {
        ParticipantInfo participantInfo = message.A0L;
        String str = participantInfo != null ? participantInfo.A0G.f3830id : null;
        BotResponseMetadata botResponseMetadata = message.A0o;
        A01(c83w, enumC125845w6, pif, message.A0V, c138236df, str, message.A1f, botResponseMetadata != null ? botResponseMetadata.A0E : null, message.A05);
    }

    public static final void A01(C83W c83w, EnumC125845w6 enumC125845w6, Pif pif, ThreadKey threadKey, C138236df c138236df, String str, String str2, String str3, long j) {
        C9BD c9bd;
        C9BE c9be;
        C152797Cq c152797Cq;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c138236df.A00), AbstractC165597oP.A00(204));
        if (c62112rgA0A.isSampled()) {
            String string = null;
            if (str == null || str2 == null) {
                c9bd = null;
            } else {
                c9bd = new C9BD();
                c9bd.A07("id", str2);
                c9bd.A06("sender_id", C18O.A0c(str));
                c9bd.A04("sent_time", Double.valueOf(j));
            }
            C9BC c9bc = new C9BC();
            c9bc.A01(enumC125845w6, "type");
            if (threadKey != null) {
                c9be = new C9BE();
                AbstractC93764aE.A0s(c9be, threadKey, C18O.A0g(threadKey));
                c9be.A01(AbstractC203249kR.A00(threadKey), "type");
            } else {
                c9be = null;
            }
            C9BB c9bb = new C9BB();
            c9bb.A01(c83w, "category");
            if (pif != null) {
                c152797Cq = new C152797Cq();
                c152797Cq.A01(pif, "post_type");
            } else {
                c152797Cq = null;
            }
            if (str3 != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("bot_response_id", str3);
                string = new JSONObject(mapA0w).toString();
            }
            if (c9bd == null || c9be == null) {
                return;
            }
            c62112rgA0A.A7h(c9bb, "click");
            c62112rgA0A.A7h(c9bc, "click_target");
            c62112rgA0A.A7h(c9be, "thread");
            c62112rgA0A.A7h(c9bd, "message");
            c62112rgA0A.A7h(c152797Cq, "xma");
            c62112rgA0A.A7f("extra", string);
            c62112rgA0A.Beo();
        }
    }

    public final void A02(EnumC125845w6 enumC125845w6, Pif pif, Message message) {
        A00(C83W.CLICK, enumC125845w6, pif, message, this);
    }

    public final void A03(EnumC125845w6 enumC125845w6, Message message) {
        C24750yX.A0G(message, 0);
        A02(enumC125845w6, null, message);
    }
}

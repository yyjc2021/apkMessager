package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.63I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C63I {
    public final C273418w A00 = C273518x.A00(32876);
    public final C1ZI A01 = AbstractC93764aE.A0M();

    @NeverInline
    public C63I() {
    }

    public final void A00(FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 0);
        C82913sv c82913sv = (C82913sv) C273418w.A0D(this.A00);
        ThreadKey threadKey = message.A0V;
        String str = message.A1f;
        C82913sv.A01(threadKey, c82913sv, C0RG.A03, str != null ? C4IP.A00(str) : null, str, null);
        this.A01.Bet("chat_head", AbstractC93744aC.A0v("New message received, msgId: %s", Arrays.copyOf(new Object[]{str}, 1)));
    }

    public final void A01(FbUserSession fbUserSession, Message message, String str) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        C82913sv c82913sv = (C82913sv) C273418w.A0D(this.A00);
        ThreadKey threadKey = message != null ? message.A0V : null;
        String strA00 = null;
        if (message != null && (str2 = message.A1f) != null) {
            strA00 = C4IP.A00(str2);
        }
        C82913sv.A01(threadKey, c82913sv, C0RG.A06, strA00, message != null ? message.A1f : null, str);
        this.A01.Bet("chat_head", AbstractC10760Rg.A0x("Chat Heads failed to render (", str, "), msgId: ", message != null ? message.A1f : null));
    }

    public final void A02(FbUserSession fbUserSession, Message message, String str) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        C82913sv c82913sv = (C82913sv) C273418w.A0D(this.A00);
        ThreadKey threadKey = message != null ? message.A0V : null;
        String strA00 = null;
        if (message != null && (str2 = message.A1f) != null) {
            strA00 = C4IP.A00(str2);
        }
        C82913sv.A01(threadKey, c82913sv, C0RG.A04, strA00, message != null ? message.A1f : null, str);
        this.A01.Bet("chat_head", AbstractC10760Rg.A0x("Chat Heads suppressed (", str, "), msgId: ", message != null ? message.A1f : null));
    }

    public final void A03(ThreadKey threadKey, String str, String str2, String str3) {
        C82913sv.A01(threadKey, (C82913sv) C273418w.A0D(this.A00), C0RG.A04, str2, str, str3);
        this.A01.Bet("chat_head", AbstractC10760Rg.A13("Chat Heads suppressed (", str3, "), msgId: ", str2, ", notifId: ", str));
    }
}

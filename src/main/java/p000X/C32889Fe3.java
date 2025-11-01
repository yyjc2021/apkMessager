package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;

/* renamed from: X.Fe3 */
/* loaded from: classes7.dex */
public final class C32889Fe3 {
    public Context A00;
    public C1Ae A01;
    public A6P A02;

    public final Message A00(FbUserSession fbUserSession, Message message, ThreadKey threadKey, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A08((MediaResource) AbstractC93744aC.A0g(message.A18, 0));
        c5vsA00.A0K = threadKey;
        Message messageA0H = this.A02.A0H(fbUserSession, threadKey, AbstractC93734aB.A0p(c5vsA00), "", message.A1q);
        C5QF c5qfA0k = ECF.A0k(messageA0H);
        c5qfA0k.A0V = threadKey;
        HashMap map = new HashMap(messageA0H.A1C);
        ImmutableMap immutableMap = message.A1C;
        C24750yX.A0C(immutableMap);
        map.putAll(immutableMap);
        String str2 = message.A1n;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0r("message_id", str);
        if (str2 != null) {
            c2l6A0v.A0r("story_type", str2);
        }
        map.put("montage_reply_data", C24750yX.A03(c2l6A0v));
        c5qfA0k.A0J(message.A1B);
        c5qfA0k.A0K(map);
        c5qfA0k.A1k = str;
        return AbstractC93734aB.A0g(c5qfA0k);
    }
}

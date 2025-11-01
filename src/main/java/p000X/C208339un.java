package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9un */
/* loaded from: classes5.dex */
public final class C208339un {
    @NeverInline
    public final boolean A00(Message message) {
        ThreadKey threadKey = message.A0V;
        SendError sendErrorA08 = message.A08();
        int i = sendErrorA08.A00;
        boolean zA1W = C18O.A1W(sendErrorA08.A02, C5QL.PERMANENT_FAILURE);
        if (i != 3370026) {
            return ThreadKey.A0a(threadKey) && zA1W;
        }
        return true;
    }
}

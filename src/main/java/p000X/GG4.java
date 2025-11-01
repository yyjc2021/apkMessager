package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class GG4 {
    public static Message A00(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary, EnumC32548FOy enumC32548FOy, H5C h5c) {
        int i;
        if (h5c == null) {
            return message;
        }
        EnumC182988jL enumC182988jL = (enumC32548FOy == null || (i = enumC32548FOy.value) == 0 || i != 1) ? EnumC182988jL.A03 : EnumC182988jL.A02;
        Message messageA04 = ((C34682Gda) C1C7.A04(fbUserSession, 100827)).A04(threadSummary, new C35503GtS(fbUserSession, h5c));
        C5QF c5qfA0k = ECF.A0k(message);
        c5qfA0k.A0G = MessageRepliedTo.A00(messageA04, enumC182988jL);
        return AbstractC93734aB.A0g(c5qfA0k);
    }
}

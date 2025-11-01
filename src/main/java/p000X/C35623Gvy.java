package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gvy */
/* loaded from: classes7.dex */
public final class C35623Gvy implements InterfaceC36352HPd {
    public final Map A01 = AnonymousClass001.A0w();
    public final String A00 = (String) AbstractC93754aD.A0l(66270);

    @Override // p000X.InterfaceC36352HPd
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) {
        ThreadKey threadKey;
        Number number;
        C24750yX.A0I(fbUserSession, newMessageResult);
        int iA00 = C1Vd.A00(AbstractC33540FrK.A00, C1CO.A08(), 3);
        if (iA00 <= 0) {
            return EnumC32462FLe.A09;
        }
        Message message = newMessageResult.A01;
        C24750yX.A0C(message);
        if (!GHV.A00(message, this.A00) && (threadKey = message.A0V) != null) {
            Map map = this.A01;
            if (!map.containsKey(threadKey)) {
                FYF fyf = new FYF();
                fyf.A00 = iA00;
                fyf.A02 = new PriorityQueue(iA00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(threadKey, fyf);
            }
            Object obj = map.get(threadKey);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            FYF fyf2 = (FYF) obj;
            long j = message.A05;
            Queue queue = fyf2.A02;
            if (queue.size() == fyf2.A00) {
                queue.poll();
            }
            Long lValueOf = Long.valueOf(j);
            queue.add(lValueOf);
            ThreadSummary threadSummary = newMessageResult.A03;
            if ((threadSummary == null ? -1L : threadSummary.A0O) < iA00) {
                fyf2.A01 = null;
            } else {
                Long l = fyf2.A01;
                if (l != null && j - l.longValue() < 300000) {
                    return EnumC32462FLe.A06;
                }
                Queue queue2 = fyf2.A02;
                if (queue2.size() >= fyf2.A00 && (number = (Number) queue2.peek()) != null && j - number.longValue() < 60000) {
                    fyf2.A01 = lValueOf;
                    return EnumC32462FLe.A06;
                }
            }
        }
        return EnumC32462FLe.A02;
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "FrequencyRule";
    }
}

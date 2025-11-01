package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class F6U extends F6Z {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;

    public static Message A00(Message message, boolean z) {
        C5QF c5qfA0k = ECF.A0k(message);
        HashMap map = new HashMap(message.A1B);
        if (z) {
            map.put("pin_message_state", "pin");
        } else if (map.containsKey("pin_message_state")) {
            map.remove("pin_message_state");
        }
        c5qfA0k.A0J(map);
        return AbstractC93734aB.A0g(c5qfA0k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadKey threadKey;
        ?? IndexOf;
        String strA13;
        ThreadKey threadKey2;
        MessagesCollection messagesCollectionBJ2;
        ThreadKey threadKey3;
        MessagesCollection messagesCollectionBJ1;
        if (bundle.isEmpty()) {
            return;
        }
        boolean z = bundle.getBoolean("is_pinned");
        Message message = (Message) bundle.getParcelable("target_message");
        if (message == null || (threadKey = message.A0V) == null) {
            return;
        }
        C0M4 c0m4 = this.A01;
        C101144ns c101144nsA0g = ECF.A0g(c0m4);
        String str = message.A1f;
        C101074nl c101074nl = c101144nsA0g.A03;
        C101094nn c101094nn = c101074nl.A0E;
        C101104no c101104noA00 = c101094nn.A00();
        try {
            try {
                C101124nq c101124nq = c101074nl.A0A;
                Message messageA02 = c101124nq.A02(str);
                if (messageA02 != null && (threadKey3 = messageA02.A0V) != null && (messagesCollectionBJ1 = c101074nl.BJ1(threadKey3)) != null && (IndexOf = messagesCollectionBJ1.A01.indexOf(messageA02)) != -1) {
                    ECL.A0M(c101124nq, A00(messageA02, z), messagesCollectionBJ1, IndexOf);
                }
                if (c101104noA00 != null) {
                    c101104noA00.close();
                }
                C101104no c101104noA002 = c101094nn.A00();
                try {
                    C101124nq c101124nq2 = c101074nl.A0B;
                    Message messageA022 = c101124nq2.A02(str);
                    if (messageA022 != null && (threadKey2 = messageA022.A0V) != null && (messagesCollectionBJ2 = c101074nl.BJ2(threadKey2)) != null && (IndexOf = messagesCollectionBJ2.A01.indexOf(messageA022)) != -1) {
                        ECL.A0M(c101124nq2, A00(messageA022, z), messagesCollectionBJ2, IndexOf);
                    }
                    if (c101104noA002 != null) {
                        c101104noA002.close();
                    }
                    ThreadSummary threadSummaryBJ9 = ((GQd) this.A00.get()).A02.BJ9(threadKey);
                    if (threadSummaryBJ9 != null) {
                        C2MQ c2mqA0n = ECF.A0n(threadSummaryBJ9);
                        if (z) {
                            c2mqA0n.A1w = str;
                            strA13 = AbstractC93734aB.A13(message);
                        } else {
                            strA13 = null;
                            c2mqA0n.A1w = null;
                        }
                        c2mqA0n.A1x = strA13;
                        ECK.A1T(c0m4, ECF.A0q(c2mqA0n));
                        C34589Gc0.A00(threadKey, (C34589Gc0) this.A05.get());
                    }
                } catch (Throwable th) {
                    if (c101104noA002 == null) {
                        throw th;
                    }
                    c101104noA002.close();
                    throw th;
                }
            } catch (Throwable th2) {
                if (c101104noA00 == null) {
                    throw th2;
                }
                c101104noA00.close();
                throw th2;
            }
        } catch (Throwable th3) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(IndexOf, th3);
            throw IndexOf;
        }
    }
}

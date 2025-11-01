package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class F6T extends F6Z {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    public static Message A00(Message message, boolean z) {
        C5QF c5qfA0k = ECF.A0k(message);
        HashMap map = new HashMap(message.A1B);
        if (z) {
            map.put("message", "save");
        } else if (map.containsKey("message")) {
            map.remove("message");
        }
        c5qfA0k.A0J(map);
        return AbstractC93734aB.A0g(c5qfA0k);
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadKey threadKey;
        MessagesCollection messagesCollectionBJ2;
        int iIndexOf;
        ThreadKey threadKey2;
        MessagesCollection messagesCollectionBJ1;
        int iIndexOf2;
        if (bundle.isEmpty()) {
            return;
        }
        boolean z = bundle.getBoolean("is_saved");
        Message message = (Message) bundle.getParcelable("target_message");
        if (message != null) {
            C101144ns c101144nsA0g = ECF.A0g(this.A00);
            String str = message.A1f;
            C101074nl c101074nl = c101144nsA0g.A03;
            C101094nn c101094nn = c101074nl.A0E;
            C101104no c101104noA00 = c101094nn.A00();
            try {
                C101124nq c101124nq = c101074nl.A0A;
                Message messageA02 = c101124nq.A02(str);
                if (messageA02 != null && (threadKey2 = messageA02.A0V) != null && (messagesCollectionBJ1 = c101074nl.BJ1(threadKey2)) != null && (iIndexOf2 = messagesCollectionBJ1.A01.indexOf(messageA02)) != -1) {
                    ECL.A0M(c101124nq, A00(messageA02, z), messagesCollectionBJ1, iIndexOf2);
                }
                if (c101104noA00 != null) {
                    c101104noA00.close();
                }
                c101104noA00 = c101094nn.A00();
                C101124nq c101124nq2 = c101074nl.A0B;
                Message messageA022 = c101124nq2.A02(str);
                if (messageA022 != null && (threadKey = messageA022.A0V) != null && (messagesCollectionBJ2 = c101074nl.BJ2(threadKey)) != null && (iIndexOf = messagesCollectionBJ2.A01.indexOf(messageA022)) != -1) {
                    ECL.A0M(c101124nq2, A00(messageA022, z), messagesCollectionBJ2, iIndexOf);
                }
                if (c101104noA00 != null) {
                    c101104noA00.close();
                }
                C34589Gc0.A00(message.A0V, (C34589Gc0) this.A03.get());
            } catch (Throwable th) {
                if (c101104noA00 != null) {
                    try {
                        c101104noA00.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }
}

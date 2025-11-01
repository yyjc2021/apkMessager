package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;

/* loaded from: classes5.dex */
public final class A0Z {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(ThreadKey threadKey, A0Z a0z, String str, String str2, String str3, String str4, String str5, String str6, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(a0z.A00), "message_action");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            AbstractC93734aB.A1M(c62112rgA0A, str4);
            c62112rgA0A.A7f("message_type", str5);
            c62112rgA0A.A7f("thread_type", threadKey.A06.toString());
            c62112rgA0A.A7f("mid", "NULL");
            AbstractC93764aE.A0v(c62112rgA0A, threadKey);
            c62112rgA0A.A7f("recipient_id", str2);
            c62112rgA0A.A6X("groupsize", Long.valueOf(j));
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            if (str3 != null) {
                linkedHashMapA10.put("bot_response_id", str3);
            }
            if (str6 != null) {
                linkedHashMapA10.put(AbstractC44809L6o.A00(2), str6);
            }
            c62112rgA0A.A6Z("extra", linkedHashMapA10);
            c62112rgA0A.Beo();
        }
    }
}

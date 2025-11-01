package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;

/* renamed from: X.6t7 */
/* loaded from: classes4.dex */
public final class C146766t7 {
    public final C273418w A00 = C273518x.A00(16518);

    public static final void A00(C146766t7 c146766t7, ThreadKey threadKey, String str, Map map, long j) {
        String strA00;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c146766t7.A00), "message_action");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            AbstractC93734aB.A1M(c62112rgA0A, "NULL");
            c62112rgA0A.A7f("message_type", "NULL");
            if (threadKey.A12()) {
                strA00 = "armadillo_one_to_one";
            } else if (threadKey.A11()) {
                strA00 = "armadillo_group";
            } else {
                boolean zA1T = threadKey.A1T();
                strA00 = (zA1T && threadKey.A1L()) ? "group" : (zA1T && ThreadKey.A0q(threadKey)) ? C18M.A00(521) : threadKey.A16() ? "ai_bot" : XplatRemoteAsset.UNKNOWN;
            }
            c62112rgA0A.A7f("thread_type", strA00);
            c62112rgA0A.A7f("mid", "NULL");
            AbstractC93764aE.A0v(c62112rgA0A, threadKey);
            c62112rgA0A.A7f("recipient_id", null);
            c62112rgA0A.A6X("groupsize", Long.valueOf(j));
            c62112rgA0A.A6Z("extra", map);
            c62112rgA0A.Beo();
        }
    }
}

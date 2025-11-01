package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6xN */
/* loaded from: classes4.dex */
public final class C149226xN {
    public final C273418w A00 = C273518x.A00(16518);

    public static final void A00(ThreadKey threadKey, C149226xN c149226xN, InterfaceC164647mX interfaceC164647mX, String str, String str2, long j) {
        C5W0 c5w0;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c149226xN.A00), "message_action");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            AbstractC93734aB.A1M(c62112rgA0A, str2);
            c62112rgA0A.A7f("message_type", "t");
            c62112rgA0A.A7f("thread_type", ThreadKey.A0W(threadKey) ? "armadillo_one_to_one" : "armadillo_group");
            c62112rgA0A.A7f("mid", "NULL");
            AbstractC93764aE.A0v(c62112rgA0A, threadKey);
            c62112rgA0A.A7f("recipient_id", (interfaceC164647mX == null || (c5w0 = ((AbstractC187088rA) interfaceC164647mX).A05) == null) ? null : c5w0.A06);
            c62112rgA0A.A6X("groupsize", Long.valueOf(j));
            c62112rgA0A.A6Z("extra", null);
            c62112rgA0A.Beo();
        }
    }
}

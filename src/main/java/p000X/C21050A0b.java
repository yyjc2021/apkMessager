package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.A0b */
/* loaded from: classes5.dex */
public final class C21050A0b {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(ThreadKey threadKey, C21050A0b c21050A0b, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c21050A0b.A00), "message_action");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            AbstractC93734aB.A1M(c62112rgA0A, "whatsapp_upsell_context_menu");
            c62112rgA0A.A7f("message_type", "text");
            c62112rgA0A.A7f("thread_type", threadKey.A06.toString());
            c62112rgA0A.A6X("threadid", Long.valueOf(threadKey.A0x()));
            c62112rgA0A.A6X("groupsize", 2L);
            c62112rgA0A.A7f("mid", "NULL");
            c62112rgA0A.A7f("reaction", "NULL");
            c62112rgA0A.A7f("reaction_prior", "NULL");
            c62112rgA0A.Beo();
        }
    }
}

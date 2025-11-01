package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes9.dex */
public final class NCJ {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(NCJ ncj, ThreadSummary threadSummary, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(ncj.A00), C18M.A00(1526));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            ThreadKey threadKey = threadSummary.A0i;
            c62112rgA0A.A7f("thread_id", C18O.A0g(threadKey));
            c62112rgA0A.A5q(AbstractC77253iK.A00(threadKey), "thread_type");
            c62112rgA0A.A6X("responsible_user_id", Long.valueOf(threadKey.A02));
            c62112rgA0A.A69("responsible_user_type", Integer.valueOf(AbstractC33114FkD.A00(threadSummary)));
            c62112rgA0A.Beo();
        }
    }
}

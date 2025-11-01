package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.9ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C205279ob {
    public final C200119dE A00;

    public C205279ob(ThreadSummary threadSummary, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C200119dE c200119dE = new C200119dE();
        c200119dE.A00 = C1Y9.A02;
        c200119dE.A02 = C1YE.A01;
        c200119dE.A01 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c200119dE;
    }
}

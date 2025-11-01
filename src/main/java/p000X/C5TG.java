package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.5TG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5TG {
    public final C5TH A00;

    public C5TG(ThreadSummary threadSummary, String str) {
        if (!str.equals("ALL")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C5TH(threadSummary);
    }
}

package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8d9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179988d9 {
    public final C179998dA A00;

    public C179988d9(ThreadSummary threadSummary, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C179998dA(threadSummary);
    }
}

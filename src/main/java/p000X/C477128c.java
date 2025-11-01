package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Predicate;

/* renamed from: X.28c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C477128c implements Predicate {
    public final long A00;

    public C477128c(long j) {
        this.A00 = j;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        C24750yX.A0G(threadSummary, 0);
        return threadSummary.A0N >= this.A00;
    }
}

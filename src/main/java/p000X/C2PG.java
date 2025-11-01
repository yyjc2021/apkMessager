package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Function;

/* renamed from: X.2PG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2PG implements Function {
    public static final C2PG A00 = new C2PG();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        if (threadSummary != null) {
            return threadSummary.A0i;
        }
        return null;
    }
}

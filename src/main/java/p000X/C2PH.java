package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Function;

/* renamed from: X.2PH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2PH implements Function {
    public static final C2PH A00 = new C2PH();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ThreadKey threadKey;
        String strA0y;
        ThreadSummary threadSummary = (ThreadSummary) obj;
        return (threadSummary == null || (threadKey = threadSummary.A0i) == null || (strA0y = threadKey.A0y()) == null) ? "" : strA0y;
    }
}

package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.2Uy */
/* loaded from: classes2.dex */
public final class C52522Uy implements AnonymousClass499 {
    @Override // p000X.AnonymousClass499
    public AnonymousClass289 Auy() {
        return C52932Xr.A01;
    }

    @Override // p000X.AnonymousClass499
    public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        String str = threadSummary.A1j;
        if (!ThreadKey.A0a(threadSummary.A0i) || str == null || str.length() == 0) {
            return null;
        }
        return new C52932Xr(str);
    }
}

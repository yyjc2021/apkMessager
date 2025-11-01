package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class G9S {
    public final C273418w A00 = C273518x.A00(131089);
    public final C273418w A01 = ECG.A0N();

    /* JADX WARN: Removed duplicated region for block: B:28:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(ThreadSummary threadSummary) {
        boolean z;
        ThreadKey threadKey;
        C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(this.A01);
        if (c113355Tl.A06(threadSummary) && c113355Tl.A05(threadSummary)) {
            z = true;
            if (c113355Tl.A09(threadSummary)) {
            }
        } else {
            z = false;
        }
        return z && threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A1L() && C18N.A1X((C4A5) C273418w.A0D(this.A00), 72341431246723987L);
    }
}

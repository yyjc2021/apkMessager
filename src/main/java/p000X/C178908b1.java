package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8b1 */
/* loaded from: classes5.dex */
public final class C178908b1 {
    public final C273418w A02 = C273518x.A00(131091);
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A01 = C273318u.A00(66265);

    public final boolean A00(Message message) {
        return ((InterfaceC17960lN) this.A00.A00.get()).now() - message.A05 < TimeUnit.MINUTES.toMillis(((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).AxI(36600968267896468L));
    }

    public final boolean A01(ThreadSummary threadSummary) {
        InterfaceC90164Io interfaceC90164IoA0L;
        long j;
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        if (AbstractC52392Tx.A01(threadSummary) || threadKey.A1J() || C2TH.A04(threadSummary)) {
            interfaceC90164IoA0L = AbstractC93744aC.A0L(this.A02);
            j = 36319493291326821L;
        } else {
            if (!threadKey.A1H()) {
                return threadKey.A1R() || threadKey.A1P();
            }
            interfaceC90164IoA0L = AbstractC93744aC.A0L(this.A02);
            j = 36319493290868067L;
        }
        return C18N.A1X(interfaceC90164IoA0L, j);
    }
}

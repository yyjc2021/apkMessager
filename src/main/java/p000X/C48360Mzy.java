package p000X;

import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Mzy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48360Mzy {
    public static volatile boolean A03;
    public final AtomicInteger A02 = AbstractC36437HSs.A16();
    public C0M4 A00 = C271818c.A00(16880);
    public C0M4 A01 = AbstractC93744aC.A0G();

    public void A00(OW8 ow8) {
        if (A03) {
            if (ow8 != null) {
                ow8.BwZ();
                return;
            }
            return;
        }
        synchronized (C48360Mzy.class) {
            if (!A03) {
                int iIncrementAndGet = this.A02.incrementAndGet();
                Systrace.A03(16L, "slam_tracer_foreground", iIncrementAndGet);
                EnumC60882pR enumC60882pR = EnumC60882pR.A04;
                AbstractC44811L6q.A0N(new C2pS((C60842pM) this.A00.get(), enumC60882pR), "slam").A05(new C49833O0l(ow8, this, iIncrementAndGet));
            } else if (ow8 != null) {
                ow8.BwZ();
            }
        }
    }
}

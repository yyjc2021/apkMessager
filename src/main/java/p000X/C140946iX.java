package p000X;

import com.google.common.base.Objects;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6iX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C140946iX {
    public final C0M4 A01 = new C271918d(16419);
    public final C0M4 A00 = new C271818c(147528);
    public final ArrayDeque A03 = new ArrayDeque();
    public final Runnable A02 = new Runnable() { // from class: X.6iY
        public static final String __redex_internal_original_name = "MessageComponentSpannableOrchestrator$1";

        @Override // java.lang.Runnable
        public void run() {
            C179658cT c179658cT;
            C178368a2 c178368a2;
            C1BN.A0B();
            C140946iX c140946iX = this.A00;
            if (!c140946iX.A04.compareAndSet(true, false)) {
                return;
            }
            while (true) {
                ArrayDeque arrayDeque = c140946iX.A03;
                synchronized (arrayDeque) {
                    if (arrayDeque.isEmpty()) {
                        return;
                    } else {
                        c179658cT = (C179658cT) arrayDeque.removeFirst();
                    }
                }
                AbstractC272018e.A05(66263);
                if (!C179658cT.A00(c179658cT) && (c178368a2 = c179658cT.A00) != null) {
                    C178378a3 c178378a3 = c179658cT.A01;
                    synchronized (c178378a3) {
                        boolean z = c178378a3.A04;
                        boolean zA1U = AbstractC93754aD.A1U(z ? 1 : 0, c178378a3.A06 ? 1 : 0);
                        c178378a3.A06 = z;
                        if (!Objects.equal(c178378a3.A01, c178378a3.A09) || c178378a3.A03 != c178378a3.A0A || c178368a2.A03 || c178368a2.A02 || zA1U) {
                            C41681s6 c41681s6 = c178378a3.A00;
                            if (c41681s6.A02 != null) {
                                c41681s6.A0S(new C52122Sr(new Object[]{c178368a2}, 0), "updateState:MessageCachedTextComponent.onUpdatePreCalculatedTextSpannable");
                            }
                        } else {
                            C41681s6 c41681s62 = c178378a3.A00;
                            if (c41681s62.A02 != null) {
                                c41681s62.A0R(new C52122Sr(new Object[]{c178368a2}, -2147483639));
                            }
                            c178378a3.A07.A00(C0RG.A0C);
                        }
                    }
                }
            }
        }
    };
    public final AtomicBoolean A04 = new AtomicBoolean(false);
}

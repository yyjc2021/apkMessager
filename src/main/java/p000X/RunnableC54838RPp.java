package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.RPp */
/* loaded from: classes10.dex */
public final class RunnableC54838RPp implements Runnable {
    public static final String __redex_internal_original_name = "GlobalGestureListener$GestureHandler$5";
    public final /* synthetic */ QIX A00;
    public final /* synthetic */ C53757QaQ A01;

    public RunnableC54838RPp(QIX qix, C53757QaQ c53757QaQ) {
        this.A01 = c53757QaQ;
        this.A00 = qix;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54649RGs c54649RGs;
        C53757QaQ c53757QaQ = this.A01;
        QIX qix = this.A00;
        if (c53757QaQ.A02 == null || (c54649RGs = c53757QaQ.A01) == null) {
            return;
        }
        if (c54649RGs.A00(qix) || c53757QaQ.A07.A03) {
            C54647RGq c54647RGq = c53757QaQ.A02;
            QIY qiy = c54647RGq.A08;
            if (!qiy.A01 || c54647RGq.A0B.now() - c54647RGq.A02 <= qiy.A00) {
                C56132f0 c56132f0 = c53757QaQ.A09;
                c56132f0.A00.removeCallbacksAndMessages(null);
                C56182f6 c56182f6 = c56132f0.A03;
                C54647RGq c54647RGq2 = c53757QaQ.A02;
                C54649RGs c54649RGs2 = c53757QaQ.A01;
                Map map = c53757QaQ.A0B;
                c56182f6.A00(c54647RGq2, c54649RGs2, (List) map.get(c54647RGq2.A0H), 0.0d, c53757QaQ.A07.A00.A04);
                map.clear();
            }
        }
    }
}

package p000X;

import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RVE implements Runnable {
    public static final String __redex_internal_original_name = "GlobalGestureListener$GestureHandler$NavCheckRunnable";
    public final int A00;
    public final C54649RGs A01;
    public final C54647RGq A02;
    public final boolean A03;
    public final /* synthetic */ C53757QaQ A04;

    public RVE(C54649RGs c54649RGs, C54647RGq c54647RGq, C53757QaQ c53757QaQ, int i, boolean z) {
        this.A04 = c53757QaQ;
        this.A02 = c54647RGq;
        this.A01 = c54649RGs;
        this.A00 = i;
        this.A03 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54649RGs c54649RGs = this.A01;
        QIX qixA00 = c54649RGs.A00.A00();
        boolean zA00 = qixA00 == null ? false : c54649RGs.A00(qixA00);
        C53757QaQ c53757QaQ = this.A04;
        Map map = c53757QaQ.A0B;
        C54647RGq c54647RGq = this.A02;
        String str = c54647RGq.A0H;
        List list = (List) map.get(str);
        int i = this.A00;
        QX2 qx2 = c53757QaQ.A07.A00;
        boolean z = false;
        boolean zA1S = AbstractC93754aD.A1S((i > qx2.A01 ? 1 : (i == qx2.A01 ? 0 : -1)));
        boolean z2 = this.A03;
        if (z2 && !zA1S && list != null && !list.isEmpty()) {
            z = true;
        }
        if (zA00 || z) {
            c53757QaQ.A09.A03.A00(c54647RGq, c54649RGs, list, AbstractC36437HSs.A00(qx2.A00 * (i + 1)), qx2.A04);
        } else if (zA1S) {
            c53757QaQ.A09.A00.postDelayed(new RVE(c54649RGs, c54647RGq, c53757QaQ, i + 1, z2), qx2.A00);
            return;
        }
        map.remove(str);
    }
}

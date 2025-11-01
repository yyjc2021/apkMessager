package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final /* synthetic */ class RR5 implements Runnable {
    public static final String __redex_internal_original_name = "Camera2Device$5$$ExternalSyntheticLambda0";
    public final /* synthetic */ int A00;
    public final /* synthetic */ QFY A01;

    public /* synthetic */ RR5(QFY qfy, int i) {
        this.A01 = qfy;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QFY qfy = this.A01;
        int i = this.A00;
        R8G r8g = qfy.A00;
        List list = r8g.A0Z.A00;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            boolean zA1P = AnonymousClass001.A1P(i, 2);
            C51801P3g c51801P3g = r8g.A0B;
            if (c51801P3g != null) {
                C53393QFe c53393QFe = AbstractC53883Qhv.A0f;
                int iA03 = C18P.A03((Number) c51801P3g.A05(c53393QFe));
                if (!zA1P ? iA03 == 2 : iA03 == 0) {
                    C51802P3h c51802P3h = r8g.A0C;
                    if (c51802P3h != null) {
                        AbstractC53851QhI.A02(c51802P3h, c53393QFe, Integer.valueOf(zA1P ? 2 : 0));
                    }
                }
            }
            QFY qfy2 = (QFY) list.get(i2);
            R8G r8g2 = qfy2.A00;
            if (r8g2.A02 != i) {
                r8g2.A02 = i;
                C53958Qju.A00(new RR5(qfy2, i));
            }
        }
    }
}

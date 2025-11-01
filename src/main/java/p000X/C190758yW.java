package p000X;

import android.graphics.PointF;
import java.util.BitSet;

/* renamed from: X.8yW */
/* loaded from: classes5.dex */
public final class C190758yW extends AbstractC88894Cm {
    public C190768yX A00;
    public C41681s6 A01;
    public final BitSet A02;
    public final String[] A03;

    public C190758yW(C190768yX c190768yX, C41681s6 c41681s6) {
        super(c190768yX, c41681s6, 0, 0);
        this.A03 = new String[]{"colors"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A00 = c190768yX;
        this.A01 = c41681s6;
        bitSetA1D.clear();
    }

    public static C190758yW A06(C41681s6 c41681s6) {
        C190758yW c190758yWA05 = C190768yX.A05(c41681s6);
        PointF pointF = new PointF(0.0f, 0.0f);
        C190768yX c190768yX = c190758yWA05.A00;
        c190768yX.A01 = pointF;
        c190768yX.A00 = new PointF(0.0f, 1.0f);
        return c190758yWA05;
    }

    public static void A07(C190758yW c190758yW, C2H4 c2h4, int i, int i2) {
        c190758yW.A2P(new int[]{i, i2});
        c2h4.A00(c190758yW.A2N());
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C190768yX A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A00;
    }

    public void A2P(int[] iArr) {
        this.A00.A02 = iArr;
        this.A02.set(0);
    }
}

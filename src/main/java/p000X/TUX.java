package p000X;

import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.unit.Constraints;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public abstract class TUX {
    public int A00;
    public int A01;
    public long A03 = 0 << 32;
    public long A04 = T8W.A00;
    public long A02 = 0;

    public static S7F A0O(C56444S6t c56444S6t) {
        S7F s7fA0j = c56444S6t.A06.A04.A0a.A09.A0j();
        C24750yX.A0F(s7fA0j);
        return s7fA0j;
    }

    public static S7F A0P(S7C s7c) {
        S7C s7c2 = s7c.A07;
        C24750yX.A0F(s7c2);
        S7F s7fA0j = s7c2.A0j();
        C24750yX.A0F(s7fA0j);
        return s7fA0j;
    }

    public static S7C A0Q(C56445S6u c56445S6u) {
        return c56445S6u.A0C.A04.A0a.A09;
    }

    private final void A0R() {
        long j = this.A03;
        long j2 = this.A04;
        this.A01 = AbstractC066207a.A02((int) (j >> 32), Constraints.A03(j2), Constraints.A01(j2));
        this.A00 = AbstractC066207a.A02((int) (j & KeyPairVersion.UINT32MAX), Constraints.A02(j2), Constraints.A00(j2));
        this.A02 = (((r3 - r8) / 2) << 32) | (KeyPairVersion.UINT32MAX & ((r0 - r2) / 2));
    }

    public int A0S() {
        return this instanceof C56445S6u ? A0Q((C56445S6u) this).A0S() : AbstractC36437HSs.A07(this.A03);
    }

    public int A0T() {
        return this instanceof C56445S6u ? A0Q((C56445S6u) this).A0T() : AbstractC56224RyX.A0A(this.A03);
    }

    public final void A0U(long j) {
        if (this.A03 != j) {
            this.A03 = j;
            A0R();
        }
    }

    public final void A0V(long j) {
        if (this.A04 != j) {
            this.A04 = j;
            A0R();
        }
    }

    public void A0W(GraphicsLayer graphicsLayer, float f, long j) {
        A0X(null, f, j);
    }

    public abstract void A0X(Function1 function1, float f, long j);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public /* synthetic */ Object B4Q() {
        if (this instanceof C56445S6u) {
            return ((C56445S6u) this).A0E;
        }
        if (this instanceof C56444S6t) {
            return ((C56444S6t) this).A0A;
        }
        if (!(this instanceof S7C)) {
            if (this instanceof S7F) {
                return ((S7F) this).A05.B4Q();
            }
            return null;
        }
        TV7 tv7 = ((S7C) this).A0K.A0a;
        if (!tv7.A09(64)) {
            return null;
        }
        Object objBkS = null;
        for (AbstractC58722TbZ abstractC58722TbZ = tv7.A04; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A04) {
            if ((abstractC58722TbZ.A01 & 64) != 0) {
                C59779TxW c59779TxWA0V = null;
                AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ;
                do {
                    if (abstractC56408S5cA0W instanceof UCU) {
                        objBkS = ((UCU) abstractC56408S5cA0W).BkS(objBkS);
                    } else if ((abstractC56408S5cA0W.A01 & 64) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                        AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA0W.A00;
                        int i = 0;
                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                        while (abstractC58722TbZ2 != null) {
                            if ((abstractC58722TbZ2.A01 & 64) != 0) {
                                i++;
                                if (i == 1) {
                                    abstractC56408S5cA0W = abstractC58722TbZ2;
                                } else {
                                    c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                    abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                    c59779TxWA0V.A0E(abstractC58722TbZ2);
                                }
                            }
                            abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                        }
                        if (i == 1) {
                        }
                    }
                    abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                } while (abstractC56408S5cA0W != 0);
            }
        }
        return objBkS;
    }
}

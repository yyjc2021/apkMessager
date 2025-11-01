package p000X;

import java.util.BitSet;
import java.util.List;

/* renamed from: X.2Q1 */
/* loaded from: classes2.dex */
public final class C2Q1 extends C4DK {
    public C44101wk A00;
    public C2Q0 A01;
    public final BitSet A02;
    public final String[] A03;

    public C2Q1(C44101wk c44101wk, C2Q0 c2q0) {
        super(c2q0, c44101wk);
        this.A03 = new String[]{"data"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c2q0;
        this.A00 = c44101wk;
        bitSet.clear();
    }

    @Override // p000X.C4DK
    /* renamed from: A02 */
    public C2Q0 A01() {
        C4DK.A00(this.A02, this.A03, 1);
        return this.A01;
    }

    public void A03(C89744Gn c89744Gn) {
        this.A01.A00 = c89744Gn;
    }

    public void A04(C89744Gn c89744Gn) {
        this.A01.A01 = c89744Gn;
    }

    public void A05(C89744Gn c89744Gn) {
        this.A01.A02 = c89744Gn;
    }

    public void A06(List list) {
        this.A01.A05 = list;
        this.A02.set(0);
    }
}

package p000X;

import java.util.BitSet;

/* renamed from: X.Aun, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22976Aun extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22975Aum A01;
    public final BitSet A02;
    public final String[] A03;

    public C22976Aun(C41681s6 c41681s6, C22975Aum c22975Aum) {
        super(c22975Aum, c41681s6, 0, 0);
        this.A03 = AbstractC93744aC.A1b();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c22975Aum;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C22975Aum A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

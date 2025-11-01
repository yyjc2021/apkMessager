package p000X;

import java.util.BitSet;

/* renamed from: X.Ar6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22755Ar6 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22754Ar5 A01;
    public final BitSet A02;
    public final String[] A03;

    public C22755Ar6(C41681s6 c41681s6, C22754Ar5 c22754Ar5) {
        super(c22754Ar5, c41681s6, 0, 0);
        this.A03 = new String[]{"badgeColor", "borderColor", "colorScheme", "content", "size"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        this.A02 = bitSetA1D;
        this.A01 = c22754Ar5;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

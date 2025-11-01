package p000X;

import java.util.BitSet;

/* renamed from: X.Arw */
/* loaded from: classes6.dex */
public final class C22803Arw extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22801Art A01;
    public final BitSet A02;
    public final String[] A03;

    public C22803Arw(C41681s6 c41681s6, C22801Art c22801Art) {
        super(c22801Art, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "onViewportChangedCallback", "platformMenuClickHandler", "platformMenuRows", "recyclerCollectionEventsController", "renderStyle"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        this.A02 = bitSetA1D;
        this.A01 = c22801Art;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 7);
        return this.A01;
    }
}

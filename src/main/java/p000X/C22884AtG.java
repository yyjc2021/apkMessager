package p000X;

import java.util.BitSet;

/* renamed from: X.AtG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22884AtG extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22885AtH A01;
    public final BitSet A02;
    public final String[] A03;

    public C22884AtG(C41681s6 c41681s6, C22885AtH c22885AtH) {
        super(c22885AtH, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "normalTextStyle", "smallTextStyle", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        this.A02 = bitSetA1D;
        this.A01 = c22885AtH;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C22885AtH A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

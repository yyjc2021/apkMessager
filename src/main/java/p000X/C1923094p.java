package p000X;

import java.util.BitSet;

/* renamed from: X.94p */
/* loaded from: classes5.dex */
public final class C1923094p extends AbstractC88894Cm {
    public C41681s6 A00;
    public C1922994o A01;
    public final BitSet A02;
    public final String[] A03;

    public C1923094p(C41681s6 c41681s6, C1922994o c1922994o) {
        super(c1922994o, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "item", "messageStickerListener", "params"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        this.A02 = bitSetA1D;
        this.A01 = c1922994o;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A02(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

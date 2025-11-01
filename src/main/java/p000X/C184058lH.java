package p000X;

import java.util.BitSet;

/* renamed from: X.8lH */
/* loaded from: classes5.dex */
public final class C184058lH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C184048lG A01;
    public final BitSet A02;
    public final String[] A03;

    public C184058lH(C41681s6 c41681s6, C184048lG c184048lG) {
        super(c184048lG, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "item", "reactions", "reactionsClickListener", "theme"};
        BitSet bitSet = new BitSet(5);
        this.A02 = bitSet;
        this.A01 = c184048lG;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

package p000X;

import java.util.BitSet;

/* renamed from: X.8kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183768kn extends AbstractC88894Cm {
    public C41681s6 A00;
    public C183728kj A01;
    public final BitSet A02;
    public final String[] A03;

    public C183768kn(C41681s6 c41681s6, C183728kj c183728kj) {
        super(c183728kj, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "item", "theme"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c183728kj;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

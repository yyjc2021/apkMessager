package p000X;

import java.util.BitSet;

/* renamed from: X.8Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178268Zq extends AbstractC88894Cm {
    public C41681s6 A00;
    public C178258Zp A01;
    public final BitSet A02;
    public final String[] A03;

    public C178268Zq(C41681s6 c41681s6, C178258Zp c178258Zp) {
        super(c178258Zp, c41681s6, 0, 0);
        this.A03 = new String[]{"capabilities", "coreBindings", "fbUserSession", "fragmentManager", "item", "listener", "messageComponentViewTags", "rowViewType", "textContentProvider", "textSpannableProvider", "theme", "threadViewSurface"};
        BitSet bitSet = new BitSet(12);
        this.A02 = bitSet;
        this.A01 = c178258Zp;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 12);
        return this.A01;
    }
}

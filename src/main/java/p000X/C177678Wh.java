package p000X;

import java.util.BitSet;

/* renamed from: X.8Wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177678Wh extends AbstractC88894Cm {
    public C41681s6 A00;
    public C177638Wc A01;
    public final BitSet A02;
    public final String[] A03;

    public C177678Wh(C41681s6 c41681s6, C177638Wc c177638Wc) {
        super(c177638Wc, c41681s6, 0, 0);
        this.A03 = new String[]{"align", "fbUserSession", "text", "theme"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c177638Wc;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 4);
        return this.A01;
    }
}

package p000X;

import java.util.BitSet;

/* renamed from: X.8z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191038z1 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C191018yz A01;
    public final BitSet A02;
    public final String[] A03;

    public C191038z1(C41681s6 c41681s6, C191018yz c191018yz) {
        super(c191018yz, c41681s6, 0, 0);
        this.A03 = new String[]{"contextualReplyTextSuggestions", "fbUserSession", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        this.A02 = bitSetA1D;
        this.A01 = c191018yz;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

package p000X;

import java.util.BitSet;

/* renamed from: X.95c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1923895c extends AbstractC88894Cm {
    public C41681s6 A00;
    public C95d A01;
    public final BitSet A02;
    public final String[] A03;

    public C1923895c(C41681s6 c41681s6, C95d c95d) {
        super(c95d, c41681s6, 0, 0);
        this.A03 = new String[]{"audioMessageContainer", "bubbleViewModel", "clickListener", "fbUserSession", "item", "renderListener", "theme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        this.A02 = bitSetA1D;
        this.A01 = c95d;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 7);
        return this.A01;
    }
}

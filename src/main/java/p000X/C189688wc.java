package p000X;

import java.util.BitSet;

/* renamed from: X.8wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189688wc extends AbstractC88894Cm {
    public C41681s6 A00;
    public C189638wX A01;
    public final BitSet A02;
    public final String[] A03;

    public C189688wc(C41681s6 c41681s6, C189638wX c189638wX) {
        super(c189638wX, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "messageText", "textColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        this.A02 = bitSetA1D;
        this.A01 = c189638wX;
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

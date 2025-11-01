package p000X;

import java.util.BitSet;

/* renamed from: X.95Q, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95Q extends AbstractC88894Cm {
    public C41681s6 A00;
    public C30408ELs A01;
    public final BitSet A02;
    public final String[] A03;

    public C95Q(C41681s6 c41681s6, C30408ELs c30408ELs) {
        super(c30408ELs, c41681s6, 0, 0);
        this.A03 = new String[]{"adminListener", "capabilities", "fbUserSession", "item", "theme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        this.A02 = bitSetA1D;
        this.A01 = c30408ELs;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

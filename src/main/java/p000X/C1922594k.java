package p000X;

import java.util.BitSet;

/* renamed from: X.94k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1922594k extends AbstractC88894Cm {
    public C41681s6 A00;
    public C1922494j A01;
    public final BitSet A02;
    public final String[] A03;

    public C1922594k(C41681s6 c41681s6, C1922494j c1922494j) {
        super(c1922494j, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "item"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c1922494j;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

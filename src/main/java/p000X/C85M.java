package p000X;

import java.util.BitSet;

/* renamed from: X.85M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85M extends AbstractC88894Cm {
    public C41681s6 A00;
    public C85L A01;
    public final BitSet A02;
    public final String[] A03;

    public C85M(C41681s6 c41681s6, C85L c85l) {
        super(c85l, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "params"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c85l;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

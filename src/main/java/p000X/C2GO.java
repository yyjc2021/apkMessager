package p000X;

import java.util.BitSet;

/* renamed from: X.2GO */
/* loaded from: classes2.dex */
public final class C2GO extends AbstractC88894Cm {
    public static final String[] A02 = {"delegate"};
    public C2GM A00;
    public final BitSet A01;

    public C2GO(C41681s6 c41681s6, C2GM c2gm) {
        super(c2gm, c41681s6, 0, 0);
        this.A00 = c2gm;
        this.A01 = new BitSet(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C2GM A2N() {
        AbstractC88894Cm.A05(this.A01, A02, 1);
        return this.A00;
    }

    public final void A2P(C1GB c1gb) {
        this.A01.set(0);
        this.A00.A00 = c1gb;
    }
}

package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.58H */
/* loaded from: classes4.dex */
public final class C58H extends AbstractC88894Cm {
    public C41681s6 A00;
    public C58G A01;
    public final BitSet A02;
    public final String[] A03;

    public C58H(C41681s6 c41681s6, C58G c58g) {
        super(c58g, c41681s6, 0, 0);
        this.A03 = new String[]{"item"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c58g;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O */
    public C58G A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    @NeverInline
    public void A2P(InterfaceC163557ke interfaceC163557ke) {
        this.A01.A00 = interfaceC163557ke;
        this.A02.set(0);
    }
}

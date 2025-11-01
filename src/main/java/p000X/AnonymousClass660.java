package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.660, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass660 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C65z A01;
    public final BitSet A02;
    public final String[] A03;

    @NeverInline
    public AnonymousClass660(C41681s6 c41681s6, C65z c65z) {
        super(c65z, c41681s6, 0, 0);
        this.A03 = new String[]{"childComponent"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c65z;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

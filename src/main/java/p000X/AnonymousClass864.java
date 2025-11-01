package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.864, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass864 extends AbstractC88894Cm {
    public C41681s6 A00;
    public AnonymousClass863 A01;
    public final BitSet A02;
    public final String[] A03;

    @NeverInline
    public AnonymousClass864(C41681s6 c41681s6, AnonymousClass863 anonymousClass863) {
        super(anonymousClass863, c41681s6, 0, 0);
        this.A03 = new String[]{"borderColor", "borderWidth", "corners"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = anonymousClass863;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}

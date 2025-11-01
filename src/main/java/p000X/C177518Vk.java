package p000X;

import java.util.BitSet;

/* renamed from: X.8Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177518Vk extends AbstractC88894Cm {
    public C41681s6 A00;
    public C177508Vj A01;
    public final BitSet A02;
    public final String[] A03;

    public C177518Vk(C41681s6 c41681s6, C177508Vj c177508Vj) {
        super(c177508Vj, c41681s6, 0, 0);
        this.A03 = new String[]{"contentBuilder", "fbUserSession", "item", "threadViewTheme"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c177508Vj;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C177508Vj A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}

package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.837 */
/* loaded from: classes5.dex */
public final class AnonymousClass837 extends AbstractC88894Cm {
    public C41681s6 A00;
    public AnonymousClass835 A01;
    public final BitSet A02;
    public final String[] A03;

    public AnonymousClass837(C41681s6 c41681s6, AnonymousClass835 anonymousClass835) {
        super(anonymousClass835, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = anonymousClass835;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public AnonymousClass835 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(C1GB c1gb) {
        this.A01.A09 = c1gb == null ? null : c1gb.makeShallowCopy();
    }

    public void A2Q(C1GB c1gb) {
        this.A01.A0A = c1gb == null ? null : c1gb.makeShallowCopy();
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A0G = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2S */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A0M = charSequence;
    }
}

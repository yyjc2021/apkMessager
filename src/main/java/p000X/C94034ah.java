package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.4ah */
/* loaded from: classes4.dex */
public final class C94034ah extends AbstractC88894Cm {
    public C41681s6 A00;
    public C94024ag A01;
    public final BitSet A02;
    public final String[] A03;

    public C94034ah(C41681s6 c41681s6, C94024ag c94024ag) {
        super(c94024ag, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "size", "tintColor"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c94024ag;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C94024ag A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = super.A02.A01(f);
        this.A02.set(1);
    }

    public void A2Q(int i) {
        this.A01.A02 = super.A02.A0A(i);
    }

    public void A2R(int i) {
        this.A01.A01 = i;
        this.A02.set(2);
    }

    public void A2S(S2B s2b) {
        this.A01.A03 = s2b;
    }

    public void A2T(MigColorScheme migColorScheme) {
        this.A01.A05 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2U */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A06 = charSequence;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2V */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A07 = z;
    }
}

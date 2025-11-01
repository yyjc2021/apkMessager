package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.AqS */
/* loaded from: classes6.dex */
public final class C22722AqS extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22723AqT A01;
    public final BitSet A02;
    public final String[] A03;

    public C22722AqS(C41681s6 c41681s6, C22723AqT c22723AqT) {
        super(c22723AqT, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A01 = c22723AqT;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22723AqT A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(MigColorScheme migColorScheme) {
        this.A01.A01 = migColorScheme;
        this.A02.set(0);
    }
}

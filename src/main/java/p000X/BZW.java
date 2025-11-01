package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZW extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25427BwR A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25427BwR A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(MigColorScheme migColorScheme) {
        this.A01.A01 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2Q */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A03 = z;
    }

    public void A2R(boolean z) {
        this.A01.A04 = z;
        this.A02.set(1);
    }
}

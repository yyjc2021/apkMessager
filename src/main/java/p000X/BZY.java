package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class BZY extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25498Bxa A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25498Bxa A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C25498Bxa c25498Bxa = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25498Bxa.A01;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25498Bxa, -902554443);
        }
        this.A01.A01 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }

    public void A2P(MigColorScheme migColorScheme) {
        this.A01.A03 = migColorScheme;
        this.A02.set(0);
    }

    public void A2Q(List list) {
        this.A01.A06 = list;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2R */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A07 = z;
    }
}

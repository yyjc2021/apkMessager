package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BYN extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25369BvV A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C25369BvV c25369BvV = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25369BvV.A01;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25369BvV, 1597260695);
        }
        this.A01.A01 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

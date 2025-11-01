package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZG extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25370BvW A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C25370BvW A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 8);
        C25370BvW c25370BvW = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25370BvW.A04;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25370BvW, -1676137196);
        }
        this.A01.A04 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2P, reason: merged with bridge method [inline-methods] */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0B = z;
    }
}

package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZ1 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22524An2 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22524An2 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 15);
        C22524An2 c22524An2 = this.A01;
        C52052Sj c52052SjNewEventTrigger = c22524An2.A07;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c22524An2, 892946138);
        }
        this.A01.A07 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

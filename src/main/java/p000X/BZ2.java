package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZ2 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25500Bxc A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25500Bxc A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C25500Bxc c25500Bxc = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25500Bxc.A06;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25500Bxc, -892020616);
        }
        this.A01.A06 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

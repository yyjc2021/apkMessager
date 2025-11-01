package p000X;

import java.util.BitSet;

/* renamed from: X.9JZ */
/* loaded from: classes5.dex */
public final class C9JZ extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8tN A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C8tN A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C8tN c8tN = this.A01;
        C52052Sj c52052SjNewEventTrigger = c8tN.A02;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c8tN, 2081625866);
        }
        C8tN c8tN2 = this.A01;
        c8tN2.A02 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c8tN2.A04;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c8tN2, 635550667);
        }
        C8tN c8tN3 = this.A01;
        c8tN3.A04 = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c8tN3.A03;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c8tN3, -338849146);
        }
        this.A01.A03 = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }
}

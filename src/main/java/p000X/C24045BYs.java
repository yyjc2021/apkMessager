package p000X;

import java.util.BitSet;

/* renamed from: X.BYs */
/* loaded from: classes6.dex */
public final class C24045BYs extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25499Bxb A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25499Bxb A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C25499Bxb c25499Bxb = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25499Bxb.A02;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25499Bxb, 1301724706);
        }
        this.A01.A02 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

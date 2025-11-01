package p000X;

import java.util.BitSet;

/* renamed from: X.BYu */
/* loaded from: classes6.dex */
public final class C24047BYu extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25474BxC A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25474BxC A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C25474BxC c25474BxC = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25474BxC.A04;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25474BxC, -94520834);
        }
        C25474BxC c25474BxC2 = this.A01;
        c25474BxC2.A04 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c25474BxC2.A06;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c25474BxC2, -1866257038);
        }
        C25474BxC c25474BxC3 = this.A01;
        c25474BxC3.A06 = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c25474BxC3.A05;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c25474BxC3, -2123984858);
        }
        this.A01.A05 = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }
}

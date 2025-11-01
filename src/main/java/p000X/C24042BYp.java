package p000X;

import java.util.BitSet;

/* renamed from: X.BYp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24042BYp extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25443Bwh A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C25443Bwh A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C25443Bwh c25443Bwh = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25443Bwh.A05;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25443Bwh, -535912147);
        }
        C25443Bwh c25443Bwh2 = this.A01;
        c25443Bwh2.A05 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c25443Bwh2.A06;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c25443Bwh2, -712287114);
        }
        this.A01.A06 = c52052SjNewEventTrigger2;
        A0D();
        return this.A01;
    }
}

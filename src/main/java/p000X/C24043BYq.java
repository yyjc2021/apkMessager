package p000X;

import java.util.BitSet;

/* renamed from: X.BYq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24043BYq extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22996Av7 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C22996Av7 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 11);
        C22996Av7 c22996Av7 = this.A01;
        C52052Sj c52052SjNewEventTrigger = c22996Av7.A04;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c22996Av7, 2028944979);
        }
        C22996Av7 c22996Av72 = this.A01;
        c22996Av72.A04 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c22996Av72.A02;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c22996Av72, 750631449);
        }
        C22996Av7 c22996Av73 = this.A01;
        c22996Av73.A02 = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c22996Av73.A03;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c22996Av73, 1699150002);
        }
        this.A01.A03 = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }
}

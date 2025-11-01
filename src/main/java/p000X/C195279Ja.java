package p000X;

import java.util.BitSet;

/* renamed from: X.9Ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195279Ja extends AbstractC88894Cm {
    public C41681s6 A00;
    public C196979Pq A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C196979Pq A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 10);
        C196979Pq c196979Pq = this.A01;
        C52052Sj c52052SjNewEventTrigger = c196979Pq.A05;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c196979Pq, 928851057);
        }
        C196979Pq c196979Pq2 = this.A01;
        c196979Pq2.A05 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c196979Pq2.A04;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c196979Pq2, -1299219168);
        }
        C196979Pq c196979Pq3 = this.A01;
        c196979Pq3.A04 = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c196979Pq3.A03;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c196979Pq3, 1998489358);
        }
        this.A01.A03 = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }
}

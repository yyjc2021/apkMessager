package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22506Amk A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22506Amk A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 14);
        C22506Amk c22506Amk = this.A01;
        C52052Sj c52052SjNewEventTrigger = c22506Amk.A09;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c22506Amk, 2027410760);
        }
        C22506Amk c22506Amk2 = this.A01;
        c22506Amk2.A09 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c22506Amk2.A07;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c22506Amk2, 734181858);
        }
        C22506Amk c22506Amk3 = this.A01;
        c22506Amk3.A07 = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c22506Amk3.A08;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c22506Amk3, -1596505398);
        }
        C22506Amk c22506Amk4 = this.A01;
        c22506Amk4.A08 = c52052SjNewEventTrigger3;
        C52052Sj c52052SjNewEventTrigger4 = c22506Amk4.A0A;
        if (c52052SjNewEventTrigger4 == null) {
            c52052SjNewEventTrigger4 = C1GB.newEventTrigger(this.A00, c22506Amk4, 2042417689);
        }
        C22506Amk c22506Amk5 = this.A01;
        c22506Amk5.A0A = c52052SjNewEventTrigger4;
        C52052Sj c52052SjNewEventTrigger5 = c22506Amk5.A06;
        if (c52052SjNewEventTrigger5 == null) {
            c52052SjNewEventTrigger5 = C1GB.newEventTrigger(this.A00, c22506Amk5, 1474100937);
        }
        this.A01.A06 = c52052SjNewEventTrigger5;
        A0D();
        return this.A01;
    }

    @NeverInline
    public void A2P(int i) {
        this.A01.A02 = i;
        this.A02.set(13);
    }

    @NeverInline
    public void A2Q(boolean z) {
        this.A01.A0Q = z;
        this.A02.set(12);
    }
}

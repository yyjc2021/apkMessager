package p000X;

import java.util.BitSet;

/* renamed from: X.9JK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9JK extends AbstractC88894Cm {
    public C41681s6 A00;
    public C196969Pp A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C196969Pp c196969Pp = this.A01;
        C52052Sj c52052SjNewEventTrigger = c196969Pp.A05;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c196969Pp, -162684467);
        }
        this.A01.A05 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

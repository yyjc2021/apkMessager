package p000X;

import java.util.BitSet;

/* loaded from: classes8.dex */
public final class II5 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C38683IUy A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C38683IUy c38683IUy = this.A01;
        C52052Sj c52052SjNewEventTrigger = c38683IUy.A00;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c38683IUy, -1738163875);
        }
        this.A01.A00 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

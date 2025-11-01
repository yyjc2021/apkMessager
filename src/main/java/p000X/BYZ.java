package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BYZ extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25368BvU A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A02(this.A02, this.A03);
        C25368BvU c25368BvU = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25368BvU.A01;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25368BvU, 1753227300);
        }
        this.A01.A01 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

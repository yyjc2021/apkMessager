package p000X;

import java.util.BitSet;

/* renamed from: X.BXi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24009BXi extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25486BxO A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C25486BxO c25486BxO = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25486BxO.A02;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25486BxO, -874695761);
        }
        this.A01.A02 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

package p000X;

import java.util.BitSet;

/* renamed from: X.BYg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24033BYg extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25501Bxd A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 7);
        C25501Bxd c25501Bxd = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25501Bxd.A0A;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25501Bxd, 73593826);
        }
        this.A01.A0A = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }
}

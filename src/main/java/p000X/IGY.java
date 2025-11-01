package p000X;

import java.util.BitSet;

/* loaded from: classes8.dex */
public final class IGY extends AbstractC88894Cm {
    public C38623ISp A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C38623ISp c38623ISp = this.A00;
        C52052Sj c52052SjNewEventTrigger = c38623ISp.A02;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A01, c38623ISp, 550255438);
        }
        this.A00.A02 = c52052SjNewEventTrigger;
        A0D();
        return this.A00;
    }
}

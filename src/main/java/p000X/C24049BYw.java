package p000X;

import java.util.BitSet;

/* renamed from: X.BYw */
/* loaded from: classes6.dex */
public final class C24049BYw extends AbstractC88894Cm {
    public C41681s6 A00;
    public C56566SHx A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C56566SHx A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C56566SHx c56566SHx = this.A01;
        C52052Sj c52052SjNewEventTrigger = c56566SHx.A02;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c56566SHx, 1399940525);
        }
        C56566SHx c56566SHx2 = this.A01;
        c56566SHx2.A02 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c56566SHx2.A03;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c56566SHx2, -1629033042);
        }
        this.A01.A03 = c52052SjNewEventTrigger2;
        A0D();
        return this.A01;
    }
}

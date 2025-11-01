package p000X;

/* renamed from: X.6lW */
/* loaded from: classes4.dex */
public final class C142476lW {
    public final C41681s6 A00;
    public final C57162hE A01;
    public final C57162hE A02;

    public C142476lW(C41681s6 c41681s6, C57162hE c57162hE, C57162hE c57162hE2) {
        this.A00 = c41681s6;
        this.A01 = c57162hE;
        this.A02 = c57162hE2;
    }

    public void A00(boolean z) {
        C41681s6 c41681s6 = this.A00;
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -92595102, this.A02);
        if (eventTrigger != null) {
            C27067CoK c27067CoK = new C27067CoK();
            c27067CoK.A00 = z;
            eventTrigger.A00(c27067CoK, C18N.A1Z());
        }
        C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s6, -1596505398, this.A01);
        if (eventTrigger2 != null) {
            C27067CoK c27067CoK2 = new C27067CoK();
            c27067CoK2.A00 = z;
            eventTrigger2.A00(c27067CoK2, C18N.A1Z());
        }
    }
}

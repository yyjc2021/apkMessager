package p000X;

/* renamed from: X.GpI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35275GpI implements E84 {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ C57162hE A01;

    public C35275GpI(C41681s6 c41681s6, C57162hE c57162hE) {
        this.A00 = c41681s6;
        this.A01 = c57162hE;
    }

    @Override // p000X.E84
    public void CR1() {
        C52052Sj eventTrigger = C1GB.getEventTrigger(this.A00, 1162665647, this.A01);
        if (eventTrigger != null) {
            C33875FxP c33875FxP = new C33875FxP();
            c33875FxP.A00 = true;
            eventTrigger.A00(c33875FxP, C18N.A1Z());
        }
    }
}

package p000X;

/* loaded from: classes10.dex */
public final class QMc {
    public final /* synthetic */ C53974QkB A00;

    public QMc(C53974QkB c53974QkB) {
        this.A00 = c53974QkB;
    }

    public void A00() {
        AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Main camera preview stopped");
        C53974QkB c53974QkB = this.A00;
        if (c53974QkB.A0D) {
            return;
        }
        c53974QkB.A0D = true;
        if (c53974QkB.A04.A00.isEmpty() || !c53974QkB.A0D) {
            return;
        }
        c53974QkB.A0D = false;
        C53958Qju.A00(new RNE(c53974QkB));
    }
}

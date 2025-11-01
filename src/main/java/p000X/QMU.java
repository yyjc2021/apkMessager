package p000X;

/* loaded from: classes10.dex */
public final class QMU {
    public final /* synthetic */ C53916QiY A00;

    public QMU(C53916QiY c53916QiY) {
        this.A00 = c53916QiY;
    }

    public void A00(int i) {
        C53916QiY c53916QiY = this.A00;
        QF0 qf0 = c53916QiY.A0L;
        if (qf0 == null || !c53916QiY.A0S) {
            return;
        }
        C53779Qay c53779Qay = qf0.A00.A00;
        AbstractC93754aD.A0I(c53779Qay.A05).post(new RunnableC43055KWd(c53779Qay, i, i > 0 && c53779Qay.A0D != null));
    }
}

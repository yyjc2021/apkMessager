package p000X;

/* loaded from: classes10.dex */
public final class QOB {
    public boolean A00;
    public boolean A01;
    public final QPq A02;
    public final boolean[] A03;
    public final /* synthetic */ RJZ A04;

    public QOB(QPq qPq, RJZ rjz) {
        this.A04 = rjz;
        this.A02 = qPq;
        this.A03 = qPq.A01 ? null : new boolean[rjz.A06];
    }

    public void A00() {
        RJZ.A00(this, this.A04, false);
    }
}

package p000X;

/* loaded from: classes10.dex */
public final class QO3 {
    public C55200RcM A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public final synchronized void A00(C55200RcM c55200RcM) {
        c55200RcM.A03 = true;
        if (this.A00 == c55200RcM) {
            this.A00 = null;
        }
        notifyAll();
    }
}

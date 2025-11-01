package p000X;

/* loaded from: classes10.dex */
public final class QO2 {
    public C55199RcL A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public final synchronized void A00(C55199RcL c55199RcL) {
        c55199RcL.A03 = true;
        if (this.A00 == c55199RcL) {
            this.A00 = null;
        }
        notifyAll();
    }
}

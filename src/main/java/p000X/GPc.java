package p000X;

/* loaded from: classes7.dex */
public final class GPc {
    public boolean A00;
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final Object A02 = new Object();

    public static final void A00(GPc gPc) {
        synchronized (gPc.A02) {
            gPc.A00 = false;
        }
    }

    public static final boolean A01(GPc gPc) {
        boolean z;
        synchronized (gPc.A02) {
            z = gPc.A00;
        }
        return z;
    }
}

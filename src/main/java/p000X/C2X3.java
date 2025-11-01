package p000X;

/* renamed from: X.2X3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2X3 {
    public long A00;
    public boolean A01;
    public final C273418w A02 = C273518x.A00(65750);

    public final void A00(Integer num) {
        C24750yX.A0G(num, 0);
        if (num.intValue() != 0) {
            synchronized (this) {
            }
        } else {
            long jNow = ((C0Js) this.A02.A00.get()).now();
            synchronized (this) {
                this.A00 = jNow;
            }
        }
        this.A01 = false;
    }

    public final boolean A01(long j) {
        long jNow = ((C0Js) this.A02.A00.get()).now();
        boolean z = false;
        if (!this.A01) {
            long j2 = this.A00;
            long j3 = jNow - j2;
            if (j2 == 0 || j3 >= j) {
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        synchronized (this) {
            if (!this.A01) {
                long j4 = this.A00;
                long j5 = jNow - j4;
                if (j4 == 0 || j5 >= j) {
                    this.A01 = true;
                    return true;
                }
            }
            return false;
        }
    }
}

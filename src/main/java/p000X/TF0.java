package p000X;

/* loaded from: classes11.dex */
public final class TF0 {
    public final long A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public TF0(long j, boolean z, boolean z2, boolean z3) {
        this.A02 = z;
        this.A00 = j;
        this.A03 = z2;
        this.A01 = z3;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof TF0) {
                    TF0 tf0 = (TF0) obj;
                    if (this.A00 != tf0.A00 || this.A02 != tf0.A02 || this.A03 != tf0.A03 || this.A01 != tf0.A01) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}

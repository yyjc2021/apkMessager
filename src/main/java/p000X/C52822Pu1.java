package p000X;

/* renamed from: X.Pu1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52822Pu1 {
    public float A00;
    public long A01;
    public long A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52822Pu1) {
                C52822Pu1 c52822Pu1 = (C52822Pu1) obj;
                if (this.A02 != c52822Pu1.A02 || this.A00 != c52822Pu1.A00 || this.A01 != c52822Pu1.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Long.valueOf(this.A02), Float.valueOf(this.A00), Long.valueOf(this.A01));
    }
}

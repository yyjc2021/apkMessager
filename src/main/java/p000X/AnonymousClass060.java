package p000X;

/* renamed from: X.060, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass060 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof AnonymousClass060)) {
                AnonymousClass060 anonymousClass060 = (AnonymousClass060) obj;
                if (this.A01 != anonymousClass060.A01 || this.A02 != anonymousClass060.A02 || this.A04 != anonymousClass060.A04 || this.A03 != anonymousClass060.A03 || this.A00 != anonymousClass060.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((this.A01 + 31) * 31) + this.A02) * 31) + this.A04) * 31) + this.A03) * 31) + this.A00;
    }
}

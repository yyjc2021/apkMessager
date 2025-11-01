package p000X;

/* renamed from: X.HaM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36611HaM {
    public final HYN A00;
    public final C36651Hb0 A01;
    public final HTZ A02;

    public C36611HaM(HYN hyn, C36651Hb0 c36651Hb0, HTZ htz) {
        this.A02 = htz;
        this.A00 = hyn;
        this.A01 = c36651Hb0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C36611HaM)) {
            return false;
        }
        C36611HaM c36611HaM = (C36611HaM) obj;
        return this.A02 == c36611HaM.A02 && this.A01 == c36611HaM.A01 && this.A00.equals(c36611HaM.A00);
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A02, this.A00, this.A01);
    }
}

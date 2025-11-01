package p000X;

/* renamed from: X.MYg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46961MYg {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (!(obj instanceof C46961MYg)) {
            return false;
        }
        C46961MYg c46961MYg = (C46961MYg) obj;
        return c46961MYg.A00.equals(this.A00) && c46961MYg.A01.equals(this.A01);
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }
}

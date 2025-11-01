package p000X;

/* renamed from: X.9HN */
/* loaded from: classes5.dex */
public final class C9HN extends C0JW {
    public static final AnonymousClass289 A02 = new AnonymousClass289(C9HN.class, null);
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HN) {
                C9HN c9hn = (C9HN) obj;
                if (!C24750yX.areEqual(this.A00, c9hn.A00) || !C24750yX.areEqual(this.A01, c9hn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }
}

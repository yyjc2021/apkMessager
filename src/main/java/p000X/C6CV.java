package p000X;

/* renamed from: X.6CV */
/* loaded from: classes4.dex */
public final class C6CV extends C0JW {
    public static final C6CV A02 = new C6CV(null, null);
    public final String A00;
    public final String A01;

    public C6CV(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6CV) {
                C6CV c6cv = (C6CV) obj;
                if (!C24750yX.areEqual(this.A00, c6cv.A00) || !C24750yX.areEqual(this.A01, c6cv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A00) * 31) + AbstractC93734aB.A04(this.A01);
    }
}

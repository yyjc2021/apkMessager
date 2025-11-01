package p000X;

/* renamed from: X.0KS, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0KS {
    public int A00 = -1;
    public final int A01;
    public final Class A02;
    public final String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C0KS c0ks = (C0KS) obj;
                if (!C24750yX.areEqual(this.A03, c0ks.A03) || !C24750yX.areEqual(A00(), c0ks.A00()) || this.A01 != c0ks.A01 || this.A00 != c0ks.A00) {
                }
            }
            return false;
        }
        return true;
    }

    private final String A00() {
        Class cls = this.A02;
        if (C24750yX.areEqual(cls, String.class)) {
            return "String";
        }
        if (C24750yX.areEqual(cls, Integer.class)) {
            return "Int";
        }
        if (C24750yX.areEqual(cls, Long.class)) {
            return "Long";
        }
        throw AnonymousClass002.A05(cls, "Unsupported type: ", AnonymousClass001.A0k());
    }

    public int hashCode() {
        return (((((this.A03.hashCode() * 17) + A00().hashCode()) * 17) + this.A01) * 17) + this.A00;
    }

    public C0KS(Class cls, String str, int i) {
        this.A03 = str;
        this.A02 = cls;
        this.A01 = i;
    }
}

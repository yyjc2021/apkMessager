package p000X;

/* loaded from: classes9.dex */
public final class N1c {
    public final Class A00;

    public N1c(Class cls) {
        this.A00 = cls;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof N1c) {
                    String canonicalName = this.A00.getCanonicalName();
                    String canonicalName2 = ((N1c) obj).A00.getCanonicalName();
                    if (canonicalName == null || !canonicalName.equals(canonicalName2)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Class cls = this.A00;
        if (cls.getCanonicalName() == null) {
            return 0;
        }
        return cls.getCanonicalName().hashCode();
    }
}

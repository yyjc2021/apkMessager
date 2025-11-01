package p000X;

/* loaded from: classes6.dex */
public abstract class CXs {
    public String A00;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CXs) {
            return C24750yX.areEqual(this.A00, ((CXs) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}

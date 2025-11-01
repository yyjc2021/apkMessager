package p000X;

/* renamed from: X.CXq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26190CXq {
    public String A00;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC26190CXq) {
            return C24750yX.areEqual(this.A00, ((AbstractC26190CXq) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}

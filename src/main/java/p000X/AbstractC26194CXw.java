package p000X;

/* renamed from: X.CXw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26194CXw {
    public String A00;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC26194CXw) {
            return C24750yX.areEqual(this.A00, ((AbstractC26194CXw) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}

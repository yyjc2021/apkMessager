package p000X;

/* loaded from: classes6.dex */
public final class BVL extends C0JW implements E6V {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BVL) && C24750yX.areEqual(this.A00, ((BVL) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}

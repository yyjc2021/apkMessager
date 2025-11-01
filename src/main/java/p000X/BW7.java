package p000X;

/* loaded from: classes6.dex */
public final class BW7 extends C0JW implements E8Y {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BW7) && C24750yX.areEqual(this.A00, ((BW7) obj).A00));
    }

    @Override // p000X.E8Y
    public String getId() {
        return this.A01;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}

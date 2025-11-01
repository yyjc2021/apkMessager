package p000X;

/* loaded from: classes6.dex */
public final class BUp extends C0JW implements E66 {
    public final String A00;

    public BUp(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BUp) && C24750yX.areEqual(this.A00, ((BUp) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}

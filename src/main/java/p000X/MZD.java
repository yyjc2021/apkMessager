package p000X;

/* loaded from: classes9.dex */
public final class MZD {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MZD) && this.A00 == ((MZD) obj).A00);
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A00) + AbstractC56782gY.A00();
    }

    public String toString() {
        return AbstractC10760Rg.A1B("ViewState(isUserInputEnabled=", ", hasLoginStarted=", this.A00, false);
    }
}

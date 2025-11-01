package p000X;

/* renamed from: X.7TP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TP {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7TP) {
                C7TP c7tp = (C7TP) obj;
                if (!C24750yX.areEqual(this.A00, c7tp.A00) || !C24750yX.areEqual(this.A01, c7tp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        return AbstractC10760Rg.A0y("ThreadSurfingPrompt(id=", this.A00, ", prompt=", this.A01, ')');
    }
}

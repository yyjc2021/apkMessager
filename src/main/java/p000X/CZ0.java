package p000X;

/* loaded from: classes6.dex */
public final class CZ0 {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ0) {
                CZ0 cz0 = (CZ0) obj;
                if (!C24750yX.areEqual(this.A01, cz0.A01) || !C24750yX.areEqual(this.A00, cz0.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        return AbstractC10760Rg.A0y("InstructionPreset(pillText=", this.A01, ", instructionText=", this.A00, ')');
    }
}

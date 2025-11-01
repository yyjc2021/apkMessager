package p000X;

/* loaded from: classes6.dex */
public final class D5R {
    public final String A00;
    public final String A01;

    public D5R(String str, String str2) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5R) {
                D5R d5r = (D5R) obj;
                if (!C24750yX.areEqual(this.A00, d5r.A00) || !C24750yX.areEqual(this.A01, d5r.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("MetaAiInstructionData(instruction=", this.A00, ", responseLength=", this.A01, ')');
    }

    public D5R() {
        this("", null);
    }
}

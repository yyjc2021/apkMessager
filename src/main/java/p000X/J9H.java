package p000X;

/* loaded from: classes8.dex */
public final class J9H {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9H) {
                J9H j9h = (J9H) obj;
                if (!C24750yX.areEqual(this.A01, j9h.A01) || !C24750yX.areEqual(this.A00, j9h.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC93734aB.A03(this.A01) * 31) + AbstractC93734aB.A04(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A14("AiLookupLoggerConfig(referrerSessionId=", this.A01, ", trackingId=", null, ", qplJoinId=", this.A00, ')');
    }
}

package p000X;

/* renamed from: X.7Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157277Ze {
    public String A01 = null;
    public String A02 = null;
    public String A00 = null;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C157277Ze) {
                C157277Ze c157277Ze = (C157277Ze) obj;
                if (!C24750yX.areEqual(this.A01, c157277Ze.A01) || !C24750yX.areEqual(this.A02, c157277Ze.A02) || !C24750yX.areEqual(this.A00, c157277Ze.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.A01) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A14("EngagementData(signalType=", this.A01, ", videoId=", this.A02, ", eventStartTime=", this.A00, ')');
    }
}

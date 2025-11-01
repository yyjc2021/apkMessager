package p000X;

/* loaded from: classes8.dex */
public final class J9J {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9J) {
                J9J j9j = (J9J) obj;
                if (!C24750yX.areEqual(this.A00, j9j.A00) || !C24750yX.areEqual(this.A01, j9j.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A00) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        return AbstractC36439HSu.A0s("MsgrMessagingData(botId=", this.A00, ", threadId=", this.A01);
    }
}

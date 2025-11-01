package p000X;

/* renamed from: X.CYx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26216CYx {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26216CYx) {
                C26216CYx c26216CYx = (C26216CYx) obj;
                if (!C24750yX.areEqual(this.A00, c26216CYx.A00) || !C24750yX.areEqual(this.A01, c26216CYx.A01)) {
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
        return AbstractC10760Rg.A0y("BotParticipantProfile(botId=", this.A00, ", botName=", this.A01, ')');
    }
}

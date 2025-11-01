package p000X;

import java.util.List;

/* renamed from: X.MZb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46981MZb {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46981MZb) {
                C46981MZb c46981MZb = (C46981MZb) obj;
                if (!C24750yX.areEqual(this.A05, c46981MZb.A05) || !C24750yX.areEqual(this.A03, c46981MZb.A03) || !C24750yX.areEqual(this.A02, c46981MZb.A02) || !C24750yX.areEqual(this.A04, c46981MZb.A04) || !C24750yX.areEqual(this.A06, c46981MZb.A06) || this.A00 != c46981MZb.A00 || !C24750yX.areEqual(this.A01, c46981MZb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A06, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A05))))) + this.A00) * 31) + C18P.A05(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AuthTicketFromServer(id=");
        sbA0k.append(this.A05);
        sbA0k.append(", authenticationTicketStatus=");
        sbA0k.append(this.A03);
        sbA0k.append(", authTicketType=");
        sbA0k.append(this.A02);
        sbA0k.append(", fingerPrint=");
        sbA0k.append(this.A04);
        sbA0k.append(", authTicketCapabilities=");
        sbA0k.append(this.A06);
        sbA0k.append(", ttl=");
        sbA0k.append(this.A00);
        sbA0k.append(", associatedCredentialId=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}

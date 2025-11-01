package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes10.dex */
public final class P1G extends C0JW {
    public final long A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final long A04;
    public final long A05;
    public final String A06;
    public final String A07;

    public P1G(Integer num, Integer num2, String str, String str2, String str3, long j, long j2, long j3) {
        C24750yX.A0G(num, 6);
        this.A03 = str;
        this.A07 = str2;
        this.A06 = str3;
        this.A04 = j;
        this.A05 = j2;
        this.A02 = num;
        this.A01 = num2;
        this.A00 = j3;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "LATEST_CHAIN_UPDATED_LONG_B4_INVISIBLE";
            case 2:
                return "NON_LATEST_CHAIN_UPDATED_LONG_B4_INVISIBLE";
            case 3:
                return "LATEST_CHAIN";
            default:
                return "MODULE_MATCH";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P1G) {
                P1G p1g = (P1G) obj;
                if (!C24750yX.areEqual(this.A03, p1g.A03) || !C24750yX.areEqual(this.A07, p1g.A07) || !C24750yX.areEqual(this.A06, p1g.A06) || this.A04 != p1g.A04 || this.A05 != p1g.A05 || this.A02 != p1g.A02 || !C24750yX.areEqual(this.A01, p1g.A01) || this.A00 != p1g.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A05, AnonymousClass002.A01(this.A04, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, C18P.A05(this.A03) * 31))));
        Integer num = this.A02;
        return AnonymousClass002.A02(this.A00, (AbstractC36440HSv.A0A(num, A00(num), iA01) + AbstractC93734aB.A02(this.A01)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MerlinManagedNavChain(navChain=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC44809L6o.A00(175));
        sbA0k.append(this.A07);
        sbA0k.append(", moduleClass=");
        sbA0k.append(this.A06);
        sbA0k.append(", navChainUpdatedTs=");
        sbA0k.append(this.A04);
        sbA0k.append(", nextChainUpdatedTs=");
        sbA0k.append(this.A05);
        sbA0k.append(", reasonToSelect=");
        Integer num = this.A02;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(", index=");
        sbA0k.append(this.A01);
        sbA0k.append(", overlappedDuration=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}

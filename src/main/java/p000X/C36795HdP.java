package p000X;

import java.util.Map;

/* renamed from: X.HdP */
/* loaded from: classes8.dex */
public final class C36795HdP extends AbstractC36793HdN {
    public final HYD A00;
    public final LDG A01;
    public final Map A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36795HdP(HYD hyd, LDG ldg) {
        super(ldg);
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 2);
        this.A00 = hyd;
        this.A02 = c08540FuA0E;
        this.A01 = ldg;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36795HdP) {
                C36795HdP c36795HdP = (C36795HdP) obj;
                if (!C24750yX.areEqual(this.A00, c36795HdP.A00) || !C24750yX.areEqual(this.A02, c36795HdP.A02) || !C24750yX.areEqual(this.A01, c36795HdP.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(data=");
        sbA0k.append(this.A00);
        sbA0k.append(", externalVariables=");
        sbA0k.append(this.A02);
        sbA0k.append(", fetchSummaryData=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

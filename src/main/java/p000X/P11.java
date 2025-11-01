package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class P11 extends C0JW {
    public C23946BRx A00;
    public P1G A01;
    public List A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P11) {
                P11 p11 = (P11) obj;
                if (!C24750yX.areEqual(this.A01, p11.A01) || !C24750yX.areEqual(this.A00, p11.A00) || !C24750yX.areEqual(this.A02, p11.A02) || this.A03 != p11.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, AnonymousClass001.A00(this.A01) * 31)) + AbstractC56782gY.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MerlinManagedNavChainData(managedNavChain=");
        sbA0k.append(this.A01);
        sbA0k.append(", request=");
        sbA0k.append(this.A00);
        sbA0k.append(", chains=");
        sbA0k.append(this.A02);
        sbA0k.append(", toLogDebugData=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}

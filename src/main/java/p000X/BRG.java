package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRG extends C0JW {
    public int A00;
    public Boolean A01;
    public Boolean A02;
    public Boolean A03;
    public String A04;
    public String A05;
    public List A06;

    public static BRG A00(BRG brg, List list) {
        String str = brg.A05;
        String str2 = brg.A04;
        Boolean bool = brg.A02;
        int i = brg.A00;
        Boolean bool2 = brg.A03;
        Boolean bool3 = brg.A01;
        C24750yX.A0G(str, 0);
        BRG brg2 = new BRG();
        brg2.A05 = str;
        brg2.A04 = str2;
        brg2.A02 = bool;
        brg2.A00 = i;
        brg2.A03 = bool2;
        brg2.A01 = bool3;
        brg2.A06 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return brg2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRG) {
                BRG brg = (BRG) obj;
                if (!C24750yX.areEqual(this.A05, brg.A05) || !C24750yX.areEqual(this.A04, brg.A04) || !C24750yX.areEqual(this.A02, brg.A02) || this.A00 != brg.A00 || !C24750yX.areEqual(this.A03, brg.A03) || !C24750yX.areEqual(this.A01, brg.A01) || !C24750yX.areEqual(this.A06, brg.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A06, (((((((((AbstractC93734aB.A03(this.A05) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01)) * 31);
    }
}

package p000X;

import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BSU extends C0JW {
    public Integer A00;
    public String A01;
    public List A02;
    public List A03;
    public List A04;
    public Set A05;
    public boolean A06;

    public BSU() {
        Integer num = C0RG.A01;
        C18170lm c18170lm = C18170lm.A00;
        C17700kr c17700kr = C17700kr.A00;
        AbstractC22361AkM.A0y(3, num, c18170lm, c17700kr);
        this.A01 = null;
        this.A06 = false;
        this.A00 = num;
        this.A05 = c18170lm;
        this.A04 = c17700kr;
        this.A02 = c17700kr;
        this.A03 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static BSU A00(BSU bsu, Integer num, String str, Set set, boolean z) {
        return A01(num, str, bsu.A04, bsu.A02, bsu.A03, set, z);
    }

    public static final BSU A01(Integer num, String str, List list, List list2, List list3, Set set, boolean z) {
        AbstractC22363AkO.A1V(num, set, list, list2, list3);
        BSU bsu = new BSU();
        bsu.A01 = str;
        bsu.A06 = z;
        bsu.A00 = num;
        bsu.A05 = set;
        bsu.A04 = list;
        bsu.A02 = list2;
        bsu.A03 = list3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bsu;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSU) {
                BSU bsu = (BSU) obj;
                if (!C24750yX.areEqual(this.A01, bsu.A01) || this.A06 != bsu.A06 || this.A00 != bsu.A00 || !C24750yX.areEqual(this.A05, bsu.A05) || !C24750yX.areEqual(this.A04, bsu.A04) || !C24750yX.areEqual(this.A02, bsu.A02) || !C24750yX.areEqual(this.A03, bsu.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA01 = AbstractC56782gY.A01(C18P.A05(this.A01) * 31, this.A06);
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "LAST_DETAIL_MODE";
                break;
            case 2:
                str = "ALL_DETAILS_MODE";
                break;
            case 3:
                str = "MEMORY_DELETION_IN_PROGRESS_MODE";
                break;
            default:
                str = "LOADING_MODE";
                break;
        }
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, AbstractC93754aD.A05(str, iIntValue, iA01)))));
    }
}

package p000X;

import android.view.View;
import java.util.List;

/* loaded from: classes6.dex */
public final class BTB extends C0JW {

    /* renamed from: $t */
    public final int f1104$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTB(int i) {
        this(null, 63, false);
        this.f1104$t = i;
    }

    public static /* synthetic */ BTB A00(BTB btb, CJV cjv, EAW eaw, String str, String str2, List list, int i) {
        String str3 = str2;
        CJV cjv2 = cjv;
        String str4 = str;
        List list2 = list;
        EAW eaw2 = eaw;
        if ((i & 1) != 0) {
            eaw2 = (EAW) btb.A01;
        }
        if ((i & 2) != 0) {
            list2 = (List) btb.A02;
        }
        if ((i & 4) != 0) {
            str4 = btb.A03;
        }
        if ((i & 8) != 0) {
            cjv2 = (CJV) btb.A00;
        }
        boolean z = btb.A05;
        if ((i & 32) != 0) {
            str3 = btb.A04;
        }
        C24750yX.A0G(eaw2, 0);
        C18Q.A0W(list2, str4, cjv2);
        C24750yX.A0G(str3, 5);
        return new BTB(cjv2, eaw2, str4, str3, list2, z);
    }

    public boolean equals(Object obj) {
        switch (this.f1104$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTB)) {
                    return false;
                }
                BTB btb = (BTB) obj;
                return btb.f1104$t == 0 && C24750yX.areEqual(this.A04, btb.A04) && this.A02 == btb.A02 && C24750yX.areEqual(this.A03, btb.A03) && C24750yX.areEqual(this.A01, btb.A01) && this.A00 == btb.A00 && this.A05 == btb.A05;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTB)) {
                    return false;
                }
                BTB btb2 = (BTB) obj;
                return btb2.f1104$t == 1 && C24750yX.areEqual(this.A01, btb2.A01) && C24750yX.areEqual(this.A02, btb2.A02) && C24750yX.areEqual(this.A03, btb2.A03) && this.A00 == btb2.A00 && this.A05 == btb2.A05 && C24750yX.areEqual(this.A04, btb2.A04);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA01;
        int iHashCode;
        String str;
        int iA04;
        switch (this.f1104$t) {
            case 0:
                int iA03 = AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A04))));
                Number number = (Number) this.A00;
                if (number == null) {
                    iA04 = 0;
                } else {
                    int iIntValue = number.intValue();
                    switch (iIntValue) {
                        case 1:
                            str = "PRIMARY_DARK";
                            break;
                        case 2:
                            str = "PRIMARY_LIGHT";
                            break;
                        default:
                            str = "ICON";
                            break;
                    }
                    iA04 = AbstractC22353AkE.A04(str, iIntValue);
                }
                iA01 = (iA03 + iA04) * 31;
                iHashCode = AbstractC56782gY.A02(this.A05);
                break;
            case 1:
                iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A02, C18N.A06(this.A01)))), this.A05);
                iHashCode = this.A04.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iA01 + iHashCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BTB(View.OnClickListener onClickListener, EnumC34141dR enumC34141dR, Integer num, String str, String str2, int i, boolean z) {
        boolean z2 = z;
        Integer num2 = num;
        this.f1104$t = 0;
        this(onClickListener, enumC34141dR, (i & 16) != 0 ? C0RG.A00 : num2, str, str2, (i & 32) != 0 ? false : z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BTB(List list, int i, boolean z) {
        boolean z2 = z;
        List list2 = list;
        this.f1104$t = 1;
        this(CJV.A02, COD.A08, "", "", (i & 2) != 0 ? C17700kr.A00 : list2, (i & 16) != 0 ? false : z2);
    }

    public BTB(View.OnClickListener onClickListener, EnumC34141dR enumC34141dR, Integer num, String str, String str2, boolean z) {
        this.f1104$t = 0;
        this.A04 = str;
        this.A02 = enumC34141dR;
        this.A03 = str2;
        this.A01 = onClickListener;
        this.A00 = num;
        this.A05 = z;
    }

    public BTB(CJV cjv, EAW eaw, String str, String str2, List list, boolean z) {
        this.f1104$t = 1;
        C24750yX.A0G(list, 2);
        this.A01 = eaw;
        this.A02 = list;
        this.A03 = str;
        this.A00 = cjv;
        this.A05 = z;
        this.A04 = str2;
    }
}

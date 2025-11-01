package p000X;

import android.view.View;
import java.util.List;

/* loaded from: classes6.dex */
public final class BRK extends C0JW {
    public final View.OnClickListener A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final boolean A07;

    public BRK(View.OnClickListener onClickListener, Integer num, Integer num2, String str, String str2, String str3, List list, boolean z) {
        C18P.A1J(num, list);
        this.A02 = num;
        this.A05 = str;
        this.A06 = list;
        this.A01 = num2;
        this.A03 = str2;
        this.A04 = str3;
        this.A00 = onClickListener;
        this.A07 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRK) {
                BRK brk = (BRK) obj;
                if (this.A02 != brk.A02 || !C24750yX.areEqual(this.A05, brk.A05) || !C24750yX.areEqual(this.A06, brk.A06) || this.A01 != brk.A01 || !C24750yX.areEqual(this.A03, brk.A03) || !C24750yX.areEqual(this.A04, brk.A04) || !C24750yX.areEqual(this.A00, brk.A00) || this.A07 != brk.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A02;
        int iA03 = AnonymousClass002.A03(this.A06, ((C18Q.A03(num, AbstractC51330Oqj.A00(num)) * 31) + C18P.A05(this.A05)) * 31);
        int iIntValue = this.A01.intValue();
        return AbstractC93734aB.A00((((((AbstractC93754aD.A05(1 != iIntValue ? "LOADING" : "LOADED", iIntValue, iA03) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A02(this.A00)) * 31, this.A07);
    }
}

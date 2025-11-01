package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IYH extends AbstractC40273J7s {
    public final User A00;
    public final ImmutableList A01;
    public final Integer A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public IYH(User user, String str, boolean z) {
        String str2 = user.A17;
        String strA06 = user.A06();
        Integer num = C0RG.A01;
        String str3 = z ? user.A0a.displayName : str;
        String str4 = z ? str : user.A0a.displayName;
        Integer num2 = C0RG.A00;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) EnumC39796Iv3.A02, (Object) EnumC39796Iv3.A03);
        C18O.A1O(str2, 4, num);
        AbstractC93744aC.A1L(num2, 9, immutableListM412of);
        this.A00 = user;
        this.A06 = str;
        this.A09 = z;
        this.A04 = str2;
        this.A05 = strA06;
        this.A03 = num;
        this.A08 = str3;
        this.A07 = str4;
        this.A02 = num2;
        this.A01 = immutableListM412of;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IYH) {
                IYH iyh = (IYH) obj;
                if (!C24750yX.areEqual(this.A00, iyh.A00) || !C24750yX.areEqual(this.A06, iyh.A06) || this.A09 != iyh.A09 || !C24750yX.areEqual(this.A04, iyh.A04) || !C24750yX.areEqual(this.A05, iyh.A05) || this.A03 != iyh.A03 || !C24750yX.areEqual(this.A08, iyh.A08) || !C24750yX.areEqual(this.A07, iyh.A07) || this.A02 != iyh.A02 || !C24750yX.areEqual(this.A01, iyh.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A04, AbstractC56782gY.A01((C18N.A06(this.A00) + C18P.A05(this.A06)) * 31, this.A09)) + C18P.A05(this.A05)) * 31;
        Integer num = this.A03;
        return C18N.A07(this.A01, (((((AbstractC36440HSv.A0A(num, AbstractC133786Qd.A01(num), iA04) + C18P.A05(this.A08)) * 31) + AbstractC93734aB.A04(this.A07)) * 31) + AbstractC157317Zn.A00(this.A02)) * 31);
    }
}

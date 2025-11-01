package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class ELN {
    public ELL A00;
    public int A01 = -1;
    public int A02 = -1;
    public FL5 A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public final void A00(FbUserSession fbUserSession) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        ELL ell = this.A00;
        if (ell == null || !this.A08) {
            return;
        }
        FL5 fl5 = this.A03;
        if (fl5 == null) {
            str = "surface";
        } else {
            int i = this.A01;
            int i2 = this.A02;
            Integer num = this.A04;
            if (num == null) {
                str = "action";
            } else {
                String str2 = this.A05;
                if (str2 == null) {
                    str = "contentId";
                } else {
                    String str3 = this.A06;
                    if (str3 != null) {
                        ell.A03(fl5, num, str2, str3, this.A07, i, i2);
                        this.A08 = false;
                        return;
                    }
                    str = "contentOwnerId";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A01(FL5 fl5, Integer num, String str, String str2, String str3, int i, int i2) {
        AbstractC22361AkM.A0y(3, num, str, str2);
        this.A03 = fl5;
        this.A01 = i;
        this.A02 = i2;
        this.A05 = str;
        this.A04 = num;
        this.A06 = str2;
        this.A07 = str3;
        this.A08 = true;
    }
}

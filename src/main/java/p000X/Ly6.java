package p000X;

import com.facebook.common.locale.Country;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class Ly6 extends NPb {
    public C49766Nxu A00;
    public C49767Nxv A01;
    public C59130Tii A02;

    private boolean A00(Country country, String str) {
        if (!A0C(country, VerifyField.ADDRESS)) {
            return true;
        }
        C59130Tii c59130Tii = this.A02;
        c59130Tii.A00 = country;
        if (AbstractC29281Ij.A0A(str)) {
            return false;
        }
        if (Country.A01.equals(c59130Tii.A00)) {
            return C59130Tii.A02.contains(str);
        }
        return true;
    }

    @Override // p000X.NPb
    public void A0A(Integer num, String str) {
        LTH lth;
        Integer num2;
        int iIntValue = num.intValue();
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                if (iIntValue != 6) {
                    super.A0A(num, str);
                    return;
                }
                this.A03.A1d();
                if (!AbstractC29281Ij.A0A(str)) {
                    NPb.A03(this.A03, C0RG.A0u);
                }
                lth = this.A03;
                num2 = C0RG.A0u;
            }
            lth.A1i(num2);
        }
        this.A03.A1d();
        if (!AbstractC29281Ij.A0A(str)) {
            NPb.A03(this.A03, C0RG.A0Y);
        }
        this.A03.A1i(C0RG.A0Y);
        this.A03.A1d();
        if (!AbstractC29281Ij.A0A(str)) {
            NPb.A03(this.A03, C0RG.A0j);
        }
        lth = this.A03;
        num2 = C0RG.A0j;
        lth.A1i(num2);
    }

    @Override // p000X.NPb
    public boolean A0C(Country country, VerifyField verifyField) {
        boolean zA0C = super.A0C(country, verifyField);
        FbPaymentCard fbPaymentCard = CardFormParams.A01(this).fbPaymentCard;
        if (fbPaymentCard == null) {
            return zA0C;
        }
        ImmutableList immutableListBN0 = fbPaymentCard.BN0();
        return immutableListBN0 != null && immutableListBN0.contains(VerifyField.ADDRESS);
    }

    @Override // p000X.NPb
    public boolean A0E(Country country, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (!super.A0E(country, str, str2, str3, str4, str5, str6, str7, str8)) {
            return false;
        }
        VerifyField verifyField = VerifyField.ADDRESS;
        if (!A0C(country, verifyField) || AbstractC44810L6p.A1U(str5)) {
            return (!A0C(country, verifyField) || AbstractC44810L6p.A1U(str6)) && A00(country, str7);
        }
        return false;
    }

    @Override // p000X.NPb
    public boolean A0F(Country country, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Integer num;
        String strAmg;
        LTH lth;
        boolean z;
        if (super.A0F(country, str, str2, str3, str4, str5, str6, str7, str8)) {
            VerifyField verifyField = VerifyField.ADDRESS;
            if (A0C(country, verifyField) && !AbstractC44810L6p.A1U(str5)) {
                LTH lth2 = this.A03;
                num = C0RG.A0Y;
                lth2.A1g(num);
                boolean zA1U = !A0C(country, verifyField) ? true : AbstractC44810L6p.A1U(str5);
                strAmg = null;
                lth = this.A03;
                if (!zA1U) {
                    strAmg = this.A01.Amg(null);
                    z = false;
                }
                z = true;
            } else if (A0C(country, verifyField) && !AbstractC44810L6p.A1U(str6)) {
                LTH lth3 = this.A03;
                num = C0RG.A0j;
                lth3.A1g(num);
                boolean zA1U2 = !A0C(country, verifyField) ? true : AbstractC44810L6p.A1U(str6);
                strAmg = null;
                lth = this.A03;
                if (!zA1U2) {
                    strAmg = this.A00.Amg(null);
                    z = false;
                }
                z = true;
            } else {
                if (A00(country, str7)) {
                    return true;
                }
                LTH lth4 = this.A03;
                num = C0RG.A0u;
                lth4.A1g(num);
                boolean zA00 = A00(country, str7);
                strAmg = null;
                lth = this.A03;
                if (!zA00) {
                    strAmg = this.A02.Amg(null);
                    z = false;
                }
                z = true;
            }
            lth.A1j(num, strAmg, z);
        }
        return false;
    }
}

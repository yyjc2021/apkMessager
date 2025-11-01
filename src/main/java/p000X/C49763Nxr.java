package p000X;

import com.facebook.payments.paymentmethods.model.FbPaymentCardType;

/* renamed from: X.Nxr */
/* loaded from: classes9.dex */
public final class C49763Nxr implements InterfaceC50522OWq {
    public C46842MSk A00;

    public static boolean A00(FbPaymentCardType fbPaymentCardType, String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return false;
        }
        C24750yX.A0G(str, 0);
        if (AbstractC44812L6r.A15(str, "[^\\d+]").length() != fbPaymentCardType.mPaymentCardType.cardLength) {
            return false;
        }
        String strA15 = AbstractC44812L6r.A15(str, "[^\\d+]");
        int length = strA15.length();
        int iA03 = 0;
        for (int i = 0; i < length; i++) {
            iA03 += AbstractC44815L6u.A03(length, i, strA15);
        }
        return iA03 % 10 == 0;
    }

    @Override // p000X.InterfaceC50522OWq
    public String Amg(OUY ouy) {
        throw AnonymousClass001.A0R("getCardFormParams");
    }

    @Override // p000X.InterfaceC50522OWq
    public boolean BYP(OUY ouy) {
        throw AnonymousClass001.A0R("getInputText");
    }
}

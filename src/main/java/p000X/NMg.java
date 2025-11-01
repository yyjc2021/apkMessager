package p000X;

import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public abstract class NMg {
    public static final FbPaymentCardType A00(NewCreditCardOption newCreditCardOption, String str) {
        if (newCreditCardOption == null) {
            return A02(str);
        }
        ImmutableList<FbPaymentCardType> immutableList = newCreditCardOption.mAvailableFbPaymentCardTypes;
        C24750yX.A0C(immutableList);
        if (str == null || str.length() == 0) {
            return FbPaymentCardType.A06;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            builderA0x.add((Object) ((FbPaymentCardType) c4ggA0e.next()).mPaymentCardType);
        }
        return A01(C1C4.A01(builderA0x), AbstractC44812L6r.A15(str, "[^\\d+]"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0034, code lost:
    
        if (r2.mPaymentCardType == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FbPaymentCardType A01(ImmutableList immutableList, String str) {
        if (str != null && str.length() != 0) {
            MIA miaA01 = NKW.A01(AbstractC44812L6r.A15(str, "[^\\d+]"), immutableList);
            FbPaymentCardType fbPaymentCardType = FbPaymentCardType.A07;
            if (fbPaymentCardType.mPaymentCardType != miaA01) {
                fbPaymentCardType = FbPaymentCardType.A04;
                if (fbPaymentCardType.mPaymentCardType != miaA01) {
                    fbPaymentCardType = FbPaymentCardType.A01;
                    if (fbPaymentCardType.mPaymentCardType != miaA01) {
                        fbPaymentCardType = FbPaymentCardType.A03;
                        if (fbPaymentCardType.mPaymentCardType != miaA01) {
                            fbPaymentCardType = FbPaymentCardType.A02;
                            if (fbPaymentCardType.mPaymentCardType != miaA01) {
                                fbPaymentCardType = FbPaymentCardType.A05;
                            }
                        }
                    }
                }
            }
            return fbPaymentCardType;
        }
        return FbPaymentCardType.A06;
    }

    public static final FbPaymentCardType A02(String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        for (FbPaymentCardType fbPaymentCardType : FbPaymentCardType.values()) {
            if (fbPaymentCardType != FbPaymentCardType.A06) {
                builderA0x.add((Object) fbPaymentCardType.mPaymentCardType);
            }
        }
        return A01(C1C4.A01(builderA0x), str);
    }

    public static final String A03(int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (int i2 = 0; i2 < i; i2++) {
            sbA0k.append("\u2022");
        }
        return C24750yX.A03(sbA0k);
    }
}

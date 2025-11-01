package p000X;

import com.fbpay.hub.contactinfo.address.api.FBPayAddress;
import com.fbpay.hub.paymentmethods.api.FbPayCreditCard;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentMethod;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Mhl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47416Mhl {
    public static final W3CCardDetail A00(FbPayPaymentMethod fbPayPaymentMethod) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C24750yX.A0G(fbPayPaymentMethod, 0);
        FbPayCreditCard fbPayCreditCard = fbPayPaymentMethod.A03;
        C24750yX.A0F(fbPayCreditCard);
        String str6 = fbPayCreditCard.A06;
        FBPayAddress fBPayAddress = fbPayCreditCard.A00;
        if (fBPayAddress != null) {
            str = fBPayAddress.A07;
            str2 = fBPayAddress.A08;
            str3 = fBPayAddress.A01;
            str4 = fBPayAddress.A06;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        Address address = new Address(str6, str3, fbPayCreditCard.A07, null, str4, str, str2, fbPayCreditCard.A0H);
        NE6 ne6 = new NE6();
        ne6.A0B = fbPayCreditCard.A08;
        ne6.A09 = ECH.A10(null, fbPayPaymentMethod.A01);
        ne6.A07 = fbPayCreditCard.A02.name();
        ne6.A08 = str6;
        String str7 = fbPayCreditCard.A09;
        C24750yX.A0C(str7);
        ne6.A04 = ECG.A0n(str7);
        String str8 = fbPayCreditCard.A0A;
        C24750yX.A0C(str8);
        ne6.A05 = ECG.A0n(str8);
        ne6.A0D = fbPayCreditCard.A0C;
        ImmutableList immutableList = fbPayCreditCard.A03;
        ne6.A01 = immutableList;
        ne6.A00 = address;
        Boolean bool = fbPayCreditCard.A04;
        boolean z = true;
        if (!C18O.A1Y(bool, true) && ((str5 = fbPayCreditCard.A0D) == null || str5.length() == 0)) {
            z = false;
        }
        ne6.A02 = Boolean.valueOf(z);
        CardDetails cardDetails = new CardDetails(ne6);
        Boolean boolA0q = immutableList != null ? AbstractC22353AkE.A0q(immutableList.isEmpty()) : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String str9 = fbPayCreditCard.A0D;
        if (str9 == null) {
            str9 = "";
        }
        C2N6.A07(str9, "latestBoundDevice");
        return new W3CCardDetail(cardDetails, boolA0q, str9, fbPayCreditCard.A0E, fbPayCreditCard.A0F, fbPayCreditCard.A0G, zBooleanValue);
    }
}

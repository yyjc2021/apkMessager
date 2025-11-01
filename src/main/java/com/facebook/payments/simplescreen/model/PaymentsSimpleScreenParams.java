package com.facebook.payments.simplescreen.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class PaymentsSimpleScreenParams implements Parcelable {
    public static volatile PaymentsDecoratorParams A08;
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(50);
    public PaymentsDecoratorParams A00;
    public PaymentsFlowStep A01;
    public PaymentsLoggingSessionData A02;
    public PaymentItemType A03;
    public PayPalBillingAgreement A04;
    public SimpleScreenExtraData A05;
    public Set A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:49:0x001e A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:45:0x000b, B:47:0x0013, B:48:0x001b, B:49:0x001e, B:53:0x002b, B:55:0x0033, B:71:0x00a5, B:56:0x0041, B:58:0x0049, B:59:0x004e, B:61:0x0056, B:62:0x0064, B:64:0x006c, B:65:0x007a, B:67:0x0082, B:68:0x0090, B:70:0x0098, B:72:0x00ab, B:74:0x00b3, B:50:0x0021), top: B:80:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            boolean zA1S = false;
            PaymentItemType paymentItemType = null;
            PaymentsDecoratorParams paymentsDecoratorParams = null;
            PaymentsFlowStep paymentsFlowStep = null;
            PaymentsLoggingSessionData paymentsLoggingSessionData = null;
            PayPalBillingAgreement payPalBillingAgreement = null;
            SimpleScreenExtraData simpleScreenExtraData = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1461237025:
                                if (strA1q.equals("simple_screen_extra_data")) {
                                    simpleScreenExtraData = (SimpleScreenExtraData) AbstractC39481nm.A03(abstractC78133k5, c4mv, SimpleScreenExtraData.class);
                                    str = "simpleScreenExtraData";
                                    C2N6.A07(simpleScreenExtraData, "simpleScreenExtraData");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1370361795:
                                if (!strA1q.equals("hub_titlebar_enable")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1234173781:
                                if (strA1q.equals("payments_flow_step")) {
                                    paymentsFlowStep = (PaymentsFlowStep) AbstractC39481nm.A03(abstractC78133k5, c4mv, PaymentsFlowStep.class);
                                    str = "paymentsFlowStep";
                                    C2N6.A07(paymentsFlowStep, "paymentsFlowStep");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 658759269:
                                if (strA1q.equals("payments_logging_session_data")) {
                                    paymentsLoggingSessionData = (PaymentsLoggingSessionData) AbstractC39481nm.A03(abstractC78133k5, c4mv, PaymentsLoggingSessionData.class);
                                    str = "paymentsLoggingSessionData";
                                    C2N6.A07(paymentsLoggingSessionData, "paymentsLoggingSessionData");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1727793372:
                                if (strA1q.equals("payments_decorator_params")) {
                                    paymentsDecoratorParams = (PaymentsDecoratorParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, PaymentsDecoratorParams.class);
                                    str = "paymentsDecoratorParams";
                                    C2N6.A07(paymentsDecoratorParams, "paymentsDecoratorParams");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1845730797:
                                if (strA1q.equals("payment_item_type")) {
                                    paymentItemType = (PaymentItemType) AbstractC39481nm.A03(abstractC78133k5, c4mv, PaymentItemType.class);
                                    str = "paymentItemType";
                                    C2N6.A07(paymentItemType, "paymentItemType");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1936614138:
                                if (strA1q.equals("paypal_billing_agreement")) {
                                    payPalBillingAgreement = (PayPalBillingAgreement) AbstractC39481nm.A03(abstractC78133k5, c4mv, PayPalBillingAgreement.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PaymentsSimpleScreenParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            PaymentsSimpleScreenParams paymentsSimpleScreenParams = new PaymentsSimpleScreenParams();
            paymentsSimpleScreenParams.A07 = zA1S;
            paymentsSimpleScreenParams.A03 = paymentItemType;
            paymentsSimpleScreenParams.A00 = paymentsDecoratorParams;
            paymentsSimpleScreenParams.A01 = paymentsFlowStep;
            paymentsSimpleScreenParams.A02 = paymentsLoggingSessionData;
            paymentsSimpleScreenParams.A04 = payPalBillingAgreement;
            paymentsSimpleScreenParams.A05 = simpleScreenExtraData;
            paymentsSimpleScreenParams.A06 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return paymentsSimpleScreenParams;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PaymentsSimpleScreenParams paymentsSimpleScreenParams = (PaymentsSimpleScreenParams) obj;
            c4mk.A0m();
            boolean z = paymentsSimpleScreenParams.A07;
            c4mk.A16("hub_titlebar_enable");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsSimpleScreenParams.A03(), "payment_item_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsSimpleScreenParams.A00(), "payments_decorator_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsSimpleScreenParams.A01(), "payments_flow_step");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsSimpleScreenParams.A02(), "payments_logging_session_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsSimpleScreenParams.A04, "paypal_billing_agreement");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsSimpleScreenParams.A04(), "simple_screen_extra_data");
            c4mk.A0j();
        }
    }

    public PaymentsDecoratorParams A00() {
        if (this.A06.contains("paymentsDecoratorParams")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, PaymentsTitleBarStyle.A05, null, null, null, null, true);
                }
            }
        }
        return A08;
    }

    public PaymentsFlowStep A01() {
        if (this.A06.contains("paymentsFlowStep")) {
            return this.A01;
        }
        synchronized (this) {
        }
        return null;
    }

    public PaymentsLoggingSessionData A02() {
        if (this.A06.contains("paymentsLoggingSessionData")) {
            return this.A02;
        }
        synchronized (this) {
        }
        return null;
    }

    public PaymentItemType A03() {
        if (this.A06.contains("paymentItemType")) {
            return this.A03;
        }
        synchronized (this) {
        }
        return null;
    }

    public SimpleScreenExtraData A04() {
        if (this.A06.contains("simpleScreenExtraData")) {
            return this.A05;
        }
        synchronized (this) {
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsSimpleScreenParams) {
                PaymentsSimpleScreenParams paymentsSimpleScreenParams = (PaymentsSimpleScreenParams) obj;
                if (this.A07 != paymentsSimpleScreenParams.A07 || A03() != paymentsSimpleScreenParams.A03() || !C24750yX.areEqual(A00(), paymentsSimpleScreenParams.A00()) || A01() != paymentsSimpleScreenParams.A01() || !C24750yX.areEqual(A02(), paymentsSimpleScreenParams.A02()) || !C24750yX.areEqual(this.A04, paymentsSimpleScreenParams.A04) || !C24750yX.areEqual(A04(), paymentsSimpleScreenParams.A04())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A04(), C2N6.A04(this.A04, C2N6.A04(A02(), (C2N6.A04(A00(), (C2N6.A05(this.A07) * 31) + AbstractC165647oU.A08(A03())) * 31) + ECJ.A01(A01()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A0x(parcel, this.A03);
        C18P.A0w(parcel, this.A00, i);
        C18P.A0x(parcel, this.A01);
        C18P.A0w(parcel, this.A02, i);
        PayPalBillingAgreement payPalBillingAgreement = this.A04;
        if (payPalBillingAgreement == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            payPalBillingAgreement.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A05, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}

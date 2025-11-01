package com.facebook.payments.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.Preconditions;
import p000X.AbstractC47124Mck;
import p000X.AbstractC56225RyY;
import p000X.C18O;
import p000X.ECH;
import p000X.InterfaceC50449OTe;
import p000X.SY0;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PaymentItemTypeDeserializer.class)
/* loaded from: classes11.dex */
public final class PaymentItemType extends Enum implements InterfaceC50449OTe {
    public static final /* synthetic */ PaymentItemType[] A00;
    public static final PaymentItemType A01;
    public static final PaymentItemType A02;
    public static final PaymentItemType A03;
    public static final PaymentItemType A04;
    public static final PaymentItemType A05;
    public static final PaymentItemType A06;
    public static final PaymentItemType A07;
    public static final PaymentItemType A08;
    public static final PaymentItemType A09;
    public static final PaymentItemType A0A;
    public static final PaymentItemType A0B;
    public static final PaymentItemType A0C;
    public static final PaymentItemType A0D;
    public static final PaymentItemType A0E;
    public static final PaymentItemType A0F;
    public static final PaymentItemType A0G;
    public static final PaymentItemType A0H;
    public static final PaymentItemType A0I;
    public static final PaymentItemType A0J;
    public static final PaymentItemType A0K;
    public static final PaymentItemType A0L;
    public static final PaymentItemType A0M;
    public static final PaymentItemType A0N;
    public static final PaymentItemType A0O;
    public static final PaymentItemType A0P;
    public static final PaymentItemType A0Q;
    public static final PaymentItemType A0R;
    public static final PaymentItemType A0S;
    public static final PaymentItemType A0T;
    public static final PaymentItemType A0U;
    public static final PaymentItemType A0V;
    public static final PaymentItemType A0W;
    public final String mValue;

    static {
        PaymentItemType paymentItemTypeA0o = AbstractC56225RyY.A0o("FBPAY_HUB", "fbpay_hub", 0);
        A01 = paymentItemTypeA0o;
        PaymentItemType paymentItemTypeA0o2 = AbstractC56225RyY.A0o("INVOICE", "ads_invoice", 1);
        A02 = paymentItemTypeA0o2;
        PaymentItemType paymentItemTypeA0o3 = AbstractC56225RyY.A0o("MOR_DUMMY_THIRD_PARTY", "mor_dummy_third_party", 2);
        A04 = paymentItemTypeA0o3;
        PaymentItemType paymentItemTypeA0o4 = AbstractC56225RyY.A0o("MOR_NONE", "mor_none", 3);
        A0A = paymentItemTypeA0o4;
        PaymentItemType paymentItemTypeA0o5 = AbstractC56225RyY.A0o("NMOR_MOVIE_TICKETING", "nmor_movie_ticketing", 4);
        A0Q = paymentItemTypeA0o5;
        PaymentItemType paymentItemTypeA0o6 = AbstractC56225RyY.A0o("NMOR_EVENT_TICKETING", "nmor_event_ticketing", 5);
        A0J = paymentItemTypeA0o6;
        PaymentItemType paymentItemTypeA0o7 = AbstractC56225RyY.A0o("MOR_MESSENGER_COMMERCE", "mor_messenger_commerce", 6);
        A09 = paymentItemTypeA0o7;
        PaymentItemType paymentItemTypeA0o8 = AbstractC56225RyY.A0o("MOR_P2P_TRANSFER", "mor_p2p_transfer", 7);
        A0C = paymentItemTypeA0o8;
        PaymentItemType paymentItemTypeA0o9 = AbstractC56225RyY.A0o("MOR_FAN_FUNDING", "mor_fan_funding", 8);
        A05 = paymentItemTypeA0o9;
        PaymentItemType paymentItemTypeA0o10 = AbstractC56225RyY.A0o("MOR_SOTTO", "mor_sotto", 9);
        A0D = paymentItemTypeA0o10;
        PaymentItemType paymentItemTypeA0o11 = AbstractC56225RyY.A0o("MOR_GROUP_SUBSCRIPTION", "mor_group_subscription", 10);
        A07 = paymentItemTypeA0o11;
        PaymentItemType paymentItemTypeA0o12 = AbstractC56225RyY.A0o("MOR_GAME_TIPPING_TOKEN", "mor_game_tipping_token", 11);
        A06 = paymentItemTypeA0o12;
        PaymentItemType paymentItemTypeA0o13 = AbstractC56225RyY.A0o("MOR_INSTANT_GAMES", "mor_instant_games", 12);
        A08 = paymentItemTypeA0o13;
        PaymentItemType paymentItemTypeA0o14 = AbstractC56225RyY.A0o("MOR_OCULUS_CV1", "mor_oculus_cv1", 13);
        A0B = paymentItemTypeA0o14;
        PaymentItemType paymentItemTypeA0o15 = AbstractC56225RyY.A0o("NMOR_BUSINESS_PLATFORM_COMMERCE", "nmor_business_platform_commerce", 14);
        A0F = paymentItemTypeA0o15;
        PaymentItemType paymentItemTypeA0o16 = AbstractC56225RyY.A0o("NMOR_SHIPPING_LABEL", "nmor_shipping_label", 15);
        A0T = paymentItemTypeA0o16;
        PaymentItemType paymentItemTypeA0o17 = AbstractC56225RyY.A0o("NMOR_MESSENGER_PLATFORM", "nmor_messenger_platform", 16);
        A0N = paymentItemTypeA0o17;
        PaymentItemType paymentItemTypeA0o18 = AbstractC56225RyY.A0o("NMOR_MESSENGER_OMNIM", "nmor_messenger_omnim", 17);
        A0M = paymentItemTypeA0o18;
        PaymentItemType paymentItemTypeA0o19 = AbstractC56225RyY.A0o("MESSENGER_PAY_PREFS", "messenger_pay_prefs", 18);
        A03 = paymentItemTypeA0o19;
        PaymentItemType paymentItemTypeA0o20 = AbstractC56225RyY.A0o("NMOR_PAGES_COMMERCE", "nmor_pages_commerce", 19);
        A0R = paymentItemTypeA0o20;
        PaymentItemType paymentItemTypeA0o21 = AbstractC56225RyY.A0o("NMOR_SYNCHRONOUS_COMPONENT_FLOW", "nmor_synchronous_component_flow", 20);
        A0U = paymentItemTypeA0o21;
        PaymentItemType paymentItemTypeA0o22 = AbstractC56225RyY.A0o("NMOR_TIP_JAR", "nmor_tip_jar", 21);
        A0V = paymentItemTypeA0o22;
        PaymentItemType paymentItemTypeA0o23 = AbstractC56225RyY.A0o("NMOR_DONATION_P4P", "nmor_donation_p4p", 22);
        A0I = paymentItemTypeA0o23;
        PaymentItemType paymentItemTypeA0o24 = AbstractC56225RyY.A0o("NMOR_INSTANT_EXPERIENCES", "nmor_instant_experiences", 23);
        A0L = paymentItemTypeA0o24;
        PaymentItemType paymentItemTypeA0o25 = AbstractC56225RyY.A0o("NMOR_MFS", "nmor_mfs", 24);
        A0O = paymentItemTypeA0o25;
        PaymentItemType paymentItemTypeA0o26 = AbstractC56225RyY.A0o("NMOR_MOBILE_TOP_UP", "nmor_mobile_top_up", 25);
        A0P = paymentItemTypeA0o26;
        PaymentItemType paymentItemTypeA0o27 = AbstractC56225RyY.A0o("NMOR_PAGES_SOLUTION", "nmor_pages_solution", 26);
        A0S = paymentItemTypeA0o27;
        PaymentItemType paymentItemTypeA0o28 = AbstractC56225RyY.A0o("PAYMENT_SETTINGS", "payment_settings", 27);
        A0W = paymentItemTypeA0o28;
        PaymentItemType paymentItemTypeA0o29 = AbstractC56225RyY.A0o("NMOR_CHECKOUT_EXPERIENCES", "nmor_checkout_experiences", 28);
        A0H = paymentItemTypeA0o29;
        PaymentItemType paymentItemTypeA0o30 = AbstractC56225RyY.A0o("NMOR_C2C_CHECKOUT_EXPERIENCES", "nmor_c2c_checkout_experiences", 29);
        A0G = paymentItemTypeA0o30;
        PaymentItemType paymentItemTypeA0o31 = AbstractC56225RyY.A0o("NMOR_ADVERTISER_SUBSCRIPTION", "nmor_advertiser_subscription", 30);
        A0E = paymentItemTypeA0o31;
        PaymentItemType paymentItemTypeA0o32 = AbstractC56225RyY.A0o("NMOR_FB_BROWSER_PAY", "fb_browser_payment", 31);
        A0K = paymentItemTypeA0o32;
        PaymentItemType[] paymentItemTypeArr = new PaymentItemType[32];
        ECH.A1X(new PaymentItemType[]{paymentItemTypeA0o28, paymentItemTypeA0o29, paymentItemTypeA0o30, paymentItemTypeA0o31, paymentItemTypeA0o32}, C18O.A1X(new PaymentItemType[]{paymentItemTypeA0o, paymentItemTypeA0o2, paymentItemTypeA0o3, paymentItemTypeA0o4, paymentItemTypeA0o5, paymentItemTypeA0o6, paymentItemTypeA0o7, paymentItemTypeA0o8, paymentItemTypeA0o9, paymentItemTypeA0o10, paymentItemTypeA0o11, paymentItemTypeA0o12, paymentItemTypeA0o13, paymentItemTypeA0o14, paymentItemTypeA0o15, paymentItemTypeA0o16, paymentItemTypeA0o17, paymentItemTypeA0o18, paymentItemTypeA0o19, paymentItemTypeA0o20, paymentItemTypeA0o21, paymentItemTypeA0o22, paymentItemTypeA0o23, paymentItemTypeA0o24, paymentItemTypeA0o25, paymentItemTypeA0o26, paymentItemTypeA0o27}, paymentItemTypeArr) ? 1 : 0, paymentItemTypeArr);
        A00 = paymentItemTypeArr;
    }

    public PaymentItemType(String str, int i, String str2) {
        super(str, i);
        this.mValue = str2;
    }

    @JsonCreator
    public static PaymentItemType forValue(String str) {
        InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(str, values());
        Preconditions.checkNotNull(interfaceC50449OTeA00);
        return (PaymentItemType) interfaceC50449OTeA00;
    }

    public static PaymentItemType valueOf(String str) {
        return (PaymentItemType) Enum.valueOf(PaymentItemType.class, str);
    }

    public static PaymentItemType[] values() {
        return (PaymentItemType[]) A00.clone();
    }

    public SY0 A00() {
        switch (ordinal()) {
            case 2:
                return SY0.A0G;
            case 3:
            case 5:
            case 6:
            case 7:
            case 9:
            case 18:
            case 21:
            case 24:
            case 27:
            default:
                throw C18O.A0W("Not defined for ", this.mValue);
            case 4:
                return SY0.A0I;
            case 8:
                return SY0.A07;
            case 10:
                return SY0.A09;
            case 11:
                return SY0.A08;
            case 12:
                return SY0.A0B;
            case 13:
                return SY0.A0H;
            case 14:
                return SY0.A02;
            case 15:
                return SY0.A0N;
            case 16:
                return SY0.A0D;
            case 17:
                return SY0.A0C;
            case 19:
                return SY0.A0L;
            case 20:
                return SY0.A0O;
            case 22:
                return SY0.A06;
            case 23:
                return SY0.A0A;
            case 25:
                return SY0.A0F;
            case 26:
                return SY0.A0M;
            case 28:
            case 29:
                return SY0.A04;
            case 30:
                return SY0.A01;
            case 31:
                return SY0.A0J;
        }
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }

    @Override // java.lang.Enum
    @JsonValue
    public String toString() {
        return this.mValue;
    }
}

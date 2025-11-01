package p000X;

import com.facebook.payments.model.PaymentItemType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A0G' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes11.dex */
public final class SY0 implements InterfaceC50449OTe {
    public static final /* synthetic */ SY0[] A00;
    public static final SY0 A01;
    public static final SY0 A02;
    public static final SY0 A03;
    public static final SY0 A04;
    public static final SY0 A05;
    public static final SY0 A06;
    public static final SY0 A07;
    public static final SY0 A08;
    public static final SY0 A09;
    public static final SY0 A0A;
    public static final SY0 A0B;
    public static final SY0 A0C;
    public static final SY0 A0D;
    public static final SY0 A0E;
    public static final SY0 A0F;
    public static final SY0 A0G;
    public static final SY0 A0H;
    public static final SY0 A0I;
    public static final SY0 A0J;
    public static final SY0 A0K;
    public static final SY0 A0L;
    public static final SY0 A0M;
    public static final SY0 A0N;
    public static final SY0 A0O;
    public static final SY0 A0P;
    public final PaymentItemType paymentItemType;

    static {
        PaymentItemType paymentItemType = PaymentItemType.A04;
        SY0 sy0 = new SY0(paymentItemType, "MOCK", 0);
        A0G = sy0;
        SY0 sy02 = new SY0(PaymentItemType.A0R, "PAGES_COMMERCE", 1);
        A0L = sy02;
        SY0 sy03 = new SY0(PaymentItemType.A0C, "P2P", 2);
        A0K = sy03;
        SY0 sy04 = new SY0(PaymentItemType.A0I, "DONATION_P4P", 3);
        A06 = sy04;
        SY0 sy05 = new SY0(paymentItemType, "DEBUG", 4);
        A05 = sy05;
        SY0 sy06 = new SY0(PaymentItemType.A0L, "INSTANT_EXPERIENCES", 5);
        A0A = sy06;
        SY0 sy07 = new SY0(PaymentItemType.A0F, "BUSINESS_PLATFORM_COMMERCE", 6);
        A02 = sy07;
        SY0 sy08 = new SY0(PaymentItemType.A0T, "SHIPPING_LABEL", 7);
        A0N = sy08;
        SY0 sy09 = new SY0(PaymentItemType.A0M, "MESSENGER_OMNIM", 8);
        A0C = sy09;
        SY0 sy010 = new SY0(PaymentItemType.A0N, "MESSENGER_PLATFORM", 9);
        A0D = sy010;
        SY0 sy011 = new SY0(PaymentItemType.A0U, "SYNCHRONOUS_COMPONENT_FLOW", 10);
        A0O = sy011;
        SY0 sy012 = new SY0(PaymentItemType.A0O, "MFS", 11);
        A0E = sy012;
        SY0 sy013 = new SY0(PaymentItemType.A0P, "MOBILE_TOP_UP", 12);
        A0F = sy013;
        SY0 sy014 = new SY0(PaymentItemType.A0S, "PAGES_SOLUTION", 13);
        A0M = sy014;
        SY0 sy015 = new SY0(PaymentItemType.A0H, "CHECKOUT_EXPERIENCES", 14);
        A04 = sy015;
        SY0 sy016 = new SY0(PaymentItemType.A0G, "C2C_CHECKOUT_EXPERIENCES", 15);
        A03 = sy016;
        SY0 sy017 = new SY0(PaymentItemType.A0Q, "MOVIE_TICKETING", 16);
        A0I = sy017;
        SY0 sy018 = new SY0(PaymentItemType.A05, "FAN_FUNDING", 17);
        A07 = sy018;
        SY0 sy019 = new SY0(PaymentItemType.A07, "GROUP_SUBSCRIPTION", 18);
        A09 = sy019;
        SY0 sy020 = new SY0(PaymentItemType.A06, "GAME_TIPPING", 19);
        A08 = sy020;
        SY0 sy021 = new SY0(PaymentItemType.A08, "INSTANT_GAMES", 20);
        A0B = sy021;
        SY0 sy022 = new SY0(PaymentItemType.A0E, "ADVERTISER_SUBSCRIPTION", 21);
        A01 = sy022;
        SY0 sy023 = new SY0(PaymentItemType.A0K, "NMOR_FB_BROWSER_PAY", 22);
        A0J = sy023;
        SY0 sy024 = new SY0(PaymentItemType.A0B, "MOR_OCULUS_CV1", 23);
        A0H = sy024;
        SY0 sy025 = new SY0(null, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 24);
        A0P = sy025;
        A00 = new SY0[]{sy0, sy02, sy03, sy04, sy05, sy06, sy07, sy08, sy09, sy010, sy011, sy012, sy013, sy014, sy015, sy016, sy017, sy018, sy019, sy020, sy021, sy022, sy023, sy024, sy025};
    }

    public SY0(PaymentItemType paymentItemType, String str, int i) {
        this.paymentItemType = paymentItemType;
    }

    public static SY0 A00(String str) {
        InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(str.toLowerCase(), values());
        SY0 sy0 = A0P;
        if (interfaceC50449OTeA00 == null) {
            interfaceC50449OTeA00 = sy0;
        }
        return (SY0) interfaceC50449OTeA00;
    }

    public static SY0 valueOf(String str) {
        return (SY0) Enum.valueOf(SY0.class, str);
    }

    public static SY0[] values() {
        return (SY0[]) A00.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return name().toLowerCase();
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }
}

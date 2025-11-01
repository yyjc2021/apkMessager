package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;

/* loaded from: classes10.dex */
public final class Pj4 extends Enum implements AnonymousClass088 {
    public static final /* synthetic */ Pj4[] A00;
    public static final Pj4 A01;
    public static final Pj4 A02;
    public static final Pj4 A03;
    public static final Pj4 A04;
    public final String mValue;

    static {
        Pj4 pj4A00 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 0);
        Pj4 pj4A002 = A00("QUOTE", "quote", 1);
        A04 = pj4A002;
        Pj4 pj4A003 = A00("PAYMENT", "payment", 2);
        A02 = pj4A003;
        Pj4 pj4A004 = A00("UPGRADE", "upgrade", 3);
        Pj4 pj4A005 = A00("INCENTIVE", "incentive", 4);
        Pj4 pj4A006 = A00("CATALOG", "catalog", 5);
        Pj4 pj4A007 = A00("BILLING_CONFIGURATION", "billing_configuration", 6);
        Pj4 pj4A008 = A00("PRICING", "pricing", 7);
        A03 = pj4A008;
        Pj4 pj4A009 = A00("DOWNGRADE", "downgrade", 8);
        Pj4 pj4A0010 = A00(PriceTableAnnotation$Companion.FULFILLMENT, "fulfillment", 9);
        A01 = pj4A0010;
        Pj4 pj4A0011 = A00("FINALIZATION", "finalization", 10);
        Pj4 pj4A0012 = A00("REFUND", "refund", 11);
        Pj4 pj4A0013 = A00("NOTIFICATION", "notification", 12);
        Pj4 pj4A0014 = A00("USER_NOTIFICATION", "user_notification", 13);
        Pj4 pj4A0015 = A00("SUBSCRIPTION_CANCELLATION", "subscription_cancellation", 14);
        Pj4 pj4A0016 = A00("REVOKE", "revoke", 15);
        Pj4 pj4A0017 = A00("SUBSCRIPTION_RTU", "subscription_rtu", 16);
        Pj4 pj4A0018 = A00("UNBLOCK_STUCK_ORDER", "unblock_stuck_order", 17);
        Pj4 pj4A0019 = A00("DCP_ASYNC_SIGNAL_SCHEDULE", "dcp_async_signal_schedule", 18);
        Pj4 pj4A0020 = A00("DCP_ASYNC_SIGNAL_IDEMPOTENT_SCHEDULE", "dcp_async_signal_idempotent_schedule", 19);
        Pj4 pj4A0021 = A00("DCP_ASYNC_SIGNAL_CALLBACK", "dcp_async_signal_callback", 20);
        Pj4 pj4A0022 = A00("DCP_ASYNC_SUBSCRIPTION_FIP_PRECHECK", "dcp_async_subscription_fip_precheck", 21);
        Pj4 pj4A0023 = A00("LOGGED_OUT_FORM_ORDINARY_CANCELLATION", "logged_out_form_ordinary_cancellation", 22);
        Pj4 pj4A0024 = A00("LOGGED_OUT_FORM_EXTRAORDINARY_CANCELLATION", "logged_out_form_extraordinary_cancellation", 23);
        Pj4 pj4A0025 = A00("WWW_THRIFT_OFFLOAD", "www_thrift_offload", 24);
        Pj4 pj4A0026 = A00("SAMEGRADE", "samegrade", 25);
        Pj4 pj4A0027 = A00("SKU_MANAGEMENT", "sku_management", 26);
        Pj4[] pj4Arr = new Pj4[32];
        ECH.A1X(new Pj4[]{A00("SAFETYNET_EVENT_PROCESSOR", "safetynet_event_processor", 27), A00(PriceTableAnnotation$Companion.OFFER, "offer", 28), A00("REFUND_REVERSAL", "refund_reversal", 29), A00("ASYNC_POST_ACCEPT_GIFT", "async_post_accept_gift", 30), A00("RETURN", "return", 31)}, C18O.A1X(new Pj4[]{pj4A00, pj4A002, pj4A003, pj4A004, pj4A005, pj4A006, pj4A007, pj4A008, pj4A009, pj4A0010, pj4A0011, pj4A0012, pj4A0013, pj4A0014, pj4A0015, pj4A0016, pj4A0017, pj4A0018, pj4A0019, pj4A0020, pj4A0021, pj4A0022, pj4A0023, pj4A0024, pj4A0025, pj4A0026, pj4A0027}, pj4Arr) ? 1 : 0, pj4Arr);
        A00 = pj4Arr;
    }

    public Pj4(String str, int i, String str2) {
        super(str, i);
        this.mValue = str2;
    }

    public static Pj4 A00(String str, String str2, int i) {
        return new Pj4(str, i, str2);
    }

    public static Pj4 valueOf(String str) {
        return (Pj4) Enum.valueOf(Pj4.class, str);
    }

    public static Pj4[] values() {
        return (Pj4[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

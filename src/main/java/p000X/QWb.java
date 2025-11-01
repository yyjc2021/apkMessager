package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QWb {
    public static final QWb A02;
    public static final QWb A03;
    public static final QWb A0A;
    public static final QWb A0E;
    public static final QWb A0G;
    public String A00;
    public String A01 = null;
    public static final QWb A0F = new QWb("upsell_standard_data_impression");
    public static final QWb A0D = new QWb("upsell_show_loan_impression");
    public static final QWb A05 = new QWb("upsell_buy_attempt");
    public static final QWb A06 = new QWb("upsell_buy_confirm_impression");
    public static final QWb A08 = new QWb("upsell_buy_maybe_impression");
    public static final QWb A07 = new QWb("upsell_buy_failure_impression");
    public static final QWb A09 = new QWb("upsell_buy_success_impression");
    public static final QWb A0C = new QWb("upsell_interstitial_impression");
    public static final QWb A0B = new QWb("upsell_continue_with_current_promo");
    public static final QWb A04 = new QWb("upsell_borrow_loan_confirm_impression");

    static {
        QWb qWb = new QWb();
        qWb.A00 = "click";
        qWb.A01 = "zero_extra_charges_dialog";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qWb;
        QWb qWb2 = new QWb();
        qWb2.A00 = "click";
        qWb2.A01 = "zero_upsell_dialog";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qWb2;
        A0A = new QWb("upsell_carrier_external_portal_click");
        A0G = new QWb("upsell_ussd");
        A0E = new QWb("upsell_sms");
    }

    public QWb(String str) {
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}

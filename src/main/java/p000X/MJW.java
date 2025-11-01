package p000X;

/* loaded from: classes9.dex */
public enum MJW {
    COUNTRY_SELECTOR,
    HEADER,
    EXISTING_PAYMENT_METHOD(true),
    SINGLE_ROW_DIVIDER,
    HUB_ROW_DIVIDER,
    SPACED_DOUBLE_ROW_DIVIDER,
    ADD_CARD(true),
    ADD_PAYPAL(true),
    ADD_NET_BANKING(true),
    ADD_SHIPPING_ADDRESS,
    ADD_CONTACT_INFORMATION,
    COMMERCE_COMMERCE_SIMPLE_ADD_PAYMENT_METHOD(true),
    PIN(true),
    SHIPPING_ADDRESS(true),
    SHIPPING_OPTION(true),
    CONTACT_INFORMATION(true),
    PAYMENT_HISTORY_NUX_ROW,
    PAYMENT_HISTORY(true),
    PAYMENT_SETTINGS_ACTION(true),
    PAYMENTS_PICKER_OPTION(true),
    SECURITY_FOOTER,
    LOADING_MORE,
    FBPAY_STARS_HISTORY(true),
    FBPAY_STARS_HISTORY_NUX_ROW,
    FBPAY_SUBSCRIPTIONS_HISTORY(true),
    ADD_PREPAID_CARD(true),
    /* JADX INFO: Fake field, exist only in values array */
    PAYMENT_HISTORY_UPCOMING_PAYOUT_ROW;

    public final boolean mSelectable = false;

    MJW() {
    }

    MJW(boolean z) {
    }
}

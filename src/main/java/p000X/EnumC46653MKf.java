package p000X;

/* renamed from: X.MKf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46653MKf implements AnonymousClass088 {
    START_CONNECTION("startConnection"),
    QUERY_SKU_DETAILS("querySkuDetailsAsync"),
    QUERY_PRODUCT_DETAILS("queryProductDetailsAsync"),
    QUERY_PURCHASE_HISTORY("queryPurchaseHistoryAsync"),
    QUERY_PURCHASES("queryPurchasesAsync"),
    LAUNCH_BILLING_FLOW("launchBillingFlow"),
    ACKNOWLEDGE_PURCHASE("acknowledgePurchase"),
    CONSUME_ASYNC("consumeAsync"),
    GET_BILLING_CONFIG_ASYNC("getBillingConfigAsync");

    public final String mValue;

    EnumC46653MKf(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

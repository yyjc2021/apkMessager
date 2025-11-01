package p000X;

/* renamed from: X.7Uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156287Uo {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "in_use_subscription_sku";
            case 1:
                return "cached_purchases_for_user_action";
            case 2:
                return "foundPurchasePendingFulfillment: ";
            case 3:
                return "old_external_product_id";
            case 4:
                return "quote_input_cache_hit";
            case 5:
                return "transaction_history_cache_hit";
            case 6:
                return "purchasedSkuHistory";
            case 7:
                return "purchaseHistory";
            default:
                return "allPurchasesForLogging";
        }
    }
}

package p000X;

/* renamed from: X.SWt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56811SWt {
    HANDLE_SHIPPING_ADDRESS("shipping"),
    HANDLE_SHIPPING_OPTION("shippingOption"),
    HANDLE_CHARGE("chargeRequest"),
    HANDLE_PAYMENT_CANCEL("checkoutCancel");

    public final String statusStr;

    EnumC56811SWt(String str) {
        this.statusStr = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.statusStr;
    }
}

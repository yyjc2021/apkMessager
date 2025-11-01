package p000X;

/* loaded from: classes9.dex */
public enum ML2 implements InterfaceC50449OTe {
    INVOICE("invoice"),
    MARK_AS_SHIPPED("mark_as_shipped"),
    BUYER_EDUCATION("buyer_education"),
    KBANK_ONBOARDING("kbank_onboarding"),
    SELLER_NUX("seller_nux"),
    SHIPPING_LABEL("shipping_label"),
    SELLER_INITIATED_BUYER_VIDEO("seller_initiated_buyer_video"),
    BUYER_INITIATED_PAYMENTS("buyer_initiated_payments"),
    /* JADX INFO: Fake field, exist only in values array */
    BANNER("banner");

    public String mString;

    ML2(String str) {
        this.mString = str;
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mString;
    }
}

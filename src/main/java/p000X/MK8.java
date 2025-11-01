package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes9.dex */
public enum MK8 implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    PARTNER_ID("partner_id"),
    /* JADX INFO: Fake field, exist only in values array */
    PARTNER_MERCHANT_ID("partner_merchant_id"),
    /* JADX INFO: Fake field, exist only in values array */
    PRODUCT_ID("product_id"),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR_CODE(TraceFieldType.ErrorCode);

    public final String mValue;

    MK8(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

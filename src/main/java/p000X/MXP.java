package p000X;

import com.google.common.base.MoreObjects;

/* loaded from: classes9.dex */
public final class MXP {
    public MFQ A00;
    public MJ0 A01;
    public MFS A02;

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("paymentTransactionQueryType", this.A01);
        stringHelper.add("paymentRequestsQueryType", this.A02);
        return AbstractC44813L6s.A0e(stringHelper, this.A00, "loadType");
    }
}

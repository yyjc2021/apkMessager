package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.SVz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56791SVz {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    B2C("B2C"),
    /* JADX INFO: Fake field, exist only in values array */
    C2C("C2C"),
    /* JADX INFO: Fake field, exist only in values array */
    DPA("DPA"),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE("SERVICE"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);

    public final String serverValue;

    EnumC56791SVz(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

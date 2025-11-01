package p000X;

import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;

/* loaded from: classes10.dex */
public enum Ph4 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ALBUM("ALBUM"),
    /* JADX INFO: Fake field, exist only in values array */
    CAROUSEL("CAROUSEL"),
    /* JADX INFO: Fake field, exist only in values array */
    CHECKIN("CHECKIN"),
    /* JADX INFO: Fake field, exist only in values array */
    EVENT("EVENT"),
    /* JADX INFO: Fake field, exist only in values array */
    LINK("LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    MULTIPLE("MULTIPLE"),
    /* JADX INFO: Fake field, exist only in values array */
    MUSIC("MUSIC"),
    /* JADX INFO: Fake field, exist only in values array */
    NOTE("NOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFER(PriceTableAnnotation$Companion.OFFER),
    PHOTO("PHOTO"),
    /* JADX INFO: Fake field, exist only in values array */
    STATUS("STATUS"),
    VIDEO("VIDEO");

    public final String serverValue;

    Ph4(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

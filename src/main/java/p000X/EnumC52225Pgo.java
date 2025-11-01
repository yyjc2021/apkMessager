package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.Pgo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52225Pgo {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADVENTURE("ADVENTURE"),
    /* JADX INFO: Fake field, exist only in values array */
    CHAT("CHAT"),
    /* JADX INFO: Fake field, exist only in values array */
    DEBATE("DEBATE"),
    /* JADX INFO: Fake field, exist only in values array */
    GAME("GAME"),
    /* JADX INFO: Fake field, exist only in values array */
    GROUP_CHAT("GROUP_CHAT"),
    /* JADX INFO: Fake field, exist only in values array */
    HANGOUT("HANGOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    LEARN("LEARN"),
    /* JADX INFO: Fake field, exist only in values array */
    QUIZ("QUIZ"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORT("SUPPORT"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);

    public final String serverValue;

    EnumC52225Pgo(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

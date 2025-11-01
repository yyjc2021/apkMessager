package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.IyU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40005IyU {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    AI_LOOKUP_ENTITY("AI_LOOKUP_ENTITY"),
    CHAT_MESSAGE("CHAT_MESSAGE"),
    MAGICAL_MESSENGER_GET_INFO("MAGICAL_MESSENGER_GET_INFO"),
    META_AI_DIGEST("META_AI_DIGEST"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);

    public final String serverValue;

    EnumC40005IyU(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

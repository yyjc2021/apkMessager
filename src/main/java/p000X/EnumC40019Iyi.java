package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.Iyi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40019Iyi {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    AUDIO("AUDIO"),
    FLASH_IMAGE("FLASH_IMAGE"),
    FLASH_RECAP_VIDEO("FLASH_RECAP_VIDEO"),
    GIF("GIF"),
    IMAGE("IMAGE"),
    MODEL_3D("MODEL_3D"),
    REEL("REEL"),
    STICKER("STICKER"),
    UNKNOWN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID),
    UPLOADED_IMAGE("UPLOADED_IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO("VIDEO");

    public final String serverValue;

    EnumC40019Iyi(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

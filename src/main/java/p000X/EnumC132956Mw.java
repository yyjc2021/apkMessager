package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.6Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC132956Mw {
    UNKNOWN(-1, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID),
    DASH_VIDEO(2, "DASH_VIDEO"),
    DASH_AUDIO(1, "DASH_AUDIO"),
    DASH_TEXT(3, "DASH_TEXT"),
    DASH_UNKNOWN(0, "DASH_UNKNOWN"),
    PROGRESSIVE(10, "PROGRESSIVE"),
    LIVE_VIDEO(11, "LIVE_VIDEO"),
    LIVE_AUDIO(12, "LIVE_AUDIO"),
    LIVE_MANIFEST(13, "LIVE_MANIFEST"),
    LIVE_TEXT(14, "LIVE_TEXT"),
    LIVE_IMAGE(15, "LIVE_IMAGE");

    public final String name;
    public final int value;

    EnumC132956Mw(int i, String str) {
        this.value = i;
        this.name = str;
    }

    public static EnumC132956Mw A00(int i) {
        for (EnumC132956Mw enumC132956Mw : values()) {
            if (enumC132956Mw.value == i) {
                return enumC132956Mw;
            }
        }
        return UNKNOWN;
    }

    public static boolean A01(EnumC132956Mw enumC132956Mw) {
        return enumC132956Mw == LIVE_VIDEO || enumC132956Mw == LIVE_AUDIO || enumC132956Mw == LIVE_IMAGE || enumC132956Mw == LIVE_MANIFEST || enumC132956Mw == LIVE_TEXT;
    }
}

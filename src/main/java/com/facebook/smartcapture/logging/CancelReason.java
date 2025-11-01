package com.facebook.smartcapture.logging;

import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;

/* loaded from: classes10.dex */
public final class CancelReason extends Enum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CancelReason[] $VALUES;
    public final String reason;
    public static final CancelReason SYSTEM_BACK_BUTTON = new CancelReason("SYSTEM_BACK_BUTTON", 0, "system_back_button");
    public static final CancelReason CAPTURE_STEP_BACK_BUTTON = new CancelReason("CAPTURE_STEP_BACK_BUTTON", 1, "capture_step_back_button");
    public static final CancelReason ENCRYPTION_FAILURE = new CancelReason("ENCRYPTION_FAILURE", 2, "encryption_failure");
    public static final CancelReason PHOTO_SAVE_FAILURE = new CancelReason("PHOTO_SAVE_FAILURE", 3, "photo_save_failure");

    public static final /* synthetic */ CancelReason[] $values() {
        return new CancelReason[]{SYSTEM_BACK_BUTTON, CAPTURE_STEP_BACK_BUTTON, ENCRYPTION_FAILURE, PHOTO_SAVE_FAILURE};
    }

    static {
        CancelReason[] cancelReasonArr$values = $values();
        $VALUES = cancelReasonArr$values;
        $ENTRIES = AbstractC269016z.A00(cancelReasonArr$values);
    }

    public CancelReason(String str, int i, String str2) {
        super(str, i);
        this.reason = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CancelReason valueOf(String str) {
        return (CancelReason) Enum.valueOf(CancelReason.class, str);
    }

    public static CancelReason[] values() {
        return (CancelReason[]) $VALUES.clone();
    }

    public final String getReason() {
        return this.reason;
    }
}

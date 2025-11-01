package com.facebook.smartcapture.logging;

import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;

/* loaded from: classes10.dex */
public final class SelfieCaptureStep extends Enum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelfieCaptureStep[] $VALUES;
    public final String text;
    public static final SelfieCaptureStep INITIAL = new SelfieCaptureStep("INITIAL", 0, "initial");
    public static final SelfieCaptureStep ONBOARDING = new SelfieCaptureStep("ONBOARDING", 1, "onboarding");
    public static final SelfieCaptureStep PERMISSIONS = new SelfieCaptureStep("PERMISSIONS", 2, "permissions_granting");
    public static final SelfieCaptureStep CAPTURE = new SelfieCaptureStep("CAPTURE", 3, "capture");
    public static final SelfieCaptureStep INSTRUCTIONS = new SelfieCaptureStep("INSTRUCTIONS", 4, "instructions");
    public static final SelfieCaptureStep CONFIRMATION = new SelfieCaptureStep("CONFIRMATION", 5, "confirmation");
    public static final SelfieCaptureStep TIMEOUT = new SelfieCaptureStep("TIMEOUT", 6, "timeout");

    public static final /* synthetic */ SelfieCaptureStep[] $values() {
        return new SelfieCaptureStep[]{INITIAL, ONBOARDING, PERMISSIONS, CAPTURE, INSTRUCTIONS, CONFIRMATION, TIMEOUT};
    }

    static {
        SelfieCaptureStep[] selfieCaptureStepArr$values = $values();
        $VALUES = selfieCaptureStepArr$values;
        $ENTRIES = AbstractC269016z.A00(selfieCaptureStepArr$values);
    }

    public SelfieCaptureStep(String str, int i, String str2) {
        super(str, i);
        this.text = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SelfieCaptureStep valueOf(String str) {
        return (SelfieCaptureStep) Enum.valueOf(SelfieCaptureStep.class, str);
    }

    public static SelfieCaptureStep[] values() {
        return (SelfieCaptureStep[]) $VALUES.clone();
    }

    public final String getText() {
        return this.text;
    }
}

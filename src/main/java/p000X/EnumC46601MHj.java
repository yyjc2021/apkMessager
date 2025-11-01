package p000X;

/* renamed from: X.MHj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46601MHj {
    INTRODUCTION(false),
    REQUEST_CC_CVV(false),
    REQUEST_CC_FIRST_SIX(false),
    REQUEST_LEGAL_NAME(false),
    REQUEST_SSN_LAST_FOUR(false),
    PENDING_MANUAL_REVIEW(true),
    FAILURE(true),
    SUCCESS(true),
    UNKNOWN_SCREEN(false);

    public final boolean isTerminal;

    EnumC46601MHj(boolean z) {
        this.isTerminal = z;
    }
}

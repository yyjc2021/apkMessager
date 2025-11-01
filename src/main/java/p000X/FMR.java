package p000X;

/* loaded from: classes7.dex */
public enum FMR {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EDIT_TOPIC("EDIT_TOPIC"),
    /* JADX INFO: Fake field, exist only in values array */
    MANAGE_STATUS_BOTTOM_SHEET_IMPRESSION("MANAGE_STATUS_BOTTOM_SHEET_IMPRESSION"),
    /* JADX INFO: Fake field, exist only in values array */
    MANAGE_STATUS_BOTTOM_SHEET_STATUS_TOGGLE("MANAGE_STATUS_BOTTOM_SHEET_STATUS_TOGGLE"),
    /* JADX INFO: Fake field, exist only in values array */
    MUTE("MUTE"),
    /* JADX INFO: Fake field, exist only in values array */
    OPT_IN_HUB_IMPRESSION("OPT_IN_HUB_IMPRESSION"),
    /* JADX INFO: Fake field, exist only in values array */
    OPT_IN_HUB_STATUS_TOGGLE("OPT_IN_HUB_STATUS_TOGGLE"),
    /* JADX INFO: Fake field, exist only in values array */
    PENDING_CONFIRMATION("PENDING_CONFIRMATION"),
    /* JADX INFO: Fake field, exist only in values array */
    REPORT("REPORT"),
    /* JADX INFO: Fake field, exist only in values array */
    RESUME_MESSAGES("RESUME_MESSAGES"),
    STOP_MESSAGES("STOP_MESSAGES");

    public final String serverValue;

    FMR(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

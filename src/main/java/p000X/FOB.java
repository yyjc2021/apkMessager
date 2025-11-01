package p000X;

/* loaded from: classes7.dex */
public enum FOB implements AnonymousClass088 {
    ERROR_MESSAGE_TOGGLE_OFF("error_message_toggle_off"),
    ERROR_MESSAGE_TOGGLE_ON("error_message_toggle_on"),
    SCAM_DETECTED_BANNER("scam_detected_banner"),
    SCAM_DETECTION_ON_PAGE("scam_detection_on_page"),
    SCAM_DETECTION_ON_SHEET("scam_detection_on_sheet"),
    SCAM_DETECTION_SETTINGS_PAGE("scam_detection_settings_page"),
    /* JADX INFO: Fake field, exist only in values array */
    SCAM_RESULT_PAGE_NO_SCAM("scam_result_page_no_scam"),
    /* JADX INFO: Fake field, exist only in values array */
    SCAM_RESULT_PAGE_SCAM_DETECTED("scam_result_page_scam_detected"),
    TURN_OFF_SCAM_DETECTION_DIALOG("turn_off_scam_detection_dialog");

    public final String mValue;

    FOB(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

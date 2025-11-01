package p000X;

/* loaded from: classes7.dex */
public enum FOA implements AnonymousClass088 {
    DISMISS("dismiss"),
    IMPRESSION("impression"),
    /* JADX INFO: Fake field, exist only in values array */
    LEARN_MORE_LINK_CLICK("learn_more_link_click"),
    SEE_DETAILS_CLICK("see_details_click"),
    SEND_FOR_AI_REVIEW_CLICK("send_for_ai_review_click"),
    TOGGLE_ON("toggle_on"),
    TURN_OFF_CLICK("turn_off_click"),
    VIEW_SETTINGS_CLICK("view_settings_click");

    public final String mValue;

    FOA(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

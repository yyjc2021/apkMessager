package p000X;

/* renamed from: X.39H, reason: invalid class name */
/* loaded from: classes2.dex */
public enum C39H implements AnonymousClass088 {
    HOME_SCREEN("home_screen"),
    /* JADX INFO: Fake field, exist only in values array */
    LOCK_SCREEN("lock_screen"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTROL_CENTER("control_center"),
    /* JADX INFO: Fake field, exist only in values array */
    ACCESSORY_BUTTON("accessory_button"),
    QUICK_SETTING_TILE("quick_setting_tile"),
    HOME_SCREEN_SINGLE_ROW_ALL("home_screen_single_row_all"),
    HOME_SCREEN_SINGLE_ROW_CAMERA("home_screen_single_row_camera"),
    HOME_SCREEN_SINGLE_ROW_VOICE("home_screen_single_row_voice"),
    HOME_SCREEN_SINGLE_ROW_TEXT("home_screen_single_row_text");

    public final String mValue;

    C39H(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

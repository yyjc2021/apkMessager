package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes7.dex */
public enum FOF implements AnonymousClass088 {
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    CALLS("calls"),
    CHATS("chats"),
    DRAWER("drawer"),
    FB_ENTRY_POINT("fb_entry_point"),
    INBOX_PROFILE_IMAGE("inbox_profile_image"),
    MARKETPLACE("marketplace"),
    MESSAGE_REQUESTS("message_requests"),
    SETTINGS("settings"),
    STORIES("stories"),
    SWITCH_ACCOUNT("switch_account"),
    IA_CHANNELS_FOLDER("ia_channels_folder"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGHLIGHTS_TAB_NUX("highlights_tab_nux"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGHLIGHTS_TAB_UNREAD_STORIES("highlights_tab_unread_stories"),
    PEOPLE_TAB_UNREAD_STORIES("people_tab_unread_stories");

    public final String mValue;

    FOF(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

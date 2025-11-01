package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes10.dex */
public enum Pij implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    ADD_YOURS_TEMPLATE("add_yours_template"),
    /* JADX INFO: Fake field, exist only in values array */
    MUSIC_PICKER("music_picker"),
    /* JADX INFO: Fake field, exist only in values array */
    SMART_EDIT_TOOL("smart_edit_tool"),
    /* JADX INFO: Fake field, exist only in values array */
    STICKER_TRAY("sticker_tray"),
    /* JADX INFO: Fake field, exist only in values array */
    SUGGESTIONS_TRAY("suggestions_tray"),
    TEXT_TOOL("text_tool"),
    TRY_IT_SURFACE("try_it_surface"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public final String mValue;

    Pij(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

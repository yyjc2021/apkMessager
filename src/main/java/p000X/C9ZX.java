package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.9ZX, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C9ZX implements AnonymousClass088 {
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    CREATE_STICKER_SHEET("create_sticker_sheet"),
    CUTOUT_SELECTION_SHEET("cutout_selection_sheet"),
    MONTAGE_EDITOR_SHEET("montage_editor_sheet"),
    NEW_BADGE("new_badge"),
    /* JADX INFO: Fake field, exist only in values array */
    START_TRAY_IMPRESSION("start_tray_impression"),
    /* JADX INFO: Fake field, exist only in values array */
    TAB_IMPRESSION("tab_impression");

    public final String mValue;

    C9ZX(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

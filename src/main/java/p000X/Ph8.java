package p000X;

import com.facebook.acra.criticaldata.CriticalAppData;

/* loaded from: classes10.dex */
public enum Ph8 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AI_CAPTION("AI_CAPTION"),
    /* JADX INFO: Fake field, exist only in values array */
    BACKDROP_PROMPT_KEY("BACKDROP_PROMPT_KEY"),
    /* JADX INFO: Fake field, exist only in values array */
    DEVICE_ID(CriticalAppData.DEVICE_ID),
    /* JADX INFO: Fake field, exist only in values array */
    FEATURE_MULTIVALUE_HANDLING_STRATEGY("FEATURE_MULTIVALUE_HANDLING_STRATEGY"),
    /* JADX INFO: Fake field, exist only in values array */
    GI_ASSET_ID("GI_ASSET_ID"),
    LOCAL_ID("LOCAL_ID"),
    /* JADX INFO: Fake field, exist only in values array */
    MEDIA_ID("MEDIA_ID"),
    /* JADX INFO: Fake field, exist only in values array */
    MUSIC_ID("MUSIC_ID"),
    /* JADX INFO: Fake field, exist only in values array */
    POST_ID("POST_ID"),
    PRODUCT_TYPE("PRODUCT_TYPE"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_ID("TEXT_ID");

    public final String serverValue;

    Ph8(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

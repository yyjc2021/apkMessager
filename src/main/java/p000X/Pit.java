package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes10.dex */
public enum Pit implements AnonymousClass088 {
    VIDEO("video"),
    PHOTO("photo"),
    FILE("file"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN),
    TEXT_BACKGROUND("text_background"),
    /* JADX INFO: Fake field, exist only in values array */
    SATP("satp"),
    SCENE_IMAGE("scene_image"),
    SCENE_EFFECT("scene_effect"),
    /* JADX INFO: Fake field, exist only in values array */
    PIXEL_BUFFER("pixel_buffer");

    public final String mValue;

    Pit(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

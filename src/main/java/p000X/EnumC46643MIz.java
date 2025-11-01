package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.MIz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46643MIz {
    BOTTOM_OVERLAY_TOP_IMAGE("bottom_overlay_top_image"),
    MESSENGER_BANNER_ONLY("messenger_banner_only"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public String option;

    EnumC46643MIz(String str) {
        this.option = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.option;
    }
}

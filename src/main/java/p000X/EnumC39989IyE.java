package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.IyE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39989IyE {
    FACEBOOK("facebook"),
    MAPBOX("mapbox"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public final String string;

    EnumC39989IyE(String str) {
        this.string = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.string;
    }
}

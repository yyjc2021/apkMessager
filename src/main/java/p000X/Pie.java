package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes10.dex */
public enum Pie implements AnonymousClass088 {
    CDN_URL_EXPIRED("cdn_url_expired"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public final String mValue;

    Pie(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

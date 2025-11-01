package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.9ZU, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C9ZU implements AnonymousClass088 {
    FAILED("failed"),
    SUCCEEDED("succeeded"),
    TRIGGERED("triggered"),
    UNKNOWN(XplatRemoteAsset.UNKNOWN);

    public final String mValue;

    C9ZU(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}

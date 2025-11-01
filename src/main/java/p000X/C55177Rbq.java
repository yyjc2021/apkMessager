package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Rbq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55177Rbq extends RuntimeException {
    public int mCameraError;

    @Override // java.lang.Throwable
    public String getMessage() {
        int i = this.mCameraError;
        return AbstractC10760Rg.A0k(i != 1 ? i != 2 ? i != 100 ? AbstractC10760Rg.A0i("other(", ")", i) : "server_died" : "evicted" : XplatRemoteAsset.UNKNOWN, ": ", super.getMessage());
    }
}

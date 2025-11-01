package p000X;

import com.facebook.cameracore.ardelivery.effectasyncassetfetcher.listener.OnAsyncAssetFetchCompletedListener;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;

/* loaded from: classes9.dex */
public final class Ni8 implements InterfaceC50530OXb {
    @Override // p000X.InterfaceC50530OXb
    public OTU Bpa(OnAsyncAssetFetchCompletedListener onAsyncAssetFetchCompletedListener, ARRequestAsset aRRequestAsset) {
        return new NiI(0);
    }

    @Override // p000X.InterfaceC50530OXb
    public OTU Bpb(OnAsyncAssetFetchCompletedListener onAsyncAssetFetchCompletedListener, ARAssetType aRAssetType, MHO mho, String str, String str2, String str3) {
        return new NiI(1);
    }

    @Override // p000X.InterfaceC50530OXb
    public OTU C55(OnAsyncAssetFetchCompletedListener onAsyncAssetFetchCompletedListener, String str, String str2) {
        return new NiI(2);
    }
}

package p000X;

import com.facebook.cameracore.ardelivery.effectasyncassetfetcher.listener.OnAsyncAssetFetchCompletedListener;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.xplat.assetmanager.XplatAssetManagerCompletionCallback;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.List;

/* loaded from: classes9.dex */
public final class Ni9 implements InterfaceC50530OXb {
    public static final List A01 = AbstractC16250gj.A1H(ARAssetType.ASYNC, ARAssetType.REMOTE);
    public final NjK A00;

    public Ni9(NjK njK) {
        C24750yX.A0G(njK, 1);
        this.A00 = njK;
    }

    @Override // p000X.InterfaceC50530OXb
    public OTU Bpa(OnAsyncAssetFetchCompletedListener onAsyncAssetFetchCompletedListener, ARRequestAsset aRRequestAsset) {
        C24750yX.A0G(onAsyncAssetFetchCompletedListener, 1);
        NiM niM = new NiM();
        niM.A00 = onAsyncAssetFetchCompletedListener;
        NjK njK = this.A00;
        return njK.A07.fetchAsyncAsset(new XplatRemoteAsset(aRRequestAsset), new XplatAssetManagerCompletionCallback(niM, njK.A0H));
    }

    @Override // p000X.InterfaceC50530OXb
    public OTU Bpb(OnAsyncAssetFetchCompletedListener onAsyncAssetFetchCompletedListener, ARAssetType aRAssetType, MHO mho, String str, String str2, String str3) {
        AbstractC93764aE.A13(str, str2, str3);
        C24750yX.A0G(aRAssetType, 4);
        AbstractC93754aD.A1M(mho, onAsyncAssetFetchCompletedListener);
        NiM niM = new NiM();
        niM.A00 = onAsyncAssetFetchCompletedListener;
        NjK njK = this.A00;
        return njK.A07.fetchAsyncAssetByFBID(str, str2, new XplatAssetManagerCompletionCallback(niM, njK.A0H));
    }

    @Override // p000X.InterfaceC50530OXb
    public OTU C55(OnAsyncAssetFetchCompletedListener onAsyncAssetFetchCompletedListener, String str, String str2) {
        AbstractC93764aE.A13(str, str2, onAsyncAssetFetchCompletedListener);
        return this.A00.A07.fetchAsyncAssetMetadata(str, str2, onAsyncAssetFetchCompletedListener);
    }
}

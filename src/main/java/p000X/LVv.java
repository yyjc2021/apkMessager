package p000X;

import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadata;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataCompletionCallback;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class LVv extends EffectAssetMetadataCompletionCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C48015Ms7 A01;
    public final /* synthetic */ InterfaceC44080Kql A02;
    public final /* synthetic */ OW7 A03;
    public final /* synthetic */ C48168MvA A04;
    public final /* synthetic */ AtomicReference A05;

    public LVv(C48015Ms7 c48015Ms7, InterfaceC44080Kql interfaceC44080Kql, OW7 ow7, C48168MvA c48168MvA, AtomicReference atomicReference, int i) {
        this.A01 = c48015Ms7;
        this.A00 = i;
        this.A04 = c48168MvA;
        this.A03 = ow7;
        this.A02 = interfaceC44080Kql;
        this.A05 = atomicReference;
    }

    @Override // com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataCompletionCallback
    public void onFail(String str) {
        C24750yX.A0G(str, 0);
        this.A01.A02.markerEnd(22414396, this.A00, (short) 3);
        OW7 ow7 = this.A03;
        C48338MzY c48338MzY = new C48338MzY();
        c48338MzY.A00 = EnumC46609MHr.METADATA_FETCH_FAILED;
        c48338MzY.A01 = str;
        ow7.C4T(c48338MzY.A00());
    }

    @Override // com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataCompletionCallback
    public void onSuccess(EffectAssetMetadata effectAssetMetadata) {
        OTU otuA00;
        C24750yX.A0G(effectAssetMetadata, 0);
        C48015Ms7 c48015Ms7 = this.A01;
        c48015Ms7.A02.markerEnd(22414396, this.A00, (short) 2);
        String str = effectAssetMetadata.uri;
        String str2 = effectAssetMetadata.effectId;
        String str3 = effectAssetMetadata.effectInstanceId;
        String str4 = effectAssetMetadata.md5Hash;
        long j = effectAssetMetadata.fileSizeBytes;
        ARRequestAsset aRRequestAssetA00 = ARRequestAsset.A00(effectAssetMetadata.compressionMethod, null, "ignoreTitle", "ignoreTitle", str, str2, str3, str4, null, effectAssetMetadata.cacheKey, effectAssetMetadata.manifestCapabilities, effectAssetMetadata.capabilityMinVersionList, null, j, 0L, false, false, false, false);
        C48168MvA c48168MvA = this.A04;
        boolean z = c48168MvA.A04;
        NjK njK = c48015Ms7.A01;
        C24750yX.A0F(aRRequestAssetA00);
        OW7 ow7 = this.A03;
        if (z) {
            otuA00 = NjK.A00(null, new NiO(ow7, 1), njK.A06, njK, c48168MvA, C24750yX.A07(aRRequestAssetA00), true);
        } else {
            otuA00 = NjK.A00(null, new NiO(ow7, 0), njK.A06, njK, c48168MvA, C24750yX.A07(aRRequestAssetA00), false);
        }
        this.A05.set(otuA00);
    }
}

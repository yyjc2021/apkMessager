package com.facebook.cameracore.ardelivery.effectmetadatamanager.models;

import com.google.gson.annotations.SerializedName;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class EffectAssetMetadataWithLastFetchTimestamp {

    @SerializedName("asset_metadata")
    public final EffectAssetMetadata assetMetadata;

    @SerializedName("last_fetch_timestamp")
    public final long lastFetchTimestamp;

    public EffectAssetMetadataWithLastFetchTimestamp(EffectAssetMetadata effectAssetMetadata, long j) {
        C24750yX.A0G(effectAssetMetadata, 1);
        this.assetMetadata = effectAssetMetadata;
        this.lastFetchTimestamp = j;
    }
}

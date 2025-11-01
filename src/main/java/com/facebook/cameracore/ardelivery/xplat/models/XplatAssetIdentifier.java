package com.facebook.cameracore.ardelivery.xplat.models;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import p000X.C24750yX;
import p000X.LBB;

/* loaded from: classes9.dex */
public final class XplatAssetIdentifier {
    public final String assetId;
    public final String cacheKey;
    public final String effectInstanceId;

    /* JADX WARN: Illegal instructions before constructor call */
    public XplatAssetIdentifier(ARRequestAsset aRRequestAsset) {
        C24750yX.A0G(aRRequestAsset, 1);
        LBB lbb = aRRequestAsset.A02;
        String str = lbb.A09;
        C24750yX.A0C(str);
        this(str, lbb.A0A, lbb.A08);
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final String getEffectInstanceId() {
        return this.effectInstanceId;
    }

    public XplatAssetIdentifier(String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        this.assetId = str;
        this.effectInstanceId = str2;
        this.cacheKey = str3;
    }
}

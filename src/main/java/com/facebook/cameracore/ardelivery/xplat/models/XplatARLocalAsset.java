package com.facebook.cameracore.ardelivery.xplat.models;

import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.XplatAssetType;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22363AkO;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class XplatARLocalAsset {
    public final String assetId;
    public final String cacheKey;
    public final String effectInstanceId;
    public final String filePath;
    public final XplatAssetType xplatAssetType;

    public XplatARLocalAsset(String str, String str2, String str3, String str4, int i) throws CloneNotSupportedException {
        AbstractC22363AkO.A1U(str, str2, str3, str4);
        this.assetId = str;
        this.effectInstanceId = str2;
        this.cacheKey = str3;
        this.filePath = str4;
        XplatAssetType xplatAssetTypeOfCppValue = XplatAssetType.ofCppValue(i);
        C24750yX.A0C(xplatAssetTypeOfCppValue);
        this.xplatAssetType = xplatAssetTypeOfCppValue;
    }

    public ARAssetType getARAssetType() {
        XplatAssetType xplatAssetType = this.xplatAssetType;
        switch (xplatAssetType.ordinal()) {
            case 1:
            case 3:
            case 4:
                return ARAssetType.EFFECT;
            case 2:
                return ARAssetType.ASYNC;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
                return ARAssetType.SUPPORT;
            case 6:
                return ARAssetType.REMOTE;
            case 13:
            case 14:
            default:
                throw AbstractC10760Rg.A04("unsupported xplat asset type ", xplatAssetType.name());
        }
    }

    public String getAssetId() {
        return this.assetId;
    }

    public String getCacheKey() {
        return this.cacheKey;
    }

    public String getEffectInstanceId() {
        return this.effectInstanceId;
    }

    public String getFilePath() {
        return this.filePath;
    }
}

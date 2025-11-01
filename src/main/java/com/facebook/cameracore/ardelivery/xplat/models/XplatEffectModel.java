package com.facebook.cameracore.ardelivery.xplat.models;

import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.SparkVisionCapability;
import java.util.List;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.LBB;

/* loaded from: classes9.dex */
public final class XplatEffectModel {
    public final String MD5Hash;
    public final List arEffectAsyncAssets;
    public final String cacheKey;
    public List capabilitiesMinVersionModels;
    public final int compressionTypeCppValue;
    public final String effectId;
    public final String effectInstanceId;
    public final boolean encrypted;
    public final String fileName;
    public final long fileSize;
    public final String graphqlId;
    public final String manifestCapabilities;
    public List sparkVisionModels;
    public final String uri;

    public XplatEffectModel(ARRequestAsset aRRequestAsset) {
        C24750yX.A0G(aRRequestAsset, 1);
        LBB lbb = aRRequestAsset.A02;
        if (lbb.A02 != ARAssetType.EFFECT) {
            throw AnonymousClass001.A0P("This adapter is only for effect asset");
        }
        String str = lbb.A09;
        this.effectId = str;
        this.effectInstanceId = lbb.A0A;
        this.capabilitiesMinVersionModels = aRRequestAsset.A0A;
        SparkVisionCapability sparkVisionCapability = aRRequestAsset.A03;
        this.sparkVisionModels = sparkVisionCapability != null ? AbstractC44812L6r.A0s(sparkVisionCapability) : null;
        this.fileName = aRRequestAsset.A07;
        this.graphqlId = str;
        this.cacheKey = lbb.A08;
        this.uri = aRRequestAsset.A09;
        this.MD5Hash = aRRequestAsset.A06;
        this.fileSize = aRRequestAsset.A00;
        this.compressionTypeCppValue = ARRequestAsset.CompressionMethod.toXplatCompressionType(lbb.A03).mCppValue;
        this.arEffectAsyncAssets = aRRequestAsset.A04;
        this.manifestCapabilities = aRRequestAsset.A08;
        this.encrypted = lbb.A06.booleanValue();
    }

    public final List getCapabilitiesMinVersionModels() {
        return this.capabilitiesMinVersionModels;
    }

    public final List getSparkVisionModels() {
        return this.sparkVisionModels;
    }

    public final void setCapabilitiesMinVersionModels(List list) {
        this.capabilitiesMinVersionModels = list;
    }

    public final void setSparkVisionModels(List list) {
        this.sparkVisionModels = list;
    }
}

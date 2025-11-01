package com.facebook.cameracore.ardelivery.effectmetadatamanager.models;

import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC165637oT;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18Q;

/* loaded from: classes5.dex */
public final class EffectMetadata {
    public final String effectId;
    public final String effectName;
    public final List instructionModels;
    public final String manifestCapabilities;
    public final String productList;
    public final int sortOrder;
    public final String thumbnailUrl;
    public final int thumbnailUrlExpirationTimestamp;
    public final String thumbnailUrlFallback;

    public EffectMetadata(String str, String str2, String str3, int i, String str4, String str5, int i2, String str6, ImmutableList immutableList) {
        C18Q.A0W(str, str2, str3);
        AbstractC93754aD.A1M(str4, str5);
        AbstractC165637oT.A1O(str6, immutableList);
        this.effectId = str;
        this.effectName = str2;
        this.productList = str3;
        this.sortOrder = i;
        this.manifestCapabilities = str4;
        this.thumbnailUrl = str5;
        this.thumbnailUrlExpirationTimestamp = i2;
        this.thumbnailUrlFallback = str6;
        this.instructionModels = immutableList;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectName() {
        return this.effectName;
    }

    public final List getInstructionModels() {
        return this.instructionModels;
    }

    public final String getManifestCapabilities() {
        return this.manifestCapabilities;
    }

    public final String getProductList() {
        return this.productList;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final int getThumbnailUrlExpirationTimestamp() {
        return this.thumbnailUrlExpirationTimestamp;
    }

    public final String getThumbnailUrlFallback() {
        return this.thumbnailUrlFallback;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EffectMetadata{mEffectId='");
        sbA0k.append(this.effectId);
        sbA0k.append("',mEffectName='");
        sbA0k.append(this.effectName);
        sbA0k.append("',mProductList='");
        sbA0k.append(this.productList);
        sbA0k.append("',mSortOrder=");
        sbA0k.append(this.sortOrder);
        sbA0k.append(",mManifestCapabilities='");
        sbA0k.append(this.manifestCapabilities);
        sbA0k.append("',mThumbnailUrl='");
        sbA0k.append(this.thumbnailUrl);
        sbA0k.append("', mThumbnailUrlExpirationTimestamp=");
        sbA0k.append(this.thumbnailUrlExpirationTimestamp);
        sbA0k.append(",mThumbnailUrlFallback='");
        sbA0k.append(this.thumbnailUrlFallback);
        sbA0k.append("',mInstructionModels=");
        sbA0k.append(this.instructionModels);
        return AnonymousClass001.A0f(sbA0k);
    }
}

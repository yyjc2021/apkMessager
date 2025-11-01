package com.facebook.cameracore.ardelivery.xplat.models;

import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.model.XplatAssetType;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C47111McX;
import p000X.C9ZA;
import p000X.LBB;
import p000X.MH7;

/* loaded from: classes9.dex */
public final class XplatRemoteAsset {
    public static final C47111McX Companion = new C47111McX();
    public static final String UNKNOWN = "unknown";
    public final String assetId;
    public final String cacheKey;
    public final int compressionType;
    public final String effectInstanceId;
    public final boolean encrypted;
    public final String fileName;
    public final long fileSizeInBytes;
    public final String md5Hash;
    public final String modelAssetType;
    public final String url;
    public final int xplatAssetType;

    public XplatRemoteAsset(ARRequestAsset aRRequestAsset) {
        XplatAssetType xplatAssetTypeFromVersionedCapability;
        MH7 mh7;
        String string;
        C24750yX.A0G(aRRequestAsset, 1);
        LBB lbb = aRRequestAsset.A02;
        String str = lbb.A0A;
        String str2 = lbb.A08;
        String str3 = aRRequestAsset.A07;
        String str4 = lbb.A09;
        if (str4 == null) {
            throw AnonymousClass001.A0P("ARRequestAsset id cannot be empty.");
        }
        this.assetId = str4;
        this.effectInstanceId = (str == null || str.length() == 0) ? UNKNOWN : str;
        this.cacheKey = (str2 == null || str2.length() == 0) ? str4 : str2;
        this.fileName = (str3 == null || str3.length() == 0) ? UNKNOWN : str3;
        ARAssetType aRAssetType = lbb.A02;
        if (aRAssetType != null) {
            int iOrdinal = aRAssetType.ordinal();
            if (iOrdinal == 0) {
                xplatAssetTypeFromVersionedCapability = XplatAssetType.AREffect;
            } else if (iOrdinal == 2) {
                xplatAssetTypeFromVersionedCapability = XplatAssetType.Async;
            } else if (iOrdinal == 3) {
                xplatAssetTypeFromVersionedCapability = XplatAssetType.Remote;
            } else if (iOrdinal == 5) {
                xplatAssetTypeFromVersionedCapability = XplatAssetType.SparkVision;
            } else if (iOrdinal == 1) {
                AnonymousClass066.A07(C18O.A1W(aRAssetType, ARAssetType.SUPPORT), "Cannot get VersionedCapability from Effect Asset");
                VersionedCapability versionedCapability = lbb.A00;
                if (versionedCapability == null) {
                    throw AnonymousClass001.A0P("support type asset should not have a null capability.");
                }
                xplatAssetTypeFromVersionedCapability = XplatAssetType.fromVersionedCapability(versionedCapability);
                C24750yX.A0C(xplatAssetTypeFromVersionedCapability);
            }
            this.xplatAssetType = xplatAssetTypeFromVersionedCapability.getValue();
            ARRequestAsset.CompressionMethod compressionMethod = lbb.A03;
            if (compressionMethod != null) {
                int iOrdinal2 = compressionMethod.ordinal();
                if (iOrdinal2 == 1) {
                    mh7 = MH7.Zip;
                } else if (iOrdinal2 == 2) {
                    mh7 = MH7.TarBrotli;
                } else if (iOrdinal2 == 0) {
                    mh7 = MH7.None;
                }
                this.compressionType = mh7.mCppValue;
                String str5 = aRRequestAsset.A09;
                AnonymousClass066.A03(str5);
                this.url = str5;
                this.encrypted = lbb.A06.booleanValue();
                String str6 = aRRequestAsset.A06;
                this.md5Hash = str6 == null ? "" : str6;
                this.fileSizeInBytes = aRRequestAsset.A00;
                C9ZA c9za = lbb.A05;
                if (c9za == null || (string = c9za.toString()) == null) {
                    string = str3;
                    if (str3 == null) {
                        string = C9ZA.A0i.toString();
                    }
                }
                this.modelAssetType = string;
                return;
            }
            throw AnonymousClass001.A0L("");
        }
        throw AbstractC10760Rg.A04("Asset type not supported by xplat : ", aRAssetType.name());
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final int getCompressionType() {
        return this.compressionType;
    }

    public final String getEffectInstanceId() {
        return this.effectInstanceId;
    }

    public final boolean getEncrypted() {
        return this.encrypted;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final long getFileSizeInBytes() {
        return this.fileSizeInBytes;
    }

    public final String getMd5Hash() {
        return this.md5Hash;
    }

    public final String getModelAssetType() {
        return this.modelAssetType;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getXplatAssetType() {
        return this.xplatAssetType;
    }
}

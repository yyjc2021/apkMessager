package com.facebook.cameracore.ardelivery.model;

import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass066;
import p000X.C0CO;
import p000X.C18O;
import p000X.LBB;

/* loaded from: classes9.dex */
public enum XplatAssetType {
    Unknown(0),
    AREffect(1),
    Async(2),
    StyleTransferEffect(3),
    LegacyEffect(4),
    ARLink(5),
    Remote(6),
    FaceTrackerModel(7),
    HairSegmentationModel(8),
    SegmentationModel(9),
    XRayModel(10),
    FittedExpressionTrackerModel(11),
    MSuggestionsCoreModel(12),
    NametagModel(13),
    PyTorchModel(14),
    Caffe2Model(15),
    MulticlassSegmentationModel(16),
    ScriptingPackage(17),
    Ocr2goCreditCardModel(18),
    RecognitionModel(19),
    AR3DObject(20),
    SparkVision(21),
    FittedExpressionTrackerRuntimeRigRetargetingConfig(22),
    BodyTracking3DModel(23);

    public static final XplatAssetType[] cppValueToEnumArray = new XplatAssetType[values().length];
    public final int mCppValue;

    static {
        for (XplatAssetType xplatAssetType : values()) {
            cppValueToEnumArray[xplatAssetType.mCppValue] = xplatAssetType;
        }
    }

    XplatAssetType(int i) {
        this.mCppValue = i;
    }

    public static XplatAssetType fromARRequestAsset(ARRequestAsset aRRequestAsset) {
        LBB lbb = aRRequestAsset.A02;
        ARAssetType aRAssetType = lbb.A02;
        int iOrdinal = aRAssetType.ordinal();
        if (iOrdinal == 0) {
            return AREffect;
        }
        if (iOrdinal == 2) {
            return Async;
        }
        if (iOrdinal == 3) {
            return Remote;
        }
        if (iOrdinal == 4) {
            return ScriptingPackage;
        }
        if (iOrdinal != 1) {
            throw AnonymousClass002.A05(aRAssetType, "Unknown ARRequestAsset type : ", AnonymousClass001.A0k());
        }
        AnonymousClass066.A07(C18O.A1W(aRAssetType, ARAssetType.SUPPORT), "Cannot get VersionedCapability from Effect Asset");
        VersionedCapability versionedCapability = lbb.A00;
        C0CO.A03(versionedCapability, "SUPPORT ARRequestAsset should have versioned capability field");
        return fromVersionedCapability(versionedCapability);
    }

    public static XplatAssetType fromVersionedCapability(VersionedCapability versionedCapability) {
        return versionedCapability.getXplatAssetType();
    }

    public static XplatAssetType ofCppValue(int i) throws CloneNotSupportedException {
        if (i < 0 || i >= values().length) {
            throw AnonymousClass001.A0L("Invalid cpp value for AssetType");
        }
        return cppValueToEnumArray[i];
    }

    public int getValue() {
        return this.mCppValue;
    }
}

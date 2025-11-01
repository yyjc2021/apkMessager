package com.facebook.cameracore.ardelivery.model;

import android.util.SparseArray;
import java.util.Locale;
import java.util.Map;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18O;
import p000X.MFZ;

/* loaded from: classes9.dex */
public final class VersionedCapability extends Enum {
    public static final /* synthetic */ VersionedCapability[] $VALUES;
    public static final VersionedCapability BiBytedoc;
    public static final VersionedCapability BiDeepText;
    public static final VersionedCapability BiXray;
    public static final VersionedCapability BodyTracking;
    public static final VersionedCapability BodyTracking3D;
    public static final VersionedCapability DepthEstimation;
    public static final VersionedCapability EgoDetectorTracker;
    public static final VersionedCapability EnlightenGAN;
    public static final VersionedCapability FaceExpressionFitting;
    public static final VersionedCapability FaceExpressionFittingRTRRetargeting;
    public static final VersionedCapability FaceWave;
    public static final VersionedCapability Facetracker;
    public static final VersionedCapability GazeCorrection;
    public static final VersionedCapability HairSegmentation;
    public static final VersionedCapability HandGesture;
    public static final VersionedCapability HandTracker;
    public static final VersionedCapability IGReelsXRay;
    public static final VersionedCapability IiFaceTracker;
    public static final VersionedCapability IiIdDetector;
    public static final VersionedCapability IiReducedFaceTracker;
    public static final VersionedCapability MSuggestionsCore;
    public static final VersionedCapability MetaDetTrack;
    public static final VersionedCapability MobileVisionImageUnderstanding;
    public static final VersionedCapability MulticlassSegmentation;
    public static final VersionedCapability MultitaskPeopleSegmentation;
    public static final VersionedCapability Nametag;
    public static final VersionedCapability Ocr2goCreditCard;
    public static final VersionedCapability PytorchTest;
    public static final VersionedCapability Recognition;
    public static final VersionedCapability RingTryOn;
    public static final VersionedCapability Safechat;
    public static final VersionedCapability Saliency;
    public static final VersionedCapability SceneUnderstanding;
    public static final VersionedCapability SegmentAnything;
    public static final VersionedCapability Segmentation;
    public static final VersionedCapability SkySegmentation;
    public static final String TAG = "VersionedCapability";
    public static final Map UPPER_STRING_TO_CAPABILITY_MAP;
    public static final VersionedCapability UTwoNet;
    public static final VersionedCapability VideoHighlights;
    public static final VersionedCapability VideoHighlightsTemporal;
    public static final SparseArray XPLAT_VALUE_TO_VERSIONED_CAPABILITY_MAP;
    public static final VersionedCapability XRay;
    public final XplatAssetType mAssetType;
    public final MFZ mMLFrameworkType;
    public final int mXplatValue;

    public static /* synthetic */ VersionedCapability[] $values() {
        VersionedCapability[] versionedCapabilityArr = new VersionedCapability[40];
        System.arraycopy(new VersionedCapability[]{HandGesture, FaceWave, Saliency, MultitaskPeopleSegmentation, EgoDetectorTracker, FaceExpressionFittingRTRRetargeting, VideoHighlights, MobileVisionImageUnderstanding, VideoHighlightsTemporal, MetaDetTrack, SegmentAnything, UTwoNet, BodyTracking3D}, C18O.A1X(new VersionedCapability[]{Facetracker, HandTracker, Segmentation, HairSegmentation, XRay, RingTryOn, FaceExpressionFitting, MSuggestionsCore, GazeCorrection, Nametag, BiBytedoc, BiDeepText, PytorchTest, BiXray, BodyTracking, Safechat, IiReducedFaceTracker, MulticlassSegmentation, EnlightenGAN, SceneUnderstanding, Ocr2goCreditCard, IiIdDetector, Recognition, IGReelsXRay, SkySegmentation, DepthEstimation, IiFaceTracker}, versionedCapabilityArr) ? 1 : 0, versionedCapabilityArr, 27, 13);
        return versionedCapabilityArr;
    }

    static {
        MFZ mfz = MFZ.NONE;
        XplatAssetType xplatAssetType = XplatAssetType.FaceTrackerModel;
        Facetracker = AbstractC44810L6p.A0D(mfz, xplatAssetType, "Facetracker", 0, 1);
        MFZ mfz2 = MFZ.CAFFE2;
        XplatAssetType xplatAssetType2 = XplatAssetType.Caffe2Model;
        HandTracker = AbstractC44810L6p.A0D(mfz2, xplatAssetType2, "HandTracker", 1, 2);
        Segmentation = AbstractC44810L6p.A0D(mfz2, XplatAssetType.SegmentationModel, "Segmentation", 2, 3);
        HairSegmentation = AbstractC44810L6p.A0D(mfz2, XplatAssetType.HairSegmentationModel, "HairSegmentation", 3, 4);
        XRay = AbstractC44810L6p.A0D(mfz2, XplatAssetType.XRayModel, "XRay", 4, 5);
        RingTryOn = AbstractC44810L6p.A0D(mfz2, xplatAssetType2, "RingTryOn", 5, 6);
        FaceExpressionFitting = AbstractC44810L6p.A0D(mfz, XplatAssetType.FittedExpressionTrackerModel, "FaceExpressionFitting", 6, 7);
        MSuggestionsCore = AbstractC44810L6p.A0D(mfz2, XplatAssetType.MSuggestionsCoreModel, "MSuggestionsCore", 7, 8);
        GazeCorrection = AbstractC44810L6p.A0D(mfz2, xplatAssetType2, "GazeCorrection", 8, 9);
        Nametag = AbstractC44810L6p.A0D(mfz2, XplatAssetType.NametagModel, "Nametag", 9, 10);
        MFZ mfz3 = MFZ.PYTORCH;
        XplatAssetType xplatAssetType3 = XplatAssetType.PyTorchModel;
        BiBytedoc = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "BiBytedoc", 10, 11);
        BiDeepText = AbstractC44810L6p.A0D(mfz2, xplatAssetType2, "BiDeepText", 11, 12);
        PytorchTest = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "PytorchTest", 12, 13);
        BiXray = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "BiXray", 13, 14);
        BodyTracking = AbstractC44810L6p.A0D(mfz2, xplatAssetType2, "BodyTracking", 14, 15);
        Safechat = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "Safechat", 15, 16);
        IiReducedFaceTracker = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "IiReducedFaceTracker", 16, 17);
        MulticlassSegmentation = AbstractC44810L6p.A0D(mfz3, XplatAssetType.MulticlassSegmentationModel, "MulticlassSegmentation", 17, 18);
        EnlightenGAN = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "EnlightenGAN", 18, 19);
        SceneUnderstanding = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "SceneUnderstanding", 19, 20);
        Ocr2goCreditCard = AbstractC44810L6p.A0D(mfz3, XplatAssetType.Ocr2goCreditCardModel, "Ocr2goCreditCard", 20, 21);
        IiIdDetector = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "IiIdDetector", 21, 22);
        Recognition = AbstractC44810L6p.A0D(mfz3, XplatAssetType.RecognitionModel, "Recognition", 22, 23);
        IGReelsXRay = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "IGReelsXRay", 23, 24);
        SkySegmentation = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "SkySegmentation", 24, 25);
        DepthEstimation = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "DepthEstimation", 25, 26);
        IiFaceTracker = AbstractC44810L6p.A0D(mfz, xplatAssetType, "IiFaceTracker", 26, 27);
        HandGesture = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "HandGesture", 27, 28);
        FaceWave = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "FaceWave", 28, 29);
        Saliency = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "Saliency", 29, 30);
        MultitaskPeopleSegmentation = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "MultitaskPeopleSegmentation", 30, 31);
        EgoDetectorTracker = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "EgoDetectorTracker", 31, 32);
        FaceExpressionFittingRTRRetargeting = AbstractC44810L6p.A0D(mfz, XplatAssetType.FittedExpressionTrackerRuntimeRigRetargetingConfig, "FaceExpressionFittingRTRRetargeting", 32, 33);
        VideoHighlights = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "VideoHighlights", 33, 34);
        MobileVisionImageUnderstanding = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "MobileVisionImageUnderstanding", 34, 35);
        VideoHighlightsTemporal = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "VideoHighlightsTemporal", 35, 36);
        MetaDetTrack = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "MetaDetTrack", 36, 37);
        SegmentAnything = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "SegmentAnything", 37, 38);
        UTwoNet = AbstractC44810L6p.A0D(mfz3, xplatAssetType3, "UTwoNet", 38, 39);
        BodyTracking3D = AbstractC44810L6p.A0D(mfz3, XplatAssetType.BodyTracking3DModel, "BodyTracking3D", 39, 40);
        $VALUES = $values();
        XPLAT_VALUE_TO_VERSIONED_CAPABILITY_MAP = new SparseArray(values().length + 1);
        UPPER_STRING_TO_CAPABILITY_MAP = AnonymousClass001.A0w();
        for (VersionedCapability versionedCapability : values()) {
            UPPER_STRING_TO_CAPABILITY_MAP.put(versionedCapability.name().toUpperCase(Locale.US), versionedCapability);
            XPLAT_VALUE_TO_VERSIONED_CAPABILITY_MAP.put(versionedCapability.getXplatValue(), versionedCapability);
        }
    }

    public VersionedCapability(String str, int i, MFZ mfz, int i2, XplatAssetType xplatAssetType) {
        super(str, i);
        this.mMLFrameworkType = mfz;
        this.mXplatValue = i2;
        this.mAssetType = xplatAssetType;
    }

    public static VersionedCapability fromServerValue(String str) {
        VersionedCapability versionedCapability = (VersionedCapability) UPPER_STRING_TO_CAPABILITY_MAP.get(str.toUpperCase(Locale.US));
        if (versionedCapability != null) {
            return versionedCapability;
        }
        C18960nH.A0P(TAG, "Unsupported capability: %s", str);
        return null;
    }

    public static VersionedCapability fromXplatValue(int i) {
        return (VersionedCapability) XPLAT_VALUE_TO_VERSIONED_CAPABILITY_MAP.get(i);
    }

    public static VersionedCapability valueOf(String str) {
        return (VersionedCapability) Enum.valueOf(VersionedCapability.class, str);
    }

    public static VersionedCapability[] values() {
        return (VersionedCapability[]) $VALUES.clone();
    }

    public MFZ getMLFrameworkType() {
        return this.mMLFrameworkType;
    }

    public XplatAssetType getXplatAssetType() {
        return this.mAssetType;
    }

    public int getXplatValue() {
        return this.mXplatValue;
    }

    public String toServerValue() {
        return name();
    }
}

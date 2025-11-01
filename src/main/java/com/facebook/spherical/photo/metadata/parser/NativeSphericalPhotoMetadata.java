package com.facebook.spherical.photo.metadata.parser;

import com.facebook.spherical.photo.metadata.SphericalPhotoMetadata;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class NativeSphericalPhotoMetadata {
    public int mCroppedAreaImageHeightPixels;
    public int mCroppedAreaImageWidthPixels;
    public int mCroppedAreaLeftPixels;
    public int mCroppedAreaTopPixels;
    public boolean mEstimatedMetadata;
    public int mFullPanoHeightPixels;
    public int mFullPanoWidthPixels;
    public double mInitialHorizontalFOVDegrees;
    public double mInitialVerticalFOVDegrees;
    public double mInitialViewHeadingDegrees;
    public double mInitialViewPitchDegrees;
    public double mInitialViewVerticalFOVDegrees;
    public double mPoseHeadingDegrees;
    public double mPosePitchDegrees;
    public double mPoseRollDegrees;
    public int mPreProcessCropLeftPixels;
    public int mPreProcessCropRightPixels;
    public String mProjectionType;
    public String mRendererProjectionType;

    public SphericalPhotoMetadata toSphericalPhotoMetadata() {
        String str = this.mProjectionType;
        String str2 = this.mRendererProjectionType;
        int i = this.mCroppedAreaImageHeightPixels;
        int i2 = this.mCroppedAreaImageWidthPixels;
        int i3 = this.mCroppedAreaLeftPixels;
        int i4 = this.mCroppedAreaTopPixels;
        int i5 = this.mFullPanoHeightPixels;
        int i6 = this.mFullPanoWidthPixels;
        double d = this.mInitialViewHeadingDegrees;
        double d2 = this.mInitialViewPitchDegrees;
        double d3 = this.mInitialViewVerticalFOVDegrees;
        double d4 = this.mInitialVerticalFOVDegrees;
        double d5 = this.mInitialHorizontalFOVDegrees;
        double d6 = this.mPoseHeadingDegrees;
        double d7 = this.mPosePitchDegrees;
        double d8 = this.mPoseRollDegrees;
        int i7 = this.mPreProcessCropLeftPixels;
        int i8 = this.mPreProcessCropRightPixels;
        boolean z = this.mEstimatedMetadata;
        SphericalPhotoMetadata sphericalPhotoMetadata = new SphericalPhotoMetadata();
        sphericalPhotoMetadata.A08 = i;
        sphericalPhotoMetadata.A09 = i2;
        sphericalPhotoMetadata.A0A = i3;
        sphericalPhotoMetadata.A0B = i4;
        sphericalPhotoMetadata.A0J = z;
        sphericalPhotoMetadata.A0C = i5;
        sphericalPhotoMetadata.A0D = i6;
        sphericalPhotoMetadata.A00 = d5;
        sphericalPhotoMetadata.A01 = d4;
        sphericalPhotoMetadata.A02 = d;
        sphericalPhotoMetadata.A03 = d2;
        sphericalPhotoMetadata.A04 = d3;
        sphericalPhotoMetadata.A05 = d6;
        sphericalPhotoMetadata.A06 = d7;
        sphericalPhotoMetadata.A07 = d8;
        sphericalPhotoMetadata.A0E = i7;
        sphericalPhotoMetadata.A0F = i8;
        sphericalPhotoMetadata.A0H = str;
        sphericalPhotoMetadata.A0I = str2;
        sphericalPhotoMetadata.A0G = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sphericalPhotoMetadata;
    }
}

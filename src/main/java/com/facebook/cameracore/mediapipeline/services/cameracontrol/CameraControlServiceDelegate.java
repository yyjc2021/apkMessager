package com.facebook.cameracore.mediapipeline.services.cameracontrol;

import p000X.EnumC56723STg;
import p000X.EnumC56729STm;

/* loaded from: classes11.dex */
public interface CameraControlServiceDelegate {
    boolean canUpdateCaptureDevicePosition(EnumC56723STg enumC56723STg);

    long getExposureTime();

    int getIso();

    long getMaxExposureTime();

    int getMaxIso();

    long getMinExposureTime();

    int getMinIso();

    boolean isFocusModeSupported(EnumC56729STm enumC56729STm);

    boolean isLockExposureAndFocusSupported();

    void lockExposureAndFocus(long j, int i);

    void unlockExposureAndFocus();

    void updateCaptureDevicePosition(EnumC56723STg enumC56723STg);

    void updateFocusMode(EnumC56729STm enumC56729STm);
}

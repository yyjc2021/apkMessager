package com.facebook.rsys.camera.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.media.gen.StreamInfo;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CameraModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(29);
    public static long sMcfTypeId;
    public final int activeCameraIdx;
    public final boolean cameraEverOn;
    public final boolean cameraOn;
    public final boolean cameraPaused;
    public final int cameraState;
    public final ArrayList cameras;
    public final StreamInfo streamInfo;
    public final int targetCaptureResolutionHeight;
    public final int targetCaptureResolutionWidth;
    public final int targetFps;
    public final boolean userHasDeclinedVideoPrompt;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058 A[PHI: r0
      0x0058: PHI (r0v1 java.lang.Object) = 
      (r0v0 java.lang.Object)
      (r0v3 java.lang.Object)
      (r0v4 java.lang.Object)
      (r0v5 java.lang.Object)
      (r0v6 java.lang.Object)
      (r0v7 java.lang.Object)
      (r0v8 java.lang.Object)
      (r0v9 java.lang.Object)
      (r0v10 java.lang.Object)
     binds: [B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0019, B:12:0x0021, B:14:0x0027, B:16:0x002d, B:18:0x0033, B:20:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CameraModel(boolean z, int i, boolean z2, int i2, ArrayList arrayList, boolean z3, boolean z4, int i3, int i4, int i5, StreamInfo streamInfo) {
        Object objValueOf = Boolean.valueOf(z);
        if (objValueOf == null || (objValueOf = Integer.valueOf(i)) == null || (objValueOf = Boolean.valueOf(z2)) == null || (objValueOf = Integer.valueOf(i2)) == null) {
            C1RM.A00(objValueOf);
        } else if (arrayList != null) {
            objValueOf = Boolean.valueOf(z3);
            if (objValueOf != null && (objValueOf = Boolean.valueOf(z4)) != null && (objValueOf = Integer.valueOf(i3)) != null && (objValueOf = Integer.valueOf(i4)) != null && (objValueOf = Integer.valueOf(i5)) != null) {
                if (streamInfo != null) {
                    this.cameraOn = z;
                    this.cameraState = i;
                    this.cameraPaused = z2;
                    this.activeCameraIdx = i2;
                    this.cameras = arrayList;
                    this.cameraEverOn = z3;
                    this.userHasDeclinedVideoPrompt = z4;
                    this.targetFps = i3;
                    this.targetCaptureResolutionWidth = i4;
                    this.targetCaptureResolutionHeight = i5;
                    this.streamInfo = streamInfo;
                    return;
                }
                C1RM.A00(streamInfo);
            }
        } else {
            C1RM.A00(arrayList);
        }
        throw C0RU.createAndThrow();
    }

    public static native CameraModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CameraModel) {
                CameraModel cameraModel = (CameraModel) obj;
                if (this.cameraOn != cameraModel.cameraOn || this.cameraState != cameraModel.cameraState || this.cameraPaused != cameraModel.cameraPaused || this.activeCameraIdx != cameraModel.activeCameraIdx || !this.cameras.equals(cameraModel.cameras) || this.cameraEverOn != cameraModel.cameraEverOn || this.userHasDeclinedVideoPrompt != cameraModel.userHasDeclinedVideoPrompt || this.targetFps != cameraModel.targetFps || this.targetCaptureResolutionWidth != cameraModel.targetCaptureResolutionWidth || this.targetCaptureResolutionHeight != cameraModel.targetCaptureResolutionHeight || !this.streamInfo.equals(cameraModel.streamInfo)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.streamInfo, (((((((((AnonymousClass002.A03(this.cameras, (((((((527 + (this.cameraOn ? 1 : 0)) * 31) + this.cameraState) * 31) + (this.cameraPaused ? 1 : 0)) * 31) + this.activeCameraIdx) * 31) + (this.cameraEverOn ? 1 : 0)) * 31) + (this.userHasDeclinedVideoPrompt ? 1 : 0)) * 31) + this.targetFps) * 31) + this.targetCaptureResolutionWidth) * 31) + this.targetCaptureResolutionHeight) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CameraModel{cameraOn=");
        sbA0k.append(this.cameraOn);
        sbA0k.append(",cameraState=");
        sbA0k.append(this.cameraState);
        sbA0k.append(",cameraPaused=");
        sbA0k.append(this.cameraPaused);
        sbA0k.append(",activeCameraIdx=");
        sbA0k.append(this.activeCameraIdx);
        sbA0k.append(",cameras=");
        sbA0k.append(this.cameras);
        sbA0k.append(",cameraEverOn=");
        sbA0k.append(this.cameraEverOn);
        sbA0k.append(",userHasDeclinedVideoPrompt=");
        sbA0k.append(this.userHasDeclinedVideoPrompt);
        sbA0k.append(",targetFps=");
        sbA0k.append(this.targetFps);
        sbA0k.append(",targetCaptureResolutionWidth=");
        sbA0k.append(this.targetCaptureResolutionWidth);
        sbA0k.append(",targetCaptureResolutionHeight=");
        sbA0k.append(this.targetCaptureResolutionHeight);
        sbA0k.append(",streamInfo=");
        return AbstractC165637oT.A0v(this.streamInfo, sbA0k);
    }
}

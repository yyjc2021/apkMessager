package p000X;

import android.hardware.Camera;
import android.util.Log;

/* renamed from: X.8L2, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C8L2 {
    FRONT(1),
    BACK(0);

    public static final Camera.CameraInfo A00 = new Camera.CameraInfo();
    public final int infoId;
    public int mCameraId;
    public Camera.CameraInfo mCameraInfo;
    public boolean mIsPresent;

    C8L2(int i) {
        this.infoId = i;
    }

    public static void A00(C8L2 c8l2) {
        if (c8l2.mCameraInfo == null) {
            try {
                int numberOfCameras = Camera.getNumberOfCameras();
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                for (int i = 0; i < numberOfCameras; i++) {
                    Camera.getCameraInfo(i, cameraInfo);
                    if (cameraInfo.facing == c8l2.infoId) {
                        c8l2.mCameraInfo = cameraInfo;
                        c8l2.mCameraId = i;
                        c8l2.mIsPresent = true;
                        return;
                    }
                }
            } catch (RuntimeException unused) {
                Log.e("CameraDevice", "CameraFacing failed to determine the correct camera id and camera info");
            }
        }
    }
}

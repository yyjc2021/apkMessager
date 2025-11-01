package org.webrtc.legacy.videoengine;

import android.hardware.Camera;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;

@Deprecated
/* loaded from: classes5.dex */
public class VideoCaptureDeviceInfoAndroid {
    public static final String TAG = "VideoCaptureDeviceInfoAndroid";
    public static int mBackCameraId;
    public static String mCachedDeviceInfo;
    public static int mFrontCameraId;
    public static boolean mInitDeviceDone;

    public static int getBackCameraId() {
        return mBackCameraId;
    }

    public static Camera.CameraInfo getCameraInfo(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (RuntimeException e) {
            Logging.m495e(TAG, "Failed to get camera info", e);
            return null;
        }
    }

    public static String getCameraUniqueId(int i) {
        if (i < 0) {
            return null;
        }
        return AbstractC10760Rg.A0V("Camera_", i);
    }

    public static String getDeviceInfo() throws JSONException {
        String str = mCachedDeviceInfo;
        if (str != null) {
            return str;
        }
        initDevice();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
                if (i == mFrontCameraId || i == mBackCameraId) {
                    Camera.CameraInfo cameraInfo = getCameraInfo(i);
                    String cameraUniqueId = getCameraUniqueId(i);
                    int[][] iArr = {new int[]{HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 480}, new int[]{352, 288}, new int[]{320, 240}};
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i2 = 0; i2 < 3; i2++) {
                        int[] iArr2 = iArr[i2];
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put(Property.ICON_TEXT_FIT_WIDTH, iArr2[0]);
                        jSONObjectA15.put(Property.ICON_TEXT_FIT_HEIGHT, iArr2[1]);
                        jSONArray2.put(jSONObjectA15);
                    }
                    JSONArray jSONArray3 = new JSONArray();
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    jSONObjectA152.put("min_mfps", 15000);
                    jSONObjectA152.put("max_mfps", HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                    jSONArray3.put(jSONObjectA152);
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    jSONObjectA153.put("name", cameraUniqueId).put(AbstractC93724aA.A00(353), isFrontFacing(cameraInfo)).put("orientation", cameraInfo.orientation).put("sizes", jSONArray2).put("mfpsRanges", jSONArray3);
                    jSONArray.put(jSONObjectA153);
                }
            }
            String string = jSONArray.toString(2);
            mCachedDeviceInfo = string;
            return string;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static int getFrontCameraId() {
        return mFrontCameraId;
    }

    public static synchronized void initDevice() {
        if (!mInitDeviceDone) {
            mFrontCameraId = -1;
            mBackCameraId = -1;
            for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
                Camera.CameraInfo cameraInfo = getCameraInfo(i);
                if (cameraInfo != null) {
                    String cameraUniqueId = getCameraUniqueId(i);
                    if (mFrontCameraId < 0 && isFrontFacing(cameraInfo)) {
                        mFrontCameraId = i;
                    }
                    if (mBackCameraId < 0 && !isFrontFacing(cameraInfo)) {
                        mBackCameraId = i;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Added camera: ");
                    sb.append(cameraUniqueId);
                    sb.append(", id: ");
                    sb.append(i);
                    sb.append(", front facing: ");
                    sb.append(isFrontFacing(cameraInfo));
                    sb.append(", orientation: ");
                    sb.append(cameraInfo.orientation);
                    Logging.m493d(TAG, sb.toString());
                }
            }
            mInitDeviceDone = true;
        }
    }

    public static boolean isFrontFacing(Camera.CameraInfo cameraInfo) {
        return cameraInfo.facing == 1;
    }
}

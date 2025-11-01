package com.facebook.cameracore.camerasdk.common;

import android.util.Log;
import p000X.C51784P2p;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class CameraStateException extends C51784P2p {
    public boolean mIsCameraClosed;

    public CameraStateException(int i, String str) {
        super(str, null, i);
        Log.e("com.facebook.cameracore.camerasdk.common.CameraStateException", str, null);
        this.mIsCameraClosed = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static CameraStateException A00(String str, int i) {
        int i2;
        boolean z = true;
        if (i == 2) {
            i2 = 10007;
        } else {
            i2 = 10008;
            if (i != 100) {
                i2 = 10009;
                z = false;
            }
        }
        CameraStateException cameraStateException = new CameraStateException(str, null, i2);
        Log.e("com.facebook.cameracore.camerasdk.common.CameraStateException", str, null);
        cameraStateException.mIsCameraClosed = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cameraStateException;
    }
}

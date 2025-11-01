package p000X;

import android.graphics.SurfaceTexture;
import com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink;

/* renamed from: X.P6w */
/* loaded from: classes10.dex */
public abstract class AbstractC51863P6w extends AbstractC54591RCk implements ISurfaceVideoSink {
    public boolean A01() {
        C51861P6u c51861P6u = (C51861P6u) this;
        if (!c51861P6u.A07) {
            return false;
        }
        SurfaceTexture surfaceTexture = c51861P6u.A03;
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(c51861P6u.A09);
        c51861P6u.A07 = false;
        return true;
    }
}

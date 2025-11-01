package p000X;

import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Callable;

/* renamed from: X.RXn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class CallableC55025RXn implements Callable {
    public final /* synthetic */ R8G A00;
    public final /* synthetic */ boolean A01;

    public CallableC55025RXn(R8G r8g, boolean z) {
        this.A00 = r8g;
        this.A01 = z;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        R8G r8g = this.A00;
        if (r8g.A0l == null) {
            return null;
        }
        R8G.A08(r8g, true);
        try {
            try {
                CameraDevice cameraDevice = r8g.A0l;
                C06D.A02(cameraDevice);
                R8G.A05(r8g, null, cameraDevice.getId(), this.A01);
                return null;
            } catch (Exception e) {
                throw e;
            }
        } finally {
            r8g.A0p = false;
        }
    }
}

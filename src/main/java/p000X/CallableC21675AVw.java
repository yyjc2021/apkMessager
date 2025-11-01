package p000X;

import android.hardware.Camera;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.concurrent.Callable;

/* renamed from: X.AVw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class CallableC21675AVw implements Callable {
    public final /* synthetic */ C206719rE A00;
    public final /* synthetic */ C175088Ff A01;
    public final /* synthetic */ boolean A02;

    public CallableC21675AVw(C206719rE c206719rE, C175088Ff c175088Ff, boolean z) {
        this.A01 = c175088Ff;
        this.A00 = c206719rE;
        this.A02 = z;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        int i;
        C175088Ff c175088Ff = this.A01;
        int i2 = c175088Ff.A01;
        C8L2 c8l2 = c175088Ff.A05;
        if (c8l2 == null || i2 == -1) {
            i = 0;
        } else {
            int i3 = ((i2 + 45) / 90) * 90;
            C8L2 c8l22 = C8L2.FRONT;
            C8L2.A00(c8l2);
            Camera.CameraInfo cameraInfo = c8l2.mCameraInfo;
            if (cameraInfo == null) {
                cameraInfo = C8L2.A00;
            }
            int i4 = cameraInfo.orientation;
            int i5 = i4 + i3;
            if (c8l2 == c8l22) {
                i5 = (i4 - i3) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            }
            i = i5 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        C54057QnH c54057QnH = c175088Ff.A07;
        synchronized (c54057QnH) {
            c54057QnH.A00.setRotation(i);
            C54057QnH.A03(c54057QnH);
        }
        C175088Ff.A04(c175088Ff, false);
        this.A00.A00.Btj();
        c175088Ff.A0J.takePicture(null, null, null, new NRG(this, 1));
        return null;
    }
}

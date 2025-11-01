package p000X;

import android.os.Build;
import android.view.Display;
import android.view.SurfaceView;

/* loaded from: classes10.dex */
public final class QY1 {
    public static final QY1 A00 = new QY1();

    public final boolean A00(SurfaceView surfaceView) {
        Display display = surfaceView.getDisplay();
        if (display == null) {
            return false;
        }
        int[] supportedHdrTypes = Build.VERSION.SDK_INT < 34 ? display.getHdrCapabilities().getSupportedHdrTypes() : display.getMode().getSupportedHdrTypes();
        C24750yX.A0F(supportedHdrTypes);
        return AbstractC061004r.A0J(supportedHdrTypes, 3);
    }
}

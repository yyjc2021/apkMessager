package p000X;

import android.media.ImageReader;
import android.media.ImageWriter;
import android.view.Surface;
import com.facebook.common.time.AwakeTimeSinceBootClock;

/* loaded from: classes10.dex */
public final class RTV implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceWrapper$setOutputSurface$1";
    public final /* synthetic */ C53438QHh A00;
    public final /* synthetic */ C54093Qob A01;
    public final /* synthetic */ C53777Qau A02;

    public RTV(C53438QHh c53438QHh, C54093Qob c54093Qob, C53777Qau c53777Qau) {
        this.A01 = c54093Qob;
        this.A02 = c53777Qau;
        this.A00 = c53438QHh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Surface surfaceA00;
        InterfaceC56158Rwx interfaceC56158Rwx;
        AwakeTimeSinceBootClock awakeTimeSinceBootClockB0z;
        ImageWriter imageWriter;
        ImageReader imageReader;
        C54093Qob c54093Qob = this.A01;
        C54093Qob.A09(c54093Qob);
        if (c54093Qob.A01 > 2 && (imageReader = c54093Qob.A0A) != null) {
            imageReader.discardFreeBuffers();
        }
        C53777Qau c53777Qau = this.A02;
        c54093Qob.A07 = c53777Qau;
        if (c53777Qau == null || (surfaceA00 = c53777Qau.A00()) == null || !surfaceA00.isValid()) {
            return;
        }
        c54093Qob.A03 = ImageWriter.newInstance(surfaceA00, 2, c54093Qob.A00);
        C53438QHh c53438QHh = this.A00;
        if (c53438QHh == null || (interfaceC56158Rwx = c53438QHh.A01.A0O) == null || (awakeTimeSinceBootClockB0z = interfaceC56158Rwx.B0z()) == null || (imageWriter = c54093Qob.A03) == null) {
            return;
        }
        imageWriter.setOnImageReleasedListener(new C54123Qpk(awakeTimeSinceBootClockB0z, c53438QHh, c54093Qob), c54093Qob.A04);
    }
}

package p000X;

import android.hardware.Camera;
import java.util.List;

/* loaded from: classes5.dex */
public final class A73 implements Camera.OnZoomChangeListener {
    public List A00;
    public final /* synthetic */ C175088Ff A01;

    public A73(C175088Ff c175088Ff) {
        List<Integer> zoomRatios;
        this.A01 = c175088Ff;
        if (!c175088Ff.A07()) {
            throw new C21678AWa(c175088Ff, "Failed to create a zoom controller.");
        }
        C54057QnH c54057QnH = c175088Ff.A07;
        synchronized (c54057QnH) {
            zoomRatios = c54057QnH.A00.getZoomRatios();
        }
        this.A00 = zoomRatios;
    }

    @Override // android.hardware.Camera.OnZoomChangeListener
    public void onZoomChange(int i, boolean z, Camera camera) {
        C54057QnH c54057QnH;
        if (!z || (c54057QnH = this.A01.A07) == null) {
            return;
        }
        synchronized (c54057QnH) {
            c54057QnH.A00.setZoom(i);
            c54057QnH.A0D(true);
        }
    }
}

package p000X;

import com.mapbox.mapboxsdk.maps.MapView;

/* loaded from: classes10.dex */
public final class RG8 implements MapView.OnDidFinishRenderingMapListener {
    public final /* synthetic */ C54417R4z A00;
    public final /* synthetic */ R1X A01;

    public RG8(C54417R4z c54417R4z, R1X r1x) {
        this.A00 = c54417R4z;
        this.A01 = r1x;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapView.OnDidFinishRenderingMapListener
    public void onDidFinishRenderingMap(boolean z) {
        if (z) {
            this.A01.A01();
        }
    }
}

package p000X;

import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes10.dex */
public final class RGE implements MapboxMap.OnCameraIdleListener {
    public final /* synthetic */ InterfaceC55671RmY A00;
    public final /* synthetic */ C54417R4z A01;

    public RGE(InterfaceC55671RmY interfaceC55671RmY, C54417R4z c54417R4z) {
        this.A01 = c54417R4z;
        this.A00 = interfaceC55671RmY;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraIdleListener
    public void onCameraIdle() {
        this.A00.Bsj(QSp.A00(AbstractC50865Og0.A0Y(this.A01.A04)));
    }
}

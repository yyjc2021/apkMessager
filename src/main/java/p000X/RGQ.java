package p000X;

import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes10.dex */
public final class RGQ implements MapboxMap.OnMapClickListener {
    public final /* synthetic */ InterfaceC55672RmZ A00;
    public final /* synthetic */ C54417R4z A01;

    public RGQ(InterfaceC55672RmZ interfaceC55672RmZ, C54417R4z c54417R4z) {
        this.A01 = c54417R4z;
        this.A00 = interfaceC55672RmZ;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener
    public boolean onMapClick(LatLng latLng) {
        this.A00.CDi();
        return true;
    }
}

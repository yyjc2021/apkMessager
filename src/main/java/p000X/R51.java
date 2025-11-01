package p000X;

import android.graphics.Bitmap;
import com.facebook.android.maps.model.LatLng;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.style.layers.SymbolLayer;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;

/* loaded from: classes10.dex */
public final class R51 implements L0G {
    public static final String[] A0B = {"Roboto Bold", "Arial Unicode MS Regular"};
    public static long sCounter;
    public int A00;
    public int A01;
    public LatLng A02;
    public C54417R4z A03;
    public JsonObject A04;
    public MapboxMap A05;
    public SymbolLayer A06;
    public GeoJsonSource A07;
    public String A08;
    public String A09;
    public Object A0A;

    public static void A00(R51 r51) {
        LatLng latLng = r51.A02;
        Feature featureFromGeometry = Feature.fromGeometry(Point.fromLngLat(latLng.A01, latLng.A00), r51.A04);
        featureFromGeometry.addNumberProperty("icon_width", Integer.valueOf(r51.A01));
        featureFromGeometry.addNumberProperty("icon_height", Integer.valueOf(r51.A00));
        featureFromGeometry.addStringProperty("icon", r51.A08);
        String str = r51.A09;
        if (str != null) {
            featureFromGeometry.addStringProperty("title", str);
        }
        featureFromGeometry.removeProperty("is_marker_selected");
        r51.A07.setGeoJson(featureFromGeometry);
    }

    @Override // p000X.L0G
    public LatLng B6e() {
        return this.A02;
    }

    @Override // p000X.L0G
    public String BEa() {
        throw AnonymousClass001.A0q("t21835936");
    }

    @Override // p000X.L0G
    public Object BHm() {
        return this.A0A;
    }

    @Override // p000X.L0G
    public void Czs(JKG jkg) {
        Bitmap bitmap = jkg.A00;
        this.A01 = bitmap.getWidth();
        this.A00 = bitmap.getHeight();
        A00(this);
        this.A05.getStyle(new C54646RGi(bitmap, this, 1));
    }

    @Override // p000X.InterfaceC44208Ksq
    public void D3B(LatLng latLng) {
        this.A02 = latLng;
        A00(this);
    }

    @Override // p000X.L0G
    public void D5A(Object obj) {
        this.A0A = obj;
    }

    @Override // p000X.L0G
    public void DAB() {
        throw AnonymousClass001.A0q("t21835936");
    }

    @Override // p000X.L0G
    public void remove() {
        this.A05.getStyle(new RGg(this, 1));
        C54417R4z c54417R4z = this.A03;
        c54417R4z.A05.remove(this.A08);
    }
}

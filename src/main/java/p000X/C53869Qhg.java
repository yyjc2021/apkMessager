package p000X;

import com.facebook.android.maps.model.LatLng;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiPoint;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.style.layers.LineLayer;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Qhg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53869Qhg {
    public static int A06;
    public static final Float[] A07 = {Float.valueOf(1.0f), Float.valueOf(2.0f)};
    public float A00;
    public int A01;
    public MapboxMap A02;
    public LineLayer A03;
    public GeoJsonSource A04;
    public List A05;

    private void A00() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(Feature.fromGeometry(LineString.fromLngLats(MultiPoint.fromLngLats((List) it.next()))));
        }
        this.A04.setGeoJson(FeatureCollection.fromFeatures(arrayListA0t));
    }

    public static void A01(C53869Qhg c53869Qhg, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LatLng latLng = (LatLng) it.next();
            arrayListA0t.add(Point.fromLngLat(latLng.A01, latLng.A00));
        }
        c53869Qhg.A05.add(arrayListA0t);
        c53869Qhg.A00();
    }
}

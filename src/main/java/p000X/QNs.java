package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import com.mapbox.geojson.Feature;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class QNs {
    public Context A00;
    public QMS A01;
    public MapboxMap A02;
    public Expression A03;

    public static boolean A00(PointF pointF, PointF pointF2, C52443PnT c52443PnT) {
        float f = c52443PnT.A01;
        float f2 = c52443PnT.A00;
        RectF rectF = new RectF(f / (-2.0f), f2 / (-2.0f), f / 2.0f, f2 / 2.0f);
        rectF.offset(0.0f, 0.0f);
        rectF.offset(pointF.x, pointF.y);
        return rectF.contains(pointF2.x, pointF2.y);
    }

    public Feature A01(LatLng latLng) {
        MapboxMap mapboxMap = this.A02;
        PointF pointFPixelForLatLng = mapboxMap.projection.nativeMapView.pixelForLatLng(latLng);
        float dimensionPixelSize = this.A00.getResources().getDimensionPixelSize(2132344837);
        float f = pointFPixelForLatLng.x;
        float f2 = pointFPixelForLatLng.y;
        List listQueryRenderedFeatures = mapboxMap.queryRenderedFeatures(new RectF(f - dimensionPixelSize, f2 - dimensionPixelSize, f + dimensionPixelSize, f2 + dimensionPixelSize), this.A03, new String[0]);
        if (listQueryRenderedFeatures.isEmpty()) {
            return null;
        }
        ArrayList arrayListA0r = C18O.A0r(listQueryRenderedFeatures);
        Iterator it = listQueryRenderedFeatures.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(new RKH(pointFPixelForLatLng, this, (Feature) it.next()));
        }
        Collections.sort(arrayListA0r);
        return ((RKH) arrayListA0r.get(0)).A03;
    }
}

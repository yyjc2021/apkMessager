package p000X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.mapbox.geojson.Feature;
import com.mapbox.mapboxsdk.geometry.VisibleRegion;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Projection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public abstract class QUJ {
    public static final String[] A00 = {"midgard-selected", "midgard-primary", "midgard-secondary"};

    public static final LinkedList A00(MapboxMap mapboxMap, String[] strArr) {
        C24750yX.A0G(strArr, 1);
        LinkedList linkedListA11 = C18N.A11();
        Projection projection = mapboxMap.projection;
        C24750yX.A0C(projection);
        VisibleRegion visibleRegion = projection.getVisibleRegion(false);
        PointF pointFPixelForLatLng = projection.nativeMapView.pixelForLatLng(visibleRegion.farLeft);
        C24750yX.A0C(pointFPixelForLatLng);
        PointF pointFPixelForLatLng2 = projection.nativeMapView.pixelForLatLng(visibleRegion.nearRight);
        C24750yX.A0C(pointFPixelForLatLng2);
        RectF rectF = new RectF(pointFPixelForLatLng.x, pointFPixelForLatLng.y, pointFPixelForLatLng2.x, pointFPixelForLatLng2.y);
        int i = 0;
        do {
            String str = strArr[i];
            List listQueryRenderedFeatures = mapboxMap.queryRenderedFeatures(rectF, str);
            C24750yX.A0C(listQueryRenderedFeatures);
            if (!listQueryRenderedFeatures.isEmpty()) {
                Locale locale = Locale.US;
                linkedListA11.add(C18N.A0x(locale, "Map layer \"%s\": %d items", Arrays.copyOf(AnonymousClass001.A1a(str, listQueryRenderedFeatures.size()), 2)));
                Iterator it = listQueryRenderedFeatures.iterator();
                while (it.hasNext()) {
                    linkedListA11.add(C18N.A0x(locale, "%s", AbstractC44811L6q.A1a(((Feature) it.next()).toJson(), 1)));
                }
            }
            i++;
        } while (i < 3);
        return linkedListA11;
    }
}

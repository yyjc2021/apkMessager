package p000X;

import android.graphics.PointF;
import com.google.common.base.Preconditions;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.Projection;

/* loaded from: classes10.dex */
public final class RKH implements Comparable {
    public final PointF A00;
    public final PointF A01;
    public final C52443PnT A02;
    public final Feature A03;
    public final /* synthetic */ QNs A04;

    public RKH(PointF pointF, QNs qNs, Feature feature) {
        this.A04 = qNs;
        this.A03 = feature;
        this.A01 = pointF;
        Point pointGeometry = feature.geometry();
        Preconditions.checkNotNull(pointGeometry);
        Point point = pointGeometry;
        Projection projection = qNs.A02.projection;
        this.A00 = projection.nativeMapView.pixelForLatLng(new LatLng(point.latitude(), point.longitude()));
        this.A02 = qNs.A01.A00(feature);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKH rkh = (RKH) obj;
        PointF pointF = this.A00;
        PointF pointF2 = this.A01;
        boolean zA00 = QNs.A00(pointF, pointF2, this.A02);
        PointF pointF3 = rkh.A00;
        boolean zA002 = QNs.A00(pointF3, rkh.A01, rkh.A02);
        if (zA00) {
            if (zA002) {
                return Float.compare(pointF3.y, pointF.y);
            }
            return -1;
        }
        if (zA002) {
            return 1;
        }
        double d = pointF.x - pointF2.x;
        float f = pointF.y;
        float f2 = pointF2.y;
        return Double.compare(Math.hypot(d, f - f2), Math.hypot(pointF3.x - r4, pointF3.y - f2));
    }
}

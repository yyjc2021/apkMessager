package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.N6c, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48462N6c {
    public static Rect A00(List list) {
        Iterator it = list.iterator();
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            int i = point.x;
            iMin = Math.min(iMin, i);
            iMax = Math.max(iMax, i);
            int i2 = point.y;
            iMin2 = Math.min(iMin2, i2);
            iMax2 = Math.max(iMax2, i2);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    public static List A01(zzf zzfVar) {
        Point[] pointArr = new Point[4];
        double radians = Math.toRadians(zzfVar.A00);
        double dSin = Math.sin(radians);
        double dCos = Math.cos(radians);
        int i = zzfVar.A01;
        int i2 = zzfVar.A02;
        pointArr[0] = new Point(i, i2);
        double d = zzfVar.A03;
        Point point = new Point((int) (i + (d * dCos)), (int) (i2 + (d * dSin)));
        pointArr[1] = point;
        double d2 = point.x;
        double d3 = zzfVar.A04;
        pointArr[2] = new Point((int) (d2 - (d3 * dSin)), (int) (pointArr[1].y + (d3 * dCos)));
        Point point2 = pointArr[0];
        int i3 = point2.x;
        Point point3 = pointArr[2];
        int i4 = point3.x;
        Point point4 = pointArr[1];
        pointArr[3] = new Point(i3 + (i4 - point4.x), point2.y + (point3.y - point4.y));
        return Arrays.asList(pointArr);
    }
}

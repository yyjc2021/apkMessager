package p000X;

import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import java.util.Map;

/* renamed from: X.5Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC111715Lo {
    public static final C111725Lp A00(PointF pointF, Rect rect, Uri uri, InterfaceC84623wX interfaceC84623wX, Object obj, Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        C24750yX.A0G(map, 0);
        C24750yX.A0G(map2, 1);
        C111725Lp c111725Lp = new C111725Lp();
        if (rect != null) {
            c111725Lp.A01 = rect.width();
            c111725Lp.A00 = rect.height();
        }
        c111725Lp.A08 = interfaceC84623wX;
        if (pointF != null) {
            c111725Lp.A04 = Float.valueOf(pointF.x);
            c111725Lp.A05 = Float.valueOf(pointF.y);
        }
        c111725Lp.A06 = obj;
        c111725Lp.A0I = z;
        c111725Lp.A02 = uri;
        c111725Lp.A0E = map3;
        c111725Lp.A0F = map5;
        c111725Lp.A0H = map2;
        c111725Lp.A0D = map;
        c111725Lp.A0G = map4;
        return c111725Lp;
    }
}

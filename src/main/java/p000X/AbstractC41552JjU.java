package p000X;

import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import java.util.Map;

/* renamed from: X.JjU */
/* loaded from: classes8.dex */
public abstract class AbstractC41552JjU {
    public static final Map A00 = C18O.A0x("component_tag", "vito2");
    public static final Map A01 = AbstractC93754aD.A0y("origin_sub", "shortcut", C18N.A17("origin", "memory_bitmap"));

    public static final C111725Lp A00(C2D2 c2d2, C4AG c4ag, C37127Hiy c37127Hiy) {
        InterfaceC84623wX interfaceC84623wX;
        PointF pointF;
        boolean z;
        Uri uri;
        InterfaceC90584Kp interfaceC90584Kp;
        Map map = A00;
        Map map2 = A01;
        Map map3 = c4ag != null ? ((AbstractC29761Kr) c4ag).A04 : null;
        Rect rect = c37127Hiy.A01;
        C1075753k c1075753k = c37127Hiy.A02;
        if (c1075753k != null) {
            C53F c53f = c1075753k.A03;
            interfaceC84623wX = ((HTG) c53f).A01;
            pointF = ((HTG) c53f).A00;
        } else {
            interfaceC84623wX = null;
            pointF = null;
        }
        Map mapAnh = (c2d2 == null || (interfaceC90584Kp = (InterfaceC90584Kp) c2d2.A09()) == null) ? null : interfaceC90584Kp.Anh();
        Object obj = c37127Hiy.A06;
        C1075753k c1075753k2 = c37127Hiy.A02;
        if (c1075753k2 != null) {
            z = c1075753k2.A07;
            C2CD c2cd = c1075753k2.A05;
            if (c2cd != null) {
                uri = c2cd.A05;
            }
            return AbstractC111715Lo.A00(pointF, rect, uri, interfaceC84623wX, obj, map, map2, map3, null, mapAnh, z);
        }
        z = false;
        uri = null;
        return AbstractC111715Lo.A00(pointF, rect, uri, interfaceC84623wX, obj, map, map2, map3, null, mapAnh, z);
    }
}

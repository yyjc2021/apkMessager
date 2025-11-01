package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.9vK */
/* loaded from: classes5.dex */
public final class C208429vK {
    public final C77173i9 A00(List list) {
        String str;
        C24750yX.A0G(list, 0);
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C21067A0y c21067A0y = (C21067A0y) it.next();
            C24750yX.A0G(c21067A0y, 0);
            C2L6 c2l6 = new C2L6(c38941mF);
            C77173i9 c77173i92 = new C77173i9(c38941mF);
            C4GG c4ggA0e = C18N.A0e(c21067A0y.A02);
            while (c4ggA0e.hasNext()) {
                c77173i92.A0i(((C9YX) c4ggA0e.next()).jsonValue);
            }
            c2l6.A0i(c77173i92, "type");
            int i = c21067A0y.A01;
            if (i >= 0) {
                c2l6.A0n(Property.ICON_TEXT_FIT_WIDTH, i);
            }
            int i2 = c21067A0y.A00;
            if (i2 >= 0) {
                c2l6.A0n(Property.ICON_TEXT_FIT_HEIGHT, i2);
            }
            Integer num = c21067A0y.A03;
            if (num != null) {
                switch (num.intValue()) {
                    case 1:
                        str = "PREVIEW";
                        break;
                    case 2:
                        str = "FULL";
                        break;
                    default:
                        str = "STILL";
                        break;
                }
                c2l6.A0r("animation_type", str);
            }
            c77173i9.A0h(c2l6);
        }
        return c77173i9;
    }
}

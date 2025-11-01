package p000X;

import android.view.animation.PathInterpolator;
import com.facebook.rtc.views.omnigrid.GridItemType;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8HB, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8HB {
    public static final C186298pl A00;
    public static final C186348pq A01;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C08540Fu c08540FuA0E = C05A.A0E();
        boolean z = false;
        C186318pn c186318pn = new C186318pn(new C8H4(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 32767, z, z, z, z), C8HC.A00);
        Integer num = C0RG.A00;
        C8H3 c8h3 = C8HD.A00;
        A01 = new C186348pq(c186318pn, new C8HE(c8h3, c8h3, c8h3, c8h3, num, 1.0f, 0.25f, false), (Integer) null, c17700kr, c08540FuA0E, 48);
        A00 = new C186298pl(180L, new PathInterpolator(0.2f, 0.12f, 0.0f, 1.0f), 2);
    }

    public static final C190058xK A00(C186348pq c186348pq) {
        Object next;
        Iterator it = ((List) c186348pq.A04).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C190058xK) next).A02 == GridItemType.SELF_VIEW) {
                break;
            }
        }
        return (C190058xK) next;
    }
}

package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KRC implements Runnable {
    public static final String __redex_internal_original_name = "SeenStateManger$3";
    public final /* synthetic */ JTK A00;

    public KRC(JTK jtk) {
        this.A00 = jtk;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.A00.A02;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            map.get(itA0v.next());
        }
    }
}

package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.Map;

/* renamed from: X.83D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83D extends AbstractC64162vT {

    @Comparable(type = 13)
    public Map A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        Map mapA0w;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            c1287464t.A00 = this.A00;
            AnonymousClass834 anonymousClass834 = (AnonymousClass834) objArr[0];
            Object obj = objArr[1];
            C24750yX.A0G(anonymousClass834, 1);
            mapA0w = (Map) c1287464t.A00;
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
            }
            mapA0w.put(Long.valueOf(anonymousClass834.A00), obj);
        } else {
            if (i != 1) {
                return;
            }
            c1287464t = new C1287464t();
            c1287464t.A00 = this.A00;
            mapA0w = null;
        }
        c1287464t.A00 = mapA0w;
        this.A00 = mapA0w;
    }
}

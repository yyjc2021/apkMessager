package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.TKn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58517TKn {
    public final C0M4 A00 = C271818c.A00(49240);

    @NeverInline
    public C58517TKn() {
    }

    public static String A00(C58517TKn c58517TKn, String str) {
        HashMap mapA0w;
        HashMap mapA12;
        C50e c50e = (C50e) c58517TKn.A00.get();
        if (c50e.A0H()) {
            C1O1 c1o1 = new C1O1(C50e.A02(c50e).A09);
            mapA0w = AnonymousClass001.A0w();
            Iterator itA00 = C59351Tmn.A00(c1o1);
            while (itA00.hasNext()) {
                Sfj sfj = (Sfj) itA00.next();
                Object obj = sfj.A01;
                if (obj != null) {
                    mapA0w.put(sfj.A00, ((String) obj).trim());
                }
            }
        } else {
            C110795Hm c110795Hm = ((C110765Hj) c50e.A01.get()).A01.A01;
            synchronized (c110795Hm) {
                mapA12 = AbstractC50863Ofy.A12(c110795Hm.A0F);
            }
            mapA0w = AnonymousClass001.A0w();
            Iterator itA10 = AnonymousClass001.A10(mapA12);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (entryA13.getValue() != null) {
                    mapA0w.put(entryA13.getKey(), AnonymousClass001.A0i(entryA13).trim());
                }
            }
        }
        String str2 = (String) mapA0w.get(str);
        if (str2 != null) {
            return str2;
        }
        C18960nH.A0N("TransparencyContentUtils", "Trying to access unavailable transparency content. Key: %s", str);
        return "";
    }
}

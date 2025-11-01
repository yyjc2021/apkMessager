package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.HaW */
/* loaded from: classes8.dex */
public final class C36621HaW {
    public Map A00 = AnonymousClass001.A0w();
    public final List A01 = AnonymousClass001.A0t();

    public static C36622HaX A00(HYP hyp, C36621HaW c36621HaW) {
        List list = c36621HaW.A01;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C36622HaX c36622HaX = (C36622HaX) it.next();
            Object obj = c36622HaX.A01.get();
            if (c36622HaX.A00.A00 || obj == null) {
                it.remove();
            } else if (obj == hyp) {
                return c36622HaX;
            }
        }
        C36622HaX c36622HaX2 = new C36622HaX(hyp);
        list.add(c36622HaX2);
        return c36622HaX2;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0019 A[Catch: all -> 0x007c, TryCatch #0 {, blocks: (B:86:0x0003, B:92:0x0019, B:93:0x002b, B:95:0x0031, B:98:0x0047, B:100:0x0051, B:101:0x0055, B:103:0x005b, B:104:0x0069, B:105:0x0076, B:89:0x000c), top: B:111:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A01(String str, Object obj) {
        if (obj == null) {
            if (this.A00.containsKey(str)) {
                HashMap map = new HashMap(this.A00);
                this.A00 = map;
                map.put(str, obj);
                Iterator it = this.A01.iterator();
                while (it.hasNext()) {
                    C36622HaX c36622HaX = (C36622HaX) it.next();
                    HYP hyp = (HYP) c36622HaX.A01.get();
                    if (c36622HaX.A00.A00 || hyp == null) {
                        it.remove();
                    } else {
                        Set set = (Set) c36622HaX.A02.get(str);
                        if (set != null) {
                            Iterator it2 = set.iterator();
                            while (it2.hasNext()) {
                                hyp.A0G(this.A00, obj, "gs", (String) it2.next());
                            }
                        } else {
                            HYP.A04(new RunnableC36810Hde(hyp, this.A00, "gs"));
                        }
                    }
                }
            }
        } else if (obj.equals(this.A00.get(str))) {
        }
    }
}

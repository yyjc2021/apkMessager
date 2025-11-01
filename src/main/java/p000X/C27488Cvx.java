package p000X;

import com.facebook.stickers.model.Sticker;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.Cvx */
/* loaded from: classes6.dex */
public final class C27488Cvx {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();

    public final List A00(List list, String str) {
        ArrayList arrayListA1S;
        C24750yX.A0I(list, str);
        List list2 = (List) this.A01.get(str);
        if (list2 != null) {
            arrayListA1S = AnonymousClass177.A1S(list2);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(((C36995Hgk) it.next()).A01);
            }
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object obj = this.A00.get(it2.next());
                if (obj != null) {
                    arrayListA0t.add(obj);
                }
            }
            List listA0s = AbstractC12100Xa.A0s(AnonymousClass177.A1T(arrayListA0t), new HZX(3));
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj2 : listA0s) {
                if (hashSetA0x.add(((Sticker) ((C36995Hgk) obj2).A01).A0D)) {
                    arrayListA0t2.add(obj2);
                }
            }
            arrayListA1S = AnonymousClass177.A1S(arrayListA0t2);
            Iterator it3 = arrayListA0t2.iterator();
            while (it3.hasNext()) {
                arrayListA1S.add(((C36995Hgk) it3.next()).A01);
            }
        }
        return arrayListA1S;
    }
}

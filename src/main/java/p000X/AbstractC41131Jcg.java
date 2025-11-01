package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jcg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41131Jcg {
    public static final List A00(List list) {
        List list2;
        C24750yX.A0G(list, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("credential_type");
            if (obj == null) {
                obj = map.get(C18M.A00(41));
            }
            Object obj2 = map.get("token");
            String strValueOf = String.valueOf(obj);
            String strValueOf2 = String.valueOf(obj2);
            C18P.A1I(strValueOf, strValueOf2);
            J9E j9e = new J9E();
            j9e.A00 = strValueOf;
            j9e.A01 = strValueOf2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object obj3 = map.get("uid");
            if (obj != null && obj2 != null) {
                if (obj3 != null && linkedHashMapA10.containsKey(obj3)) {
                    JA9 ja9 = (JA9) linkedHashMapA10.get(obj3.toString());
                    if (ja9 != null && (list2 = ja9.A03) != null) {
                        list2.add(j9e);
                    }
                } else if (C18O.A0m("name", map).length() > 0) {
                    String strValueOf3 = String.valueOf(obj3);
                    ArrayList arrayListA1E = AbstractC16250gj.A1E(j9e);
                    String strA0m = C18O.A0m("name", map);
                    String strA0m2 = C18O.A0m(AbstractC93724aA.A00(47), map);
                    AbstractC93764aE.A0k(1, strValueOf3, strA0m, strA0m2);
                    JA9 ja92 = new JA9();
                    ja92.A02 = strValueOf3;
                    ja92.A03 = arrayListA1E;
                    ja92.A00 = strA0m;
                    ja92.A01 = strA0m2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    linkedHashMapA10.put(String.valueOf(obj3), ja92);
                }
            }
        }
        return AbstractC12100Xa.A0m(linkedHashMapA10.values());
    }

    public static final void A01(Context context) {
        Activity activity;
        Window window;
        C24750yX.A0G(context, 0);
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null || window.getDecorView() == null) {
            return;
        }
        new C11490Un(AbstractC22355AkG.A0B(activity)).A00.A01();
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
    }
}

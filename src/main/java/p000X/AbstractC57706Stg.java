package p000X;

import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.Stg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57706Stg {
    public static String A00(C72403Ug c72403Ug, C1O1 c1o1) {
        int i;
        C59351Tmn c59351Tmn = new C59351Tmn();
        HashMap map = c1o1.A00;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            c59351Tmn.A01(it.next());
        }
        Iterator it2 = c59351Tmn.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            char c = '\uffff';
            switch (strA0h.hashCode()) {
                case 81624335:
                    if (strA0h.equals("X-ZERO-FAST-HASH")) {
                        c = 0;
                        break;
                    }
                    break;
                case 401392896:
                    if (strA0h.equals("X-ZERO-CARRIER-ID")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1134255095:
                    if (strA0h.equals(AbstractC76793hO.A00(354))) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    String str = c72403Ug.A0D;
                    if (str == null) {
                        str = "";
                    }
                    if (!str.equals(map.get(strA0h) != null ? map.get(strA0h) : "")) {
                        z2 = true;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    String str2 = c72403Ug.A09;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!str2.equals(map.get(strA0h) != null ? map.get(strA0h) : "")) {
                        z = true;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    z3 = true;
                    break;
            }
        }
        if (z) {
            i = 514;
        } else if (z2) {
            i = 515;
        } else {
            if (!z3) {
                return null;
            }
            i = 516;
        }
        return AbstractC76793hO.A00(i);
    }
}

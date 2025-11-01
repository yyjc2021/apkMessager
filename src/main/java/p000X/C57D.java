package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.57D, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C57D {
    public static final List A00(List list) {
        String str;
        String str2;
        C09H c09hA1O = AbstractC16950jO.A1O();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C57L c57l = (C57L) it.next();
                C56Y c56yA03 = AbstractC1081856a.A03(c57l.A05);
                HashMap map = c57l.A00;
                if (c56yA03 != null) {
                    Map map2 = c57l.A04;
                    String str3 = c57l.A03;
                    String str4 = null;
                    if (map2 != null) {
                        str4 = (String) map2.get("user_name");
                        str = (String) map2.get("profile_pic_url");
                    } else {
                        str = null;
                    }
                    C57I c57i = new C57I(str3, str4, str);
                    if (map2 == null || (str2 = (String) map2.get("upsell_holdout_status")) == null) {
                        str2 = C58E.A03.value;
                    }
                    c09hA1O.add(new C58F(map, new C1082956o(c56yA03), new C57E(c57l.A02, str2, c57i)));
                }
            }
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }
}

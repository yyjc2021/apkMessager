package p000X;

import com.facebook.user.model.UserIdentifier;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GFn {
    public static C77173i9 A00(List list) {
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UserIdentifier userIdentifier = (UserIdentifier) it.next();
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("type", "id");
            c2l6A0w.A0r("id", userIdentifier.getId());
            c77173i9.A0h(c2l6A0w);
        }
        return c77173i9;
    }
}

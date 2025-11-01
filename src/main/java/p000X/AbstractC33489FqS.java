package p000X;

import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.FqS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33489FqS {
    public static final boolean A00(User user, Collection collection, Map map) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            arrayListA1R.add(new C0MK(userA0Z.A17, userA0Z.A0a, Boolean.valueOf(userA0Z.A07)));
        }
        String str = user.A17;
        if (map != null) {
            if (!map.isEmpty() && !collection.isEmpty()) {
                if (user.A07) {
                    Set set = (Set) map.get(str);
                    if (set != null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj : collection) {
                            AbstractC22358AkJ.A1V(((User) obj).A17, str, obj, arrayListA0t);
                        }
                        if ((arrayListA0t instanceof Collection) && arrayListA0t.isEmpty()) {
                            return true;
                        }
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            if (!set.contains(ECG.A14(it2))) {
                                return false;
                            }
                        }
                    }
                } else {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj2 : collection) {
                        if (((User) obj2).A07) {
                            arrayListA0t2.add(obj2);
                        }
                    }
                    if (arrayListA0t2.isEmpty() || ((arrayListA0t2 instanceof Collection) && arrayListA0t2.isEmpty())) {
                        return true;
                    }
                    Iterator it3 = arrayListA0t2.iterator();
                    while (it3.hasNext()) {
                        Set set2 = (Set) map.get(ECG.A14(it3));
                        if (set2 == null || !set2.contains(str)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}

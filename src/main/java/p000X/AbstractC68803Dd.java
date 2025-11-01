package p000X;

import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.3Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68803Dd {
    public static final ImmutableList A00(ImmutableList immutableList, Collection collection) {
        C0SN c0sn = new C0SN(immutableList.size());
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            UserKey userKey = C18N.A0Z(c4ggA0e).A0n;
            C24750yX.A0C(userKey);
            c0sn.add(userKey);
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            UserKey userKey2 = (UserKey) it.next();
            String str = userKey2.f3830id;
            if (str != null && str.length() != 0 && !c0sn.contains(userKey2)) {
                builder.add((Object) userKey2.f3830id);
            }
        }
        return C1C4.A01(builder);
    }
}

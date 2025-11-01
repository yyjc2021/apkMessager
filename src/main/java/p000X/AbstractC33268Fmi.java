package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.Fmi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33268Fmi {
    public static final ImmutableList A00(ImmutableList immutableList, Set set) {
        ImmutableList immutableListM410of;
        if (immutableList == null || immutableList.isEmpty()) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                User userA0Z = C18N.A0Z(c4ggA0e);
                String str = userA0Z.A17;
                if (!set.contains(str)) {
                    C24750yX.A0C(str);
                    set.add(str);
                    builder.add((Object) userA0Z);
                }
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}

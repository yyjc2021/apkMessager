package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2C1 */
/* loaded from: classes2.dex */
public final class C2C1 {
    public ImmutableMap A00;
    public Map A01;
    public final ImmutableList A02;

    public C2C1(ImmutableList immutableList) {
        this.A02 = immutableList;
    }

    public final Map A00() {
        Map map = this.A01;
        if (map != null) {
            return map;
        }
        ImmutableList immutableList = this.A02;
        HashMap map2 = new HashMap(immutableList.size());
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            User userA0Z = C18N.A0Z(c4ggA0e);
            map2.put(userA0Z.A0n, userA0Z);
        }
        this.A01 = map2;
        return map2;
    }
}

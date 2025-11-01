package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.28q */
/* loaded from: classes2.dex */
public final class C478428q {
    public final Map A00;

    public C478428q(Map map) {
        C06A c06a = new C06A(map.size());
        this.A00 = c06a;
        c06a.putAll(map);
    }

    public C33901cz A00() {
        return new C33901cz(ImmutableMap.copyOf(this.A00));
    }

    public void A01(Class cls, Object obj) {
        A02(cls, obj, null);
    }

    @Deprecated
    public void A02(Class cls, Object obj, String str) {
        this.A00.put(Integer.valueOf(C33901cz.A00(cls, str)), obj);
    }

    public void A03(Object obj) {
        A02(obj.getClass(), obj, null);
    }

    public void A04(Object obj, String str) {
        A02(null, obj, str);
    }

    public C478428q() {
        this.A00 = new C06A(0);
    }
}

package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Map;

/* renamed from: X.1gg */
/* loaded from: classes2.dex */
public final class C35821gg {
    public Map A00;
    public Map A01;

    public final HeterogeneousMap A00() {
        Map map = this.A00;
        if (map == null) {
            map = this.A01;
        }
        this.A00 = null;
        this.A01 = map;
        return new HeterogeneousMap(map);
    }

    public final void A01(AnonymousClass289 anonymousClass289, Object obj) {
        C24750yX.A0G(anonymousClass289, 0);
        C24750yX.A0G(obj, 1);
        Map c06a = this.A00;
        if (c06a == null) {
            Map map = this.A01;
            c06a = new C06A(map.size());
            c06a.putAll(map);
            this.A00 = c06a;
        }
        String str = anonymousClass289.A01;
        Object objCast = anonymousClass289.A00.cast(obj);
        if (objCast == null) {
            throw C18N.A0j();
        }
        c06a.put(str, objCast);
    }

    public final void A02(AnonymousClass289 anonymousClass289, Object obj) {
        C24750yX.A0G(anonymousClass289, 0);
        if (obj != null) {
            A01(anonymousClass289, obj);
        }
    }
}

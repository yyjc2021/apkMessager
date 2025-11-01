package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.QZb */
/* loaded from: classes10.dex */
public final class C53720QZb {
    public final C0RI A00;
    public final Map A01;
    public final Map A02;
    public final Map A03;
    public final Map A04;

    public C53720QZb(Map map) {
        this.A04 = new LinkedHashMap(map);
        this.A03 = C18N.A10();
        this.A01 = C18N.A10();
        this.A02 = C18N.A10();
        this.A00 = new R13(this, 2);
    }

    public final C0WC A00(String str, Object obj) {
        Map map = this.A02;
        Object objA00 = map.get(str);
        if (objA00 == null) {
            Map map2 = this.A04;
            if (!map2.containsKey(str)) {
                map2.put(str, obj);
            }
            objA00 = AbstractC07270Ab.A00(map2.get(str));
            map.put(str, objA00);
        }
        C0WC c0wc = (C0WC) objA00;
        C24750yX.A0K(c0wc, "null cannot be cast to non-null type kotlinx.coroutines.flow.MutableStateFlow<T of androidx.lifecycle.internal.SavedStateHandleImpl.getMutableStateFlow>");
        return c0wc;
    }

    public final void A01(String str, Object obj) {
        C24750yX.A0G(str, 0);
        this.A04.put(str, obj);
        C0WC c0wc = (C0WC) this.A01.get(str);
        if (c0wc != null) {
            c0wc.D60(obj);
        }
        C0WC c0wc2 = (C0WC) this.A02.get(str);
        if (c0wc2 != null) {
            c0wc2.D60(obj);
        }
    }

    public C53720QZb() {
        this(C05A.A0E());
    }
}

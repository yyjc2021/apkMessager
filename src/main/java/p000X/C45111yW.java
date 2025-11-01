package p000X;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45111yW {
    public final Map A00 = Collections.synchronizedMap(new HashMap());

    public final Object A00(InterfaceC88454Ae interfaceC88454Ae) {
        C24750yX.A0G(interfaceC88454Ae, 0);
        Map map = this.A00;
        return map.containsKey(interfaceC88454Ae) ? map.get(interfaceC88454Ae) : interfaceC88454Ae.AjN();
    }

    public final Object A01(Class cls) {
        C24750yX.A0G(cls, 0);
        return this.A00.get(new C45121yX(cls));
    }

    public final void A02(C45111yW c45111yW) {
        if (c45111yW != null) {
            Map map = c45111yW.A00;
            C24750yX.A0B(map);
            synchronized (map) {
                this.A00.putAll(map);
            }
        }
    }

    public final void A03(Class cls, Object obj) {
        C24750yX.A0G(cls, 0);
        C45121yX c45121yX = new C45121yX(cls);
        Map map = this.A00;
        C24750yX.A0B(map);
        map.put(c45121yX, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C45111yW) {
            return C24750yX.areEqual(this.A00, ((C45111yW) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }
}

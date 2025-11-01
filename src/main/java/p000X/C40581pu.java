package p000X;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.1pu */
/* loaded from: classes2.dex */
public final class C40581pu extends AbstractC186988qx {
    public final Map A00;

    public C40581pu(Map map) {
        this.A00 = map;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                Class<?> cls = value.getClass();
                if (!C24750yX.areEqual(key, cls)) {
                    throw AnonymousClass001.A0L(C18N.A0x(Locale.US, "Class key '%s' did not match model class '%s'", Arrays.copyOf(new Object[]{key, cls}, 2)));
                }
            }
        }
    }

    @Override // p000X.AbstractC186988qx
    public Object A05(InterfaceC881448s interfaceC881448s) {
        return this.A00.get(interfaceC881448s.B0o());
    }
}

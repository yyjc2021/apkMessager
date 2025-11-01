package p000X;

import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44391xH {
    public final SparseArray A01 = new SparseArray();
    public final Map A02 = new HashMap();
    public int A00 = 1;

    public final void A00(C4Ln c4Ln) {
        int iA01;
        C24750yX.A0G(c4Ln, 0);
        if (c4Ln.Cq9()) {
            if (c4Ln.BRI()) {
                throw AnonymousClass001.A0P("You must enable custom viewTypes to provide customViewType in ViewRenderInfo.");
            }
            InterfaceC51822Ri interfaceC51822RiBNw = c4Ln.BNw();
            Map map = this.A02;
            if (map.containsKey(interfaceC51822RiBNw)) {
                Object obj = map.get(interfaceC51822RiBNw);
                if (obj == null) {
                    throw C18N.A0j();
                }
                iA01 = AnonymousClass001.A01(obj);
            } else {
                iA01 = this.A00;
                this.A00 = iA01 + 1;
                this.A01.put(iA01, interfaceC51822RiBNw);
                C18N.A1N(interfaceC51822RiBNw, map, iA01);
            }
            c4Ln.D6d(iA01);
        }
    }
}

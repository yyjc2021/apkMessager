package p000X;

import android.view.View;
import java.util.Map;

/* renamed from: X.N1o, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48383N1o {
    public final Map A00 = AnonymousClass001.A0w();
    public final Map A01 = AnonymousClass001.A0w();

    public NMM A00(View view, NMM nmm, Object obj) {
        if (obj == null) {
            return null;
        }
        Class<?> superclass = obj.getClass();
        while (true) {
            Map map = this.A00;
            if (map.containsKey(superclass)) {
                InterfaceC50541OXp interfaceC50541OXp = (InterfaceC50541OXp) map.get(superclass);
                if (interfaceC50541OXp != null) {
                    return interfaceC50541OXp.AJK(view, nmm, obj);
                }
                return null;
            }
            if (superclass == null) {
                return null;
            }
            superclass = superclass.getSuperclass();
        }
    }

    public void A01(InterfaceC50541OXp interfaceC50541OXp) {
        Class clsB2x = interfaceC50541OXp.B2x();
        Map map = this.A00;
        C06D.A04(!map.containsKey(clsB2x));
        map.put(clsB2x, interfaceC50541OXp);
        Class clsB29 = interfaceC50541OXp.B29();
        Map map2 = this.A01;
        C06D.A04(!map2.containsKey(clsB29));
        map2.put(clsB29, clsB2x);
    }
}

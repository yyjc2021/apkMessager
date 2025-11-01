package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.CfW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26548CfW {
    public static final ImmutableList A00(C23861BOo c23861BOo) {
        ImmutableList immutableListA1J;
        ImmutableList immutableListA0b;
        C58462jc c58462jcA0w = c23861BOo.A0w();
        if (c58462jcA0w == null || (immutableListA1J = c58462jcA0w.A1J(951551140)) == null) {
            return C18N.A0c();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListA1J.iterator();
        while (it.hasNext()) {
            HT4 ht4A0J = C18N.A0J(AbstractC93734aB.A0V(it), C58462jc.class, -1777944483, -1469394733);
            if (ht4A0J != null && (immutableListA0b = ht4A0J.A0b(-1857425737, C58462jc.class)) != null) {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableListA0b.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it2), C58462jc.class, 1866859064);
                    if (ht4A0N != null) {
                        String strA0t = ht4A0N.A0t(-1540063109);
                        String strA0o = ht4A0N.A0o();
                        String strA0m = ht4A0N.A0m();
                        if (strA0t != null && strA0o != null && strA0m != null) {
                            arrayListA0t2.add(new C49364Nmo(strA0t, strA0m, strA0o));
                        }
                    }
                }
                arrayListA0t.add(arrayListA0t2);
            }
        }
        return AbstractC07670Bu.A00(AnonymousClass177.A1T(arrayListA0t));
    }
}

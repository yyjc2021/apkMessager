package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.9zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC210189zT {
    public static final C9DC A00(InterfaceC21909AcT interfaceC21909AcT) {
        C142726lw c142726lw;
        List<C194969Hl> list;
        if ((interfaceC21909AcT instanceof C142726lw) && (c142726lw = (C142726lw) interfaceC21909AcT) != null && (list = c142726lw.A00) != null) {
            for (C194969Hl c194969Hl : list) {
                if (C194969Hl.A00(6, c194969Hl) && c194969Hl != null) {
                    return (C9DC) c194969Hl.A00;
                }
            }
        }
        return null;
    }

    public static final C9DC A01(C142726lw c142726lw) {
        C9DC c9dc;
        C24750yX.A0G(c142726lw, 0);
        Iterator it = c142726lw.A00.iterator();
        while (true) {
            c9dc = null;
            if (!it.hasNext()) {
                break;
            }
            C194969Hl c194969Hl = (C194969Hl) it.next();
            if (C194969Hl.A00(6, c194969Hl) && c194969Hl != null && (c9dc = (C9DC) c194969Hl.A00) != null) {
                break;
            }
        }
        return c9dc;
    }
}

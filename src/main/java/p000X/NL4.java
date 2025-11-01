package p000X;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NL4 {
    public static final NL4 A00 = new NL4();

    public static final ArrayList A00(NMA nma) {
        C46922MWl c46922MWl;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (nma != null) {
            NL4 nl4 = A00;
            AbstractC48391N2e abstractC48391N2eA02 = nma.A02("type");
            if (abstractC48391N2eA02 != null) {
                Object objA00 = abstractC48391N2eA02.A00();
                if ((objA00 instanceof C46922MWl) && (c46922MWl = (C46922MWl) objA00) != null) {
                    C2L6 c2l6A0v = AbstractC93734aB.A0v();
                    c2l6A0v.A0n("type", c46922MWl.A01);
                    int i = c46922MWl.A00;
                    if (i > -2) {
                        c2l6A0v.A0n("index", i);
                    }
                    C47892Mq2 c47892Mq2A01 = nl4.A01(c2l6A0v);
                    if (c47892Mq2A01 != null) {
                        arrayListA0t.add(c47892Mq2A01);
                    }
                }
            }
            nma = nma.A04;
        }
        return arrayListA0t;
    }

    public final C47892Mq2 A01(AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(abstractC38141kx, 0);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("type");
        Pj0 pj0 = abstractC38141kxA0G != null ? (Pj0) ((Map) NJ6.A00.getValue()).get(Long.valueOf(abstractC38141kxA0G.A0A())) : null;
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("index");
        Integer numValueOf = abstractC38141kxA0G2 != null ? Integer.valueOf(abstractC38141kxA0G2.A06()) : null;
        if (pj0 != null) {
            return new C47892Mq2(pj0, numValueOf);
        }
        return null;
    }
}

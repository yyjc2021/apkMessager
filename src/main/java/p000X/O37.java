package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O37 implements OVQ {
    public C46815MRf A00;
    public Object A01;

    public static O37 A00(OSN osn, Object obj, Set set) {
        C46815MRf c46815MRf = new C46815MRf();
        c46815MRf.A01 = set;
        c46815MRf.A00 = osn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        O37 o37 = new O37();
        o37.A01 = obj;
        o37.A00 = c46815MRf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return o37;
    }

    @Override // p000X.OVQ
    public final void DNf() {
        if (AbstractC47599Ml3.A01 == null) {
            AbstractC47599Ml3.A01 = new MM6();
        }
        synchronized (AbstractC47599Ml3.A00) {
        }
        throw AnonymousClass001.A0P("Must call PhenotypeContext.setContext() first");
    }
}

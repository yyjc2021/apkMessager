package p000X;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class REP implements InterfaceC55884Rrf {
    public static final REP A00 = new REP();

    @Override // p000X.InterfaceC55884Rrf
    public Class AtH() {
        return InterfaceC55580Rkn.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public Class B7W() {
        return InterfaceC55580Rkn.class;
    }

    @Override // p000X.InterfaceC55884Rrf
    public /* bridge */ /* synthetic */ Object DLy(final C52658Pr6 primitives) throws GeneralSecurityException {
        if (primitives.A00 == null) {
            throw AbstractC44810L6p.A0w("no primary in primitive set");
        }
        Iterator itA0u = C18O.A0u(primitives.A04);
        while (itA0u.hasNext()) {
            Iterator itA10 = AbstractC22353AkE.A10(itA0u.next());
            while (itA10.hasNext()) {
                itA10.next();
            }
        }
        C54620REc c54620REc = new C54620REc();
        c54620REc.A00 = primitives;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54620REc;
    }
}
